package io.github.piotr_janczukowicz.gitlab.api.groups;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAuditEvent;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiResetTokenResult;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiRunnerWithUuid;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCluster;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabContainerRegistryRepository;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabDependencyListExport;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabGroup;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabGroupRepositoryStorageMove;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIdentityDetail;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabNamespaceTransferStatus;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabNugetPackageMetadata;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabNugetPackagesMetadata;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabNugetSearchResults;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabNugetServiceIndex;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabPackage;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabPackageDebianDistribution;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabPersonalAccessToken;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabPersonalAccessTokenWithToken;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProject;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabResourceAccessToken;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserPublic;
import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.gitlab.client.GitLabListSpec;
import io.github.piotr_janczukowicz.gitlab.client.GitLabResourceApi;
import io.github.piotr_janczukowicz.gitlab.client.GitLabTier;
import io.github.piotr_janczukowicz.gitlab.client.RequiresTier;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabApiException;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabTierException;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPage;
import io.github.piotr_janczukowicz.gitlab.pagination.GitLabPageRequest;
import io.github.piotr_janczukowicz.http.MultipartFormData;
import io.github.piotr_janczukowicz.json.JsonType;
import io.github.piotr_janczukowicz.json.JsonTypes;
import io.github.piotr_janczukowicz.uri.PathTemplate;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;
import java.util.Optional;

public final class GitLabGroupApi extends GitLabResourceApi {
    private static final String PARAM_CODENAME = "codename";
    private static final String PARAM_FILTER = "filter";
    private static final String PARAM_ID = "id";
    private static final String PARAM_PACKAGENAME = "packageName";
    private static final String PARAM_PAYLOAD = "payload";
    private static final String PARAM_REQUEST = "request";
    private static final String PARAM_UID = "uid";
    private static final PathTemplate CREATE_DEPENDENCY_LIST_EXPORT =
            PathTemplate.of("/groups/{id}/dependency_list_exports");
    private static final PathTemplate LIST_REPOSITORY_STORAGE_MOVES =
            PathTemplate.of("/groups/{id}/repository_storage_moves");
    private static final PathTemplate GET_REPOSITORY_STORAGE_MOVE =
            PathTemplate.of("/groups/{id}/repository_storage_moves/{repository_storage_move_id}");
    private static final PathTemplate LIST_MANAGE_PERSONAL_ACCESS_TOKENS =
            PathTemplate.of("/groups/{id}/manage/personal_access_tokens");
    private static final PathTemplate DELETE_MANAGE_PERSONAL_ACCESS_TOKEN =
            PathTemplate.of("/groups/{id}/manage/personal_access_tokens/{pat_id}");
    private static final PathTemplate ROTATE_MANAGE_PERSONAL_ACCESS_TOKEN =
            PathTemplate.of("/groups/{id}/manage/personal_access_tokens/{pat_id}/rotate");
    private static final PathTemplate LIST_MANAGE_RESOURCE_ACCESS_TOKENS =
            PathTemplate.of("/groups/{id}/manage/resource_access_tokens");
    private static final PathTemplate DELETE_MANAGE_RESOURCE_ACCESS_TOKEN =
            PathTemplate.of("/groups/{id}/manage/resource_access_tokens/{prat_id}");
    private static final PathTemplate ROTATE_MANAGE_RESOURCE_ACCESS_TOKEN =
            PathTemplate.of("/groups/{id}/manage/resource_access_tokens/{prat_id}/rotate");
    private static final PathTemplate LIST_MANAGE_SSH_KEYS = PathTemplate.of("/groups/{id}/manage/ssh_keys");
    private static final PathTemplate DELETE_MANAGE_SSH_KEY = PathTemplate.of("/groups/{id}/manage/ssh_keys/{key_id}");
    private static final PathTemplate GET_SAML = PathTemplate.of("/groups/{id}/saml/{uid}");
    private static final PathTemplate GET_SCIM = PathTemplate.of("/groups/{id}/scim/{uid}");
    private static final PathTemplate LIST_APPROVAL_RULES = PathTemplate.of("/groups/{id}/approval_rules");
    private static final PathTemplate UPDATE_APPROVAL_RULE =
            PathTemplate.of("/groups/{id}/approval_rules/{approval_rule_id}");
    private static final PathTemplate CALL_PACKAGES_PYPI_FILE =
            PathTemplate.of("/groups/{id}/-/packages/pypi/files/{sha256}/{file_identifier}");
    private static final PathTemplate CALL_PACKAGES_PYPI_SIMPLE =
            PathTemplate.of("/groups/{id}/-/packages/pypi/simple");
    private static final PathTemplate CALL_PACKAGES_PYPI_SIMPLE_BY_PACKAGE_NAM =
            PathTemplate.of("/groups/{id}/-/packages/pypi/simple/{package_name}");
    private static final PathTemplate GET_PACKAGES_NUGET_INDEX = PathTemplate.of("/groups/{id}/-/packages/nuget/index");
    private static final PathTemplate CALL_PACKAGES_NUGET_SYMBOLFILE =
            PathTemplate.of("/groups/{id}/-/packages/nuget/symbolfiles/{file_name}/{signature}/{same_file_name}");
    private static final PathTemplate CALL_PACKAGES_NUGET_V2 = PathTemplate.of("/groups/{id}/-/packages/nuget/v2");
    private static final PathTemplate CALL_PACKAGES_NUGET_V2_METADATA =
            PathTemplate.of("/groups/{id}/-/packages/nuget/v2/$metadata");
    private static final PathTemplate GET_PACKAGES_NUGET_METADATA_INDEX =
            PathTemplate.of("/groups/{id}/-/packages/nuget/metadata/{package_name}/index");
    private static final PathTemplate GET_PACKAGES_NUGET_METADATA =
            PathTemplate.of("/groups/{id}/-/packages/nuget/metadata/{package_name}/{package_version}");
    private static final PathTemplate GET_PACKAGES_NUGET_QUERY = PathTemplate.of("/groups/{id}/-/packages/nuget/query");
    private static final PathTemplate LIST_BILLABLE_MEMBERS = PathTemplate.of("/groups/{id}/billable_members");
    private static final PathTemplate CALL_PACKAGES_MAVEN =
            PathTemplate.of("/groups/{id}/-/packages/maven/{path}/{file_name}");
    private static final PathTemplate LIST_PACKAGES = PathTemplate.of("/groups/{id}/packages");
    private static final PathTemplate LIST_DEBIAN_DISTRIBUTIONS =
            PathTemplate.of("/groups/{id}/-/debian_distributions");
    private static final PathTemplate GET_DEBIAN_DISTRIBUTION =
            PathTemplate.of("/groups/{id}/-/debian_distributions/{codename}");
    private static final PathTemplate GET_DEBIAN_DISTRIBUTIONS_KEY_ASC =
            PathTemplate.of("/groups/{id}/-/debian_distributions/{codename}/key.asc");
    private static final PathTemplate LIST_REGISTRY_REPOSITORIES =
            PathTemplate.of("/groups/{id}/registry/repositories");
    private static final PathTemplate LIST_CLUSTERS = PathTemplate.of("/groups/{id}/clusters");
    private static final PathTemplate GET_CLUSTER = PathTemplate.of("/groups/{id}/clusters/{cluster_id}");
    private static final PathTemplate USER_CLUSTER = PathTemplate.of("/groups/{id}/clusters/user");
    private static final PathTemplate GET_AVATAR = PathTemplate.of("/groups/{id}/avatar");
    private static final PathTemplate LIST_RUNNERS = PathTemplate.of("/groups/{id}/runners");
    private static final PathTemplate RESET_REGISTRATION_TOKEN_RUNNER =
            PathTemplate.of("/groups/{id}/runners/reset_registration_token");
    private static final PathTemplate LIST = PathTemplate.of("/groups");
    private static final PathTemplate GET = PathTemplate.of("/groups/{id}");
    private static final PathTemplate ARCHIVE = PathTemplate.of("/groups/{id}/archive");
    private static final PathTemplate UNARCHIVE = PathTemplate.of("/groups/{id}/unarchive");
    private static final PathTemplate RESTORE = PathTemplate.of("/groups/{id}/restore");
    private static final PathTemplate LIST_SHARED = PathTemplate.of("/groups/{id}/groups/shared");
    private static final PathTemplate LIST_INVITED_GROUPS = PathTemplate.of("/groups/{id}/invited_groups");
    private static final PathTemplate LIST_PROJECTS = PathTemplate.of("/groups/{id}/projects");
    private static final PathTemplate LIST_PROJECTS_SHARED = PathTemplate.of("/groups/{id}/projects/shared");
    private static final PathTemplate LIST_GROUP = PathTemplate.of("/groups/{id}/subgroups");
    private static final PathTemplate LIST_DESCENDANT_GROUPS = PathTemplate.of("/groups/{id}/descendant_groups");
    private static final PathTemplate CREATE_PROJECT = PathTemplate.of("/groups/{id}/projects/{project_id}");
    private static final PathTemplate LIST_TRANSFER_LOCATIONS = PathTemplate.of("/groups/{id}/transfer_locations");
    private static final PathTemplate GET_TRANSFER = PathTemplate.of("/groups/{id}/transfer");
    private static final PathTemplate TRANSFER_TO_ORGANIZATION =
            PathTemplate.of("/groups/{id}/transfer_to_organization");
    private static final PathTemplate SHARE = PathTemplate.of("/groups/{id}/share");
    private static final PathTemplate DELETE_SHARE = PathTemplate.of("/groups/{id}/share/{group_id}");
    private static final PathTemplate DELETE_SHARED_PROJECT =
            PathTemplate.of("/groups/{id}/shared_projects/{project_id}");
    private static final PathTemplate LDAP_SYNC = PathTemplate.of("/groups/{id}/ldap_sync");
    private static final PathTemplate LIST_AUDIT_EVENTS = PathTemplate.of("/groups/{id}/audit_events");
    private static final PathTemplate GET_AUDIT_EVENT = PathTemplate.of("/groups/{id}/audit_events/{audit_event_id}");
    private static final PathTemplate LIST_SAML_USERS = PathTemplate.of("/groups/{id}/saml_users");
    private static final PathTemplate LIST_PROVISIONED_USERS = PathTemplate.of("/groups/{id}/provisioned_users");
    private static final JsonType<List<GitLabGroupRepositoryStorageMove>> GROUP_REPOSITORY_STORAGE_MOVE_LIST_TYPE =
            JsonTypes.listOf(GitLabGroupRepositoryStorageMove.class);
    private static final JsonType<List<GitLabPersonalAccessToken>> PERSONAL_ACCESS_TOKEN_LIST_TYPE =
            JsonTypes.listOf(GitLabPersonalAccessToken.class);
    private static final JsonType<List<GitLabResourceAccessToken>> RESOURCE_ACCESS_TOKEN_LIST_TYPE =
            JsonTypes.listOf(GitLabResourceAccessToken.class);
    private static final JsonType<List<GitLabSshKeyWithUserId>> SSH_KEY_WITH_USER_ID_LIST_TYPE =
            JsonTypes.listOf(GitLabSshKeyWithUserId.class);
    private static final JsonType<List<GitLabGroupApprovalRule>> GROUP_APPROVAL_RULE_LIST_TYPE =
            JsonTypes.listOf(GitLabGroupApprovalRule.class);
    private static final JsonType<List<GitLabBillableMember>> BILLABLE_MEMBER_LIST_TYPE =
            JsonTypes.listOf(GitLabBillableMember.class);
    private static final JsonType<List<GitLabPackage>> PACKAGE_LIST_TYPE = JsonTypes.listOf(GitLabPackage.class);
    private static final JsonType<List<GitLabPackageDebianDistribution>> PACKAGE_DEBIAN_DISTRIBUTION_LIST_TYPE =
            JsonTypes.listOf(GitLabPackageDebianDistribution.class);
    private static final JsonType<List<GitLabContainerRegistryRepository>> CONTAINER_REGISTRY_REPOSITORY_LIST_TYPE =
            JsonTypes.listOf(GitLabContainerRegistryRepository.class);
    private static final JsonType<List<GitLabCluster>> CLUSTER_LIST_TYPE = JsonTypes.listOf(GitLabCluster.class);
    private static final JsonType<List<GitLabCiRunnerWithUuid>> CI_RUNNER_WITH_UUID_LIST_TYPE =
            JsonTypes.listOf(GitLabCiRunnerWithUuid.class);
    private static final JsonType<List<GitLabGroup>> GROUP_LIST_TYPE = JsonTypes.listOf(GitLabGroup.class);
    private static final JsonType<List<GitLabProject>> PROJECT_LIST_TYPE = JsonTypes.listOf(GitLabProject.class);
    private static final JsonType<List<GitLabAuditEvent>> AUDIT_EVENT_LIST_TYPE =
            JsonTypes.listOf(GitLabAuditEvent.class);
    private static final JsonType<List<GitLabUserPublic>> USER_PUBLIC_LIST_TYPE =
            JsonTypes.listOf(GitLabUserPublic.class);
    private static final GitLabListSpec<GitLabGroupRepositoryStorageMove> GROUP_REPOSITORY_STORAGE_MOVE_SPEC =
            GitLabListSpec.pages(GROUP_REPOSITORY_STORAGE_MOVE_LIST_TYPE);
    private static final GitLabListSpec<GitLabPersonalAccessToken> PERSONAL_ACCESS_TOKEN_SPEC =
            GitLabListSpec.pages(PERSONAL_ACCESS_TOKEN_LIST_TYPE);
    private static final GitLabListSpec<GitLabResourceAccessToken> RESOURCE_ACCESS_TOKEN_SPEC =
            GitLabListSpec.pages(RESOURCE_ACCESS_TOKEN_LIST_TYPE);
    private static final GitLabListSpec<GitLabSshKeyWithUserId> SSH_KEY_WITH_USER_ID_SPEC =
            GitLabListSpec.pages(SSH_KEY_WITH_USER_ID_LIST_TYPE);
    private static final GitLabListSpec<GitLabGroupApprovalRule> GROUP_APPROVAL_RULE_SPEC =
            GitLabListSpec.pages(GROUP_APPROVAL_RULE_LIST_TYPE);
    private static final GitLabListSpec<GitLabBillableMember> BILLABLE_MEMBER_SPEC =
            GitLabListSpec.pages(BILLABLE_MEMBER_LIST_TYPE);
    private static final GitLabListSpec<GitLabPackage> PACKAGE_SPEC = GitLabListSpec.pages(PACKAGE_LIST_TYPE);
    private static final GitLabListSpec<GitLabPackageDebianDistribution> PACKAGE_DEBIAN_DISTRIBUTION_SPEC =
            GitLabListSpec.pages(PACKAGE_DEBIAN_DISTRIBUTION_LIST_TYPE);
    private static final GitLabListSpec<GitLabContainerRegistryRepository> CONTAINER_REGISTRY_REPOSITORY_SPEC =
            GitLabListSpec.pages(CONTAINER_REGISTRY_REPOSITORY_LIST_TYPE);
    private static final GitLabListSpec<GitLabCluster> CLUSTER_SPEC = GitLabListSpec.pages(CLUSTER_LIST_TYPE);
    private static final GitLabListSpec<GitLabCiRunnerWithUuid> CI_RUNNER_WITH_UUID_SPEC =
            GitLabListSpec.pages(CI_RUNNER_WITH_UUID_LIST_TYPE);
    private static final GitLabListSpec<GitLabGroup> GROUP_KEYSET_SPEC = GitLabListSpec.pagesAndKeyset(GROUP_LIST_TYPE);
    private static final GitLabListSpec<GitLabGroup> GROUP_SPEC = GitLabListSpec.pages(GROUP_LIST_TYPE);
    private static final GitLabListSpec<GitLabProject> PROJECT_SPEC = GitLabListSpec.pages(PROJECT_LIST_TYPE);
    private static final GitLabListSpec<GitLabAuditEvent> AUDIT_EVENT_KEYSET_SPEC =
            GitLabListSpec.pagesAndKeyset(AUDIT_EVENT_LIST_TYPE);
    private static final GitLabListSpec<GitLabUserPublic> USER_PUBLIC_SPEC =
            GitLabListSpec.pages(USER_PUBLIC_LIST_TYPE);

    public GitLabGroupApi(final GitLabCaller caller) {
        super(caller);
    }

    /**
     * Create dependency list export ({@code POST /groups/{id}/dependency_list_exports}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public GitLabDependencyListExport createDependencyListExport(
            final String id, final GitLabGroupCreateDependencyListExportPayload payload) throws IOException {
        requireTier(GitLabTier.ULTIMATE, "postApiV4GroupsIdDependencyListExports");
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(CREATE_DEPENDENCY_LIST_EXPORT, id), payload), GitLabDependencyListExport.class);
    }

    /**
     * Create dependency list export ({@code POST /groups/{id}/dependency_list_exports}).
     *
     * @param id the id
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public GitLabDependencyListExport createDependencyListExport(final String id) throws IOException {
        requireTier(GitLabTier.ULTIMATE, "postApiV4GroupsIdDependencyListExports");
        requireNotBlank(id, PARAM_ID);
        return caller.fetch(post(CREATE_DEPENDENCY_LIST_EXPORT, id), GitLabDependencyListExport.class);
    }

    /**
     * List repository storage moves ({@code GET /groups/{id}/repository_storage_moves}).
     *
     * @param id the id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public GitLabPage<GitLabGroupRepositoryStorageMove> listRepositoryStorageMoves(final String id) throws IOException {
        return listRepositoryStorageMoves(id, GitLabPageRequest.byPage());
    }

    /**
     * List repository storage moves ({@code GET /groups/{id}/repository_storage_moves}).
     *
     * @param id the id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public GitLabPage<GitLabGroupRepositoryStorageMove> listRepositoryStorageMoves(
            final String id, final GitLabPageRequest request) throws IOException {
        requireTier(GitLabTier.PREMIUM, "getApiV4GroupsIdRepositoryStorageMoves");
        requireNotBlank(id, PARAM_ID);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_REPOSITORY_STORAGE_MOVES, Map.of(), request, GROUP_REPOSITORY_STORAGE_MOVE_SPEC, id);
    }

    /**
     * Create repository storage move ({@code POST /groups/{id}/repository_storage_moves}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public GitLabGroupRepositoryStorageMove createRepositoryStorageMove(
            final String id, final GitLabGroupCreateRepositoryStorageMovePayload payload) throws IOException {
        requireTier(GitLabTier.PREMIUM, "postApiV4GroupsIdRepositoryStorageMoves");
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_REPOSITORY_STORAGE_MOVES, id), payload), GitLabGroupRepositoryStorageMove.class);
    }

    /**
     * Create repository storage move ({@code POST /groups/{id}/repository_storage_moves}).
     *
     * @param id the id
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public GitLabGroupRepositoryStorageMove createRepositoryStorageMove(final String id) throws IOException {
        requireTier(GitLabTier.PREMIUM, "postApiV4GroupsIdRepositoryStorageMoves");
        requireNotBlank(id, PARAM_ID);
        return caller.fetch(post(LIST_REPOSITORY_STORAGE_MOVES, id), GitLabGroupRepositoryStorageMove.class);
    }

    /**
     * Get repository storage move ({@code GET /groups/{id}/repository_storage_moves/{repository_storage_move_id}}).
     *
     * @param id the id
     * @param repositoryStorageMoveId the repository storage move id
     * @return the resource, or empty when GitLab answers 404
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public Optional<GitLabGroupRepositoryStorageMove> getRepositoryStorageMove(
            final String id, final long repositoryStorageMoveId) throws IOException {
        requireTier(GitLabTier.PREMIUM, "getApiV4GroupsIdRepositoryStorageMovesRepositoryStorageMoveId");
        requireNotBlank(id, PARAM_ID);
        return caller.find(
                get(GET_REPOSITORY_STORAGE_MOVE, id, repositoryStorageMoveId), GitLabGroupRepositoryStorageMove.class);
    }

    /**
     * List manage personal access tokens ({@code GET /groups/{id}/manage/personal_access_tokens}).
     *
     * @param id the id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public GitLabPage<GitLabPersonalAccessToken> listManagePersonalAccessTokens(final String id) throws IOException {
        return listManagePersonalAccessTokens(
                id, GitLabGroupListManagePersonalAccessTokensFilter.empty(), GitLabPageRequest.byPage());
    }

    /**
     * List manage personal access tokens ({@code GET /groups/{id}/manage/personal_access_tokens}).
     *
     * @param id the id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public GitLabPage<GitLabPersonalAccessToken> listManagePersonalAccessTokens(
            final String id, final GitLabPageRequest request) throws IOException {
        return listManagePersonalAccessTokens(id, GitLabGroupListManagePersonalAccessTokensFilter.empty(), request);
    }

    /**
     * List manage personal access tokens ({@code GET /groups/{id}/manage/personal_access_tokens}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public GitLabPage<GitLabPersonalAccessToken> listManagePersonalAccessTokens(
            final String id, final GitLabGroupListManagePersonalAccessTokensFilter filter) throws IOException {
        return listManagePersonalAccessTokens(id, filter, GitLabPageRequest.byPage());
    }

    /**
     * List manage personal access tokens ({@code GET /groups/{id}/manage/personal_access_tokens}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public GitLabPage<GitLabPersonalAccessToken> listManagePersonalAccessTokens(
            final String id,
            final GitLabGroupListManagePersonalAccessTokensFilter filter,
            final GitLabPageRequest request)
            throws IOException {
        requireTier(GitLabTier.ULTIMATE, "getApiV4GroupsIdManagePersonalAccessTokens");
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_MANAGE_PERSONAL_ACCESS_TOKENS,
                filter.toQueryParameters(),
                request,
                PERSONAL_ACCESS_TOKEN_SPEC,
                id);
    }

    /**
     * Delete manage personal access token ({@code DELETE /groups/{id}/manage/personal_access_tokens/{pat_id}}).
     *
     * @param id the id
     * @param patId the pat id
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public void deleteManagePersonalAccessToken(final String id, final long patId) throws IOException {
        requireTier(GitLabTier.ULTIMATE, "deleteApiV4GroupsIdManagePersonalAccessTokensPatId");
        requireNotBlank(id, PARAM_ID);
        caller.send(delete(DELETE_MANAGE_PERSONAL_ACCESS_TOKEN, id, patId));
    }

    /**
     * Rotate manage personal access token ({@code POST /groups/{id}/manage/personal_access_tokens/{pat_id}/rotate}).
     *
     * @param id the id
     * @param patId the pat id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public GitLabPersonalAccessTokenWithToken rotateManagePersonalAccessToken(
            final String id, final long patId, final GitLabGroupRotateManagePersonalAccessTokenPayload payload)
            throws IOException {
        requireTier(GitLabTier.ULTIMATE, "postApiV4GroupsIdManagePersonalAccessTokensPatIdRotate");
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(ROTATE_MANAGE_PERSONAL_ACCESS_TOKEN, id, patId), payload),
                GitLabPersonalAccessTokenWithToken.class);
    }

    /**
     * Rotate manage personal access token ({@code POST /groups/{id}/manage/personal_access_tokens/{pat_id}/rotate}).
     *
     * @param id the id
     * @param patId the pat id
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public GitLabPersonalAccessTokenWithToken rotateManagePersonalAccessToken(final String id, final long patId)
            throws IOException {
        requireTier(GitLabTier.ULTIMATE, "postApiV4GroupsIdManagePersonalAccessTokensPatIdRotate");
        requireNotBlank(id, PARAM_ID);
        return caller.fetch(
                post(ROTATE_MANAGE_PERSONAL_ACCESS_TOKEN, id, patId), GitLabPersonalAccessTokenWithToken.class);
    }

    /**
     * List manage resource access tokens ({@code GET /groups/{id}/manage/resource_access_tokens}).
     *
     * @param id the id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public GitLabPage<GitLabResourceAccessToken> listManageResourceAccessTokens(final String id) throws IOException {
        return listManageResourceAccessTokens(
                id, GitLabGroupListManageResourceAccessTokensFilter.empty(), GitLabPageRequest.byPage());
    }

    /**
     * List manage resource access tokens ({@code GET /groups/{id}/manage/resource_access_tokens}).
     *
     * @param id the id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public GitLabPage<GitLabResourceAccessToken> listManageResourceAccessTokens(
            final String id, final GitLabPageRequest request) throws IOException {
        return listManageResourceAccessTokens(id, GitLabGroupListManageResourceAccessTokensFilter.empty(), request);
    }

    /**
     * List manage resource access tokens ({@code GET /groups/{id}/manage/resource_access_tokens}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public GitLabPage<GitLabResourceAccessToken> listManageResourceAccessTokens(
            final String id, final GitLabGroupListManageResourceAccessTokensFilter filter) throws IOException {
        return listManageResourceAccessTokens(id, filter, GitLabPageRequest.byPage());
    }

    /**
     * List manage resource access tokens ({@code GET /groups/{id}/manage/resource_access_tokens}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public GitLabPage<GitLabResourceAccessToken> listManageResourceAccessTokens(
            final String id,
            final GitLabGroupListManageResourceAccessTokensFilter filter,
            final GitLabPageRequest request)
            throws IOException {
        requireTier(GitLabTier.ULTIMATE, "getApiV4GroupsIdManageResourceAccessTokens");
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_MANAGE_RESOURCE_ACCESS_TOKENS,
                filter.toQueryParameters(),
                request,
                RESOURCE_ACCESS_TOKEN_SPEC,
                id);
    }

    /**
     * Delete manage resource access token ({@code DELETE /groups/{id}/manage/resource_access_tokens/{prat_id}}).
     *
     * @param id the id
     * @param pratId the prat id
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public void deleteManageResourceAccessToken(final String id, final long pratId) throws IOException {
        deleteManageResourceAccessToken(id, pratId, GitLabGroupDeleteManageResourceAccessTokenFilter.empty());
    }

    /**
     * Delete manage resource access token ({@code DELETE /groups/{id}/manage/resource_access_tokens/{prat_id}}).
     *
     * @param id the id
     * @param pratId the prat id
     * @param filter the optional query parameters
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public void deleteManageResourceAccessToken(
            final String id, final long pratId, final GitLabGroupDeleteManageResourceAccessTokenFilter filter)
            throws IOException {
        requireTier(GitLabTier.ULTIMATE, "deleteApiV4GroupsIdManageResourceAccessTokensPratId");
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        caller.send(delete(DELETE_MANAGE_RESOURCE_ACCESS_TOKEN, id, pratId).withQuery(filter.toQueryParameters()));
    }

    /**
     * Rotate manage resource access token ({@code POST /groups/{id}/manage/resource_access_tokens/{prat_id}/rotate}).
     *
     * @param id the id
     * @param pratId the prat id
     * @param payload the request body
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public void rotateManageResourceAccessToken(
            final String id, final long pratId, final GitLabGroupRotateManageResourceAccessTokenPayload payload)
            throws IOException {
        requireTier(GitLabTier.ULTIMATE, "postApiV4GroupsIdManageResourceAccessTokensPratIdRotate");
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        caller.send(caller.json(post(ROTATE_MANAGE_RESOURCE_ACCESS_TOKEN, id, pratId), payload));
    }

    /**
     * Rotate manage resource access token ({@code POST /groups/{id}/manage/resource_access_tokens/{prat_id}/rotate}).
     *
     * @param id the id
     * @param pratId the prat id
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public void rotateManageResourceAccessToken(final String id, final long pratId) throws IOException {
        requireTier(GitLabTier.ULTIMATE, "postApiV4GroupsIdManageResourceAccessTokensPratIdRotate");
        requireNotBlank(id, PARAM_ID);
        caller.send(post(ROTATE_MANAGE_RESOURCE_ACCESS_TOKEN, id, pratId));
    }

    /**
     * List manage ssh keys ({@code GET /groups/{id}/manage/ssh_keys}).
     *
     * @param id the id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public GitLabPage<GitLabSshKeyWithUserId> listManageSshKeys(final String id) throws IOException {
        return listManageSshKeys(id, GitLabGroupListManageSshKeysFilter.empty(), GitLabPageRequest.byPage());
    }

    /**
     * List manage ssh keys ({@code GET /groups/{id}/manage/ssh_keys}).
     *
     * @param id the id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public GitLabPage<GitLabSshKeyWithUserId> listManageSshKeys(final String id, final GitLabPageRequest request)
            throws IOException {
        return listManageSshKeys(id, GitLabGroupListManageSshKeysFilter.empty(), request);
    }

    /**
     * List manage ssh keys ({@code GET /groups/{id}/manage/ssh_keys}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public GitLabPage<GitLabSshKeyWithUserId> listManageSshKeys(
            final String id, final GitLabGroupListManageSshKeysFilter filter) throws IOException {
        return listManageSshKeys(id, filter, GitLabPageRequest.byPage());
    }

    /**
     * List manage ssh keys ({@code GET /groups/{id}/manage/ssh_keys}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public GitLabPage<GitLabSshKeyWithUserId> listManageSshKeys(
            final String id, final GitLabGroupListManageSshKeysFilter filter, final GitLabPageRequest request)
            throws IOException {
        requireTier(GitLabTier.ULTIMATE, "getApiV4GroupsIdManageSshKeys");
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_MANAGE_SSH_KEYS, filter.toQueryParameters(), request, SSH_KEY_WITH_USER_ID_SPEC, id);
    }

    /**
     * Delete manage ssh key ({@code DELETE /groups/{id}/manage/ssh_keys/{key_id}}).
     *
     * @param id the id
     * @param keyId the key id
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than ultimate
     */
    @RequiresTier(GitLabTier.ULTIMATE)
    public void deleteManageSshKey(final String id, final long keyId) throws IOException {
        requireTier(GitLabTier.ULTIMATE, "deleteApiV4GroupsIdManageSshKeysKeyId");
        requireNotBlank(id, PARAM_ID);
        caller.send(delete(DELETE_MANAGE_SSH_KEY, id, keyId));
    }

    /**
     * Get saml ({@code GET /groups/{id}/saml/{uid}}).
     *
     * @param id the id
     * @param uid the uid
     * @return the resource, or empty when GitLab answers 404
     * @throws IllegalArgumentException if {@code id} or {@code uid} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public Optional<GitLabIdentityDetail> getSaml(final String id, final String uid) throws IOException {
        requireTier(GitLabTier.PREMIUM, "getApiV4GroupsIdSamlUid");
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(uid, PARAM_UID);
        return caller.find(get(GET_SAML, id, uid), GitLabIdentityDetail.class);
    }

    /**
     * Update saml ({@code PATCH /groups/{id}/saml/{uid}}).
     *
     * @param id the id
     * @param uid the uid
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} or {@code uid} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public GitLabIdentityDetail updateSaml(
            final String id, final String uid, final GitLabGroupUpdateSamlPayload payload) throws IOException {
        requireTier(GitLabTier.PREMIUM, "patchApiV4GroupsIdSamlUid");
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(uid, PARAM_UID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(patch(GET_SAML, id, uid), payload), GitLabIdentityDetail.class);
    }

    /**
     * Delete saml ({@code DELETE /groups/{id}/saml/{uid}}).
     *
     * @param id the id
     * @param uid the uid
     * @throws IllegalArgumentException if {@code id} or {@code uid} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public void deleteSaml(final String id, final String uid) throws IOException {
        requireTier(GitLabTier.PREMIUM, "deleteApiV4GroupsIdSamlUid");
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(uid, PARAM_UID);
        caller.send(delete(GET_SAML, id, uid));
    }

    /**
     * Get scim ({@code GET /groups/{id}/scim/{uid}}).
     *
     * @param id the id
     * @param uid the uid
     * @return the resource, or empty when GitLab answers 404
     * @throws IllegalArgumentException if {@code id} or {@code uid} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public Optional<GitLabIdentityDetail> getScim(final String id, final String uid) throws IOException {
        requireTier(GitLabTier.PREMIUM, "getApiV4GroupsIdScimUid");
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(uid, PARAM_UID);
        return caller.find(get(GET_SCIM, id, uid), GitLabIdentityDetail.class);
    }

    /**
     * Update scim ({@code PATCH /groups/{id}/scim/{uid}}).
     *
     * @param id the id
     * @param uid the uid
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} or {@code uid} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public GitLabIdentityDetail updateScim(
            final String id, final String uid, final GitLabGroupUpdateScimPayload payload) throws IOException {
        requireTier(GitLabTier.PREMIUM, "patchApiV4GroupsIdScimUid");
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(uid, PARAM_UID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(patch(GET_SCIM, id, uid), payload), GitLabIdentityDetail.class);
    }

    /**
     * Delete scim ({@code DELETE /groups/{id}/scim/{uid}}).
     *
     * @param id the id
     * @param uid the uid
     * @throws IllegalArgumentException if {@code id} or {@code uid} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public void deleteScim(final String id, final String uid) throws IOException {
        requireTier(GitLabTier.PREMIUM, "deleteApiV4GroupsIdScimUid");
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(uid, PARAM_UID);
        caller.send(delete(GET_SCIM, id, uid));
    }

    /**
     * List approval rules ({@code GET /groups/{id}/approval_rules}).
     *
     * @param id the id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public GitLabPage<GitLabGroupApprovalRule> listApprovalRules(final String id) throws IOException {
        return listApprovalRules(id, GitLabPageRequest.byPage());
    }

    /**
     * List approval rules ({@code GET /groups/{id}/approval_rules}).
     *
     * @param id the id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public GitLabPage<GitLabGroupApprovalRule> listApprovalRules(final String id, final GitLabPageRequest request)
            throws IOException {
        requireTier(GitLabTier.PREMIUM, "getApiV4GroupsIdApprovalRules");
        requireNotBlank(id, PARAM_ID);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_APPROVAL_RULES, Map.of(), request, GROUP_APPROVAL_RULE_SPEC, id);
    }

    /**
     * Create approval rule ({@code POST /groups/{id}/approval_rules}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public GitLabGroupApprovalRule createApprovalRule(
            final String id, final GitLabGroupCreateApprovalRulePayload payload) throws IOException {
        requireTier(GitLabTier.PREMIUM, "postApiV4GroupsIdApprovalRules");
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(LIST_APPROVAL_RULES, id), payload), GitLabGroupApprovalRule.class);
    }

    /**
     * Update approval rule ({@code PUT /groups/{id}/approval_rules/{approval_rule_id}}).
     *
     * @param id the id
     * @param approvalRuleId the approval rule id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public GitLabGroupApprovalRule updateApprovalRule(
            final String id, final long approvalRuleId, final GitLabGroupUpdateApprovalRulePayload payload)
            throws IOException {
        requireTier(GitLabTier.PREMIUM, "putApiV4GroupsIdApprovalRulesApprovalRuleId");
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(UPDATE_APPROVAL_RULE, id, approvalRuleId), payload), GitLabGroupApprovalRule.class);
    }

    /**
     * Update approval rule ({@code PUT /groups/{id}/approval_rules/{approval_rule_id}}).
     *
     * @param id the id
     * @param approvalRuleId the approval rule id
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public GitLabGroupApprovalRule updateApprovalRule(final String id, final long approvalRuleId) throws IOException {
        requireTier(GitLabTier.PREMIUM, "putApiV4GroupsIdApprovalRulesApprovalRuleId");
        requireNotBlank(id, PARAM_ID);
        return caller.fetch(put(UPDATE_APPROVAL_RULE, id, approvalRuleId), GitLabGroupApprovalRule.class);
    }

    /**
     * Call packages pypi file ({@code GET /groups/{id}/-/packages/pypi/files/{sha256}/{file_identifier}}).
     *
     * @param id the id
     * @param sha256 the sha256
     * @param fileIdentifier the file identifier
     * @throws IllegalArgumentException if {@code id}, {@code sha256} or {@code fileIdentifier} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void callPackagesPypiFile(final String id, final String sha256, final String fileIdentifier)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(sha256, "sha256");
        requireNotBlank(fileIdentifier, "fileIdentifier");
        caller.send(get(CALL_PACKAGES_PYPI_FILE, id, sha256, fileIdentifier));
    }

    /**
     * Call packages pypi simple ({@code GET /groups/{id}/-/packages/pypi/simple}).
     *
     * @param id the id
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void callPackagesPypiSimple(final String id) throws IOException {
        requireNotBlank(id, PARAM_ID);
        caller.send(get(CALL_PACKAGES_PYPI_SIMPLE, id));
    }

    /**
     * Call packages pypi simple by package name ({@code GET /groups/{id}/-/packages/pypi/simple/{package_name}}).
     *
     * @param id the id
     * @param packageName the package name
     * @throws IllegalArgumentException if {@code id} or {@code packageName} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void callPackagesPypiSimpleByPackageName(final String id, final String packageName) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(packageName, PARAM_PACKAGENAME);
        caller.send(get(CALL_PACKAGES_PYPI_SIMPLE_BY_PACKAGE_NAM, id, packageName));
    }

    /**
     * Get packages nuget index ({@code GET /groups/{id}/-/packages/nuget/index}).
     *
     * @param id the id
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabNugetServiceIndex getPackagesNugetIndex(final String id) throws IOException {
        requireNotBlank(id, PARAM_ID);
        return caller.fetch(get(GET_PACKAGES_NUGET_INDEX, id), GitLabNugetServiceIndex.class);
    }

    /**
     * Call packages nuget symbolfile ({@code GET
     * /groups/{id}/-/packages/nuget/symbolfiles/{file_name}/{signature}/{same_file_name}}).
     *
     * @param id the id
     * @param fileName the file name
     * @param signature the signature
     * @param sameFileName the same file name
     * @throws IllegalArgumentException if {@code id}, {@code fileName}, {@code signature} or {@code sameFileName} is
     *     blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void callPackagesNugetSymbolfile(
            final String id, final String fileName, final String signature, final String sameFileName)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(fileName, "fileName");
        requireNotBlank(signature, "signature");
        requireNotBlank(sameFileName, "sameFileName");
        caller.send(get(CALL_PACKAGES_NUGET_SYMBOLFILE, id, fileName, signature, sameFileName));
    }

    /**
     * Call packages nuget v2 ({@code GET /groups/{id}/-/packages/nuget/v2}).
     *
     * @param id the id
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void callPackagesNugetV2(final String id) throws IOException {
        requireNotBlank(id, PARAM_ID);
        caller.send(get(CALL_PACKAGES_NUGET_V2, id));
    }

    /**
     * Call packages nuget v2 metadata ({@code GET /groups/{id}/-/packages/nuget/v2/$metadata}).
     *
     * @param id the id
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void callPackagesNugetV2Metadata(final String id) throws IOException {
        requireNotBlank(id, PARAM_ID);
        caller.send(get(CALL_PACKAGES_NUGET_V2_METADATA, id));
    }

    /**
     * Get packages nuget metadata index ({@code GET /groups/{id}/-/packages/nuget/metadata/{package_name}/index}).
     *
     * @param id the id
     * @param packageName the package name
     * @return the resource, or empty when GitLab answers 404
     * @throws IllegalArgumentException if {@code id} or {@code packageName} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Optional<GitLabNugetPackagesMetadata> getPackagesNugetMetadataIndex(
            final String id, final String packageName) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(packageName, PARAM_PACKAGENAME);
        return caller.find(get(GET_PACKAGES_NUGET_METADATA_INDEX, id, packageName), GitLabNugetPackagesMetadata.class);
    }

    /**
     * Get packages nuget metadata ({@code GET
     * /groups/{id}/-/packages/nuget/metadata/{package_name}/{package_version}}).
     *
     * @param id the id
     * @param packageName the package name
     * @param packageVersion the package version
     * @return the resource, or empty when GitLab answers 404
     * @throws IllegalArgumentException if {@code id}, {@code packageName} or {@code packageVersion} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Optional<GitLabNugetPackageMetadata> getPackagesNugetMetadata(
            final String id, final String packageName, final String packageVersion) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(packageName, PARAM_PACKAGENAME);
        requireNotBlank(packageVersion, "packageVersion");
        return caller.find(
                get(GET_PACKAGES_NUGET_METADATA, id, packageName, packageVersion), GitLabNugetPackageMetadata.class);
    }

    /**
     * Get packages nuget query ({@code GET /groups/{id}/-/packages/nuget/query}).
     *
     * @param id the id
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabNugetSearchResults getPackagesNugetQuery(final String id) throws IOException {
        return getPackagesNugetQuery(id, GitLabGroupGetPackagesNugetQueryFilter.empty());
    }

    /**
     * Get packages nuget query ({@code GET /groups/{id}/-/packages/nuget/query}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabNugetSearchResults getPackagesNugetQuery(
            final String id, final GitLabGroupGetPackagesNugetQueryFilter filter) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        return caller.fetch(
                get(GET_PACKAGES_NUGET_QUERY, id).withQuery(filter.toQueryParameters()),
                GitLabNugetSearchResults.class);
    }

    /**
     * List billable members ({@code GET /groups/{id}/billable_members}).
     *
     * @param id the id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabBillableMember> listBillableMembers(final String id) throws IOException {
        return listBillableMembers(id, GitLabGroupListBillableMembersFilter.empty(), GitLabPageRequest.byPage());
    }

    /**
     * List billable members ({@code GET /groups/{id}/billable_members}).
     *
     * @param id the id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabBillableMember> listBillableMembers(final String id, final GitLabPageRequest request)
            throws IOException {
        return listBillableMembers(id, GitLabGroupListBillableMembersFilter.empty(), request);
    }

    /**
     * List billable members ({@code GET /groups/{id}/billable_members}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabBillableMember> listBillableMembers(
            final String id, final GitLabGroupListBillableMembersFilter filter) throws IOException {
        return listBillableMembers(id, filter, GitLabPageRequest.byPage());
    }

    /**
     * List billable members ({@code GET /groups/{id}/billable_members}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabBillableMember> listBillableMembers(
            final String id, final GitLabGroupListBillableMembersFilter filter, final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_BILLABLE_MEMBERS, filter.toQueryParameters(), request, BILLABLE_MEMBER_SPEC, id);
    }

    /**
     * Call packages maven ({@code GET /groups/{id}/-/packages/maven/{path}/{file_name}}).
     *
     * @param id the id
     * @param path the path
     * @param fileName the file name
     * @throws IllegalArgumentException if {@code id}, {@code path} or {@code fileName} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void callPackagesMaven(final String id, final String path, final String fileName) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(path, "path");
        requireNotBlank(fileName, "fileName");
        caller.send(get(CALL_PACKAGES_MAVEN, id, path, fileName));
    }

    /**
     * List packages ({@code GET /groups/{id}/packages}).
     *
     * @param id the id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabPackage> listPackages(final String id) throws IOException {
        return listPackages(id, GitLabGroupListPackagesFilter.empty(), GitLabPageRequest.byPage());
    }

    /**
     * List packages ({@code GET /groups/{id}/packages}).
     *
     * @param id the id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabPackage> listPackages(final String id, final GitLabPageRequest request) throws IOException {
        return listPackages(id, GitLabGroupListPackagesFilter.empty(), request);
    }

    /**
     * List packages ({@code GET /groups/{id}/packages}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabPackage> listPackages(final String id, final GitLabGroupListPackagesFilter filter)
            throws IOException {
        return listPackages(id, filter, GitLabPageRequest.byPage());
    }

    /**
     * List packages ({@code GET /groups/{id}/packages}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabPackage> listPackages(
            final String id, final GitLabGroupListPackagesFilter filter, final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_PACKAGES, filter.toQueryParameters(), request, PACKAGE_SPEC, id);
    }

    /**
     * List debian distributions ({@code GET /groups/{id}/-/debian_distributions}).
     *
     * @param id the id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabPackageDebianDistribution> listDebianDistributions(final String id) throws IOException {
        return listDebianDistributions(
                id, GitLabGroupListDebianDistributionsFilter.empty(), GitLabPageRequest.byPage());
    }

    /**
     * List debian distributions ({@code GET /groups/{id}/-/debian_distributions}).
     *
     * @param id the id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabPackageDebianDistribution> listDebianDistributions(
            final String id, final GitLabPageRequest request) throws IOException {
        return listDebianDistributions(id, GitLabGroupListDebianDistributionsFilter.empty(), request);
    }

    /**
     * List debian distributions ({@code GET /groups/{id}/-/debian_distributions}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabPackageDebianDistribution> listDebianDistributions(
            final String id, final GitLabGroupListDebianDistributionsFilter filter) throws IOException {
        return listDebianDistributions(id, filter, GitLabPageRequest.byPage());
    }

    /**
     * List debian distributions ({@code GET /groups/{id}/-/debian_distributions}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabPackageDebianDistribution> listDebianDistributions(
            final String id, final GitLabGroupListDebianDistributionsFilter filter, final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(
                LIST_DEBIAN_DISTRIBUTIONS, filter.toQueryParameters(), request, PACKAGE_DEBIAN_DISTRIBUTION_SPEC, id);
    }

    /**
     * Create debian distribution ({@code POST /groups/{id}/-/debian_distributions}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPackageDebianDistribution createDebianDistribution(
            final String id, final GitLabGroupCreateDebianDistributionPayload payload) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(post(LIST_DEBIAN_DISTRIBUTIONS, id), payload), GitLabPackageDebianDistribution.class);
    }

    /**
     * Get debian distribution ({@code GET /groups/{id}/-/debian_distributions/{codename}}).
     *
     * @param id the id
     * @param codename the codename
     * @return the resource, or empty when GitLab answers 404
     * @throws IllegalArgumentException if {@code id} or {@code codename} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Optional<GitLabPackageDebianDistribution> getDebianDistribution(final String id, final String codename)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(codename, PARAM_CODENAME);
        return caller.find(get(GET_DEBIAN_DISTRIBUTION, id, codename), GitLabPackageDebianDistribution.class);
    }

    /**
     * Update debian distribution ({@code PUT /groups/{id}/-/debian_distributions/{codename}}).
     *
     * @param id the id
     * @param codename the codename
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} or {@code codename} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPackageDebianDistribution updateDebianDistribution(
            final String id, final String codename, final GitLabGroupUpdateDebianDistributionPayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(codename, PARAM_CODENAME);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(
                caller.json(put(GET_DEBIAN_DISTRIBUTION, id, codename), payload),
                GitLabPackageDebianDistribution.class);
    }

    /**
     * Update debian distribution ({@code PUT /groups/{id}/-/debian_distributions/{codename}}).
     *
     * @param id the id
     * @param codename the codename
     * @return the resource
     * @throws IllegalArgumentException if {@code id} or {@code codename} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPackageDebianDistribution updateDebianDistribution(final String id, final String codename)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(codename, PARAM_CODENAME);
        return caller.fetch(put(GET_DEBIAN_DISTRIBUTION, id, codename), GitLabPackageDebianDistribution.class);
    }

    /**
     * Delete debian distribution ({@code DELETE /groups/{id}/-/debian_distributions/{codename}}).
     *
     * @param id the id
     * @param codename the codename
     * @throws IllegalArgumentException if {@code id} or {@code codename} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void deleteDebianDistribution(final String id, final String codename) throws IOException {
        deleteDebianDistribution(id, codename, GitLabGroupDeleteDebianDistributionFilter.empty());
    }

    /**
     * Delete debian distribution ({@code DELETE /groups/{id}/-/debian_distributions/{codename}}).
     *
     * @param id the id
     * @param codename the codename
     * @param filter the optional query parameters
     * @throws IllegalArgumentException if {@code id} or {@code codename} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void deleteDebianDistribution(
            final String id, final String codename, final GitLabGroupDeleteDebianDistributionFilter filter)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(codename, PARAM_CODENAME);
        requireNonNull(filter, PARAM_FILTER);
        caller.send(delete(GET_DEBIAN_DISTRIBUTION, id, codename).withQuery(filter.toQueryParameters()));
    }

    /**
     * Get debian distributions key asc ({@code GET /groups/{id}/-/debian_distributions/{codename}/key.asc}).
     *
     * @param id the id
     * @param codename the codename
     * @return the resource, or empty when GitLab answers 404
     * @throws IllegalArgumentException if {@code id} or {@code codename} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Optional<GitLabPackageDebianDistribution> getDebianDistributionsKeyAsc(
            final String id, final String codename) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(codename, PARAM_CODENAME);
        return caller.find(get(GET_DEBIAN_DISTRIBUTIONS_KEY_ASC, id, codename), GitLabPackageDebianDistribution.class);
    }

    /**
     * List registry repositories ({@code GET /groups/{id}/registry/repositories}).
     *
     * @param id the id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabContainerRegistryRepository> listRegistryRepositories(final String id) throws IOException {
        return listRegistryRepositories(id, GitLabPageRequest.byPage());
    }

    /**
     * List registry repositories ({@code GET /groups/{id}/registry/repositories}).
     *
     * @param id the id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabContainerRegistryRepository> listRegistryRepositories(
            final String id, final GitLabPageRequest request) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_REGISTRY_REPOSITORIES, Map.of(), request, CONTAINER_REGISTRY_REPOSITORY_SPEC, id);
    }

    /**
     * List clusters ({@code GET /groups/{id}/clusters}).
     *
     * @param id the id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabCluster> listClusters(final String id) throws IOException {
        return listClusters(id, GitLabPageRequest.byPage());
    }

    /**
     * List clusters ({@code GET /groups/{id}/clusters}).
     *
     * @param id the id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabCluster> listClusters(final String id, final GitLabPageRequest request) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_CLUSTERS, Map.of(), request, CLUSTER_SPEC, id);
    }

    /**
     * Get cluster ({@code GET /groups/{id}/clusters/{cluster_id}}).
     *
     * @param id the id
     * @param clusterId the cluster id
     * @return the resource, or empty when GitLab answers 404
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Optional<GitLabClusterGroup> getCluster(final String id, final long clusterId) throws IOException {
        requireNotBlank(id, PARAM_ID);
        return caller.find(get(GET_CLUSTER, id, clusterId), GitLabClusterGroup.class);
    }

    /**
     * Update cluster ({@code PUT /groups/{id}/clusters/{cluster_id}}).
     *
     * @param id the id
     * @param clusterId the cluster id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabClusterGroup updateCluster(
            final String id, final long clusterId, final GitLabGroupUpdateClusterPayload payload) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(GET_CLUSTER, id, clusterId), payload), GitLabClusterGroup.class);
    }

    /**
     * Update cluster ({@code PUT /groups/{id}/clusters/{cluster_id}}).
     *
     * @param id the id
     * @param clusterId the cluster id
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabClusterGroup updateCluster(final String id, final long clusterId) throws IOException {
        requireNotBlank(id, PARAM_ID);
        return caller.fetch(put(GET_CLUSTER, id, clusterId), GitLabClusterGroup.class);
    }

    /**
     * Delete cluster ({@code DELETE /groups/{id}/clusters/{cluster_id}}).
     *
     * @param id the id
     * @param clusterId the cluster id
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void deleteCluster(final String id, final long clusterId) throws IOException {
        requireNotBlank(id, PARAM_ID);
        caller.send(delete(GET_CLUSTER, id, clusterId));
    }

    /**
     * User cluster ({@code POST /groups/{id}/clusters/user}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabClusterGroup userCluster(final String id, final GitLabGroupClusterUserCreatePayload payload)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(USER_CLUSTER, id), payload), GitLabClusterGroup.class);
    }

    /**
     * Get avatar ({@code GET /groups/{id}/avatar}).
     *
     * @param id the id
     * @param out the stream to write the content to
     * @return the number of bytes written
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code out} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public long getAvatar(final String id, final OutputStream out) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(out, "out");
        return caller.download(get(GET_AVATAR, id).withHeader("Accept", "application/octet-stream, */*;q=0.1"), out);
    }

    /**
     * Get avatar ({@code GET /groups/{id}/avatar}).
     *
     * @param id the id
     * @param target the file to write the content to
     * @return the file that was written
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code target} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Path getAvatar(final String id, final Path target) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(target, "target");
        return caller.download(get(GET_AVATAR, id).withHeader("Accept", "application/octet-stream, */*;q=0.1"), target);
    }

    /**
     * List runners ({@code GET /groups/{id}/runners}).
     *
     * @param id the id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabCiRunnerWithUuid> listRunners(final String id) throws IOException {
        return listRunners(id, GitLabGroupListRunnersFilter.empty(), GitLabPageRequest.byPage());
    }

    /**
     * List runners ({@code GET /groups/{id}/runners}).
     *
     * @param id the id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabCiRunnerWithUuid> listRunners(final String id, final GitLabPageRequest request)
            throws IOException {
        return listRunners(id, GitLabGroupListRunnersFilter.empty(), request);
    }

    /**
     * List runners ({@code GET /groups/{id}/runners}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabCiRunnerWithUuid> listRunners(final String id, final GitLabGroupListRunnersFilter filter)
            throws IOException {
        return listRunners(id, filter, GitLabPageRequest.byPage());
    }

    /**
     * List runners ({@code GET /groups/{id}/runners}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabCiRunnerWithUuid> listRunners(
            final String id, final GitLabGroupListRunnersFilter filter, final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_RUNNERS, filter.toQueryParameters(), request, CI_RUNNER_WITH_UUID_SPEC, id);
    }

    /**
     * Reset registration token runner ({@code POST /groups/{id}/runners/reset_registration_token}).
     *
     * @param id the id
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabCiResetTokenResult resetRegistrationTokenRunner(final String id) throws IOException {
        requireNotBlank(id, PARAM_ID);
        return caller.fetch(post(RESET_REGISTRATION_TOKEN_RUNNER, id), GitLabCiResetTokenResult.class);
    }

    /**
     * List ({@code GET /groups}).
     *
     * @return the first page; the others are requested when they are asked for
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabGroup> list() throws IOException {
        return list(GitLabGroupListFilter.empty(), GitLabPageRequest.byPage());
    }

    /**
     * List ({@code GET /groups}).
     *
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabGroup> list(final GitLabPageRequest request) throws IOException {
        return list(GitLabGroupListFilter.empty(), request);
    }

    /**
     * List ({@code GET /groups}).
     *
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabGroup> list(final GitLabGroupListFilter filter) throws IOException {
        return list(filter, GitLabPageRequest.byPage());
    }

    /**
     * List ({@code GET /groups}).
     *
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabGroup> list(final GitLabGroupListFilter filter, final GitLabPageRequest request)
            throws IOException {
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST, filter.toQueryParameters(), request, GROUP_KEYSET_SPEC);
    }

    /**
     * Create ({@code POST /groups}).
     *
     * @param payload the request body
     * @return the resource
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabGroupDetail create(final GitLabGroupCreatePayload payload) throws IOException {
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(LIST), payload), GitLabGroupDetail.class);
    }

    /**
     * Create ({@code POST /groups}).
     *
     * @param form the form to send
     * @return the resource
     * @throws NullPointerException if {@code form} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabGroupDetail create(final MultipartFormData form) throws IOException {
        requireNonNull(form, "form");
        return caller.fetch(caller.multipart(post(LIST), form), GitLabGroupDetail.class);
    }

    /**
     * Get ({@code GET /groups/{id}}).
     *
     * @param id the id
     * @return the resource, or empty when GitLab answers 404
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Optional<GitLabGroupDetail> get(final String id) throws IOException {
        return get(id, GitLabGroupGetFilter.empty());
    }

    /**
     * Get ({@code GET /groups/{id}}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @return the resource, or empty when GitLab answers 404
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public Optional<GitLabGroupDetail> get(final String id, final GitLabGroupGetFilter filter) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        return caller.find(get(GET, id).withQuery(filter.toQueryParameters()), GitLabGroupDetail.class);
    }

    /**
     * Update ({@code PUT /groups/{id}}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabGroupDetail update(final String id, final GitLabGroupUpdatePayload payload) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(put(GET, id), payload), GitLabGroupDetail.class);
    }

    /**
     * Update ({@code PUT /groups/{id}}).
     *
     * @param id the id
     * @param form the form to send
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code form} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabGroupDetail update(final String id, final MultipartFormData form) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(form, "form");
        return caller.fetch(caller.multipart(put(GET, id), form), GitLabGroupDetail.class);
    }

    /**
     * Update ({@code PUT /groups/{id}}).
     *
     * @param id the id
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabGroupDetail update(final String id) throws IOException {
        requireNotBlank(id, PARAM_ID);
        return caller.fetch(put(GET, id), GitLabGroupDetail.class);
    }

    /**
     * Delete ({@code DELETE /groups/{id}}).
     *
     * @param id the id
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void delete(final String id) throws IOException {
        requireNotBlank(id, PARAM_ID);
        caller.send(delete(GET, id));
    }

    /**
     * Archive ({@code POST /groups/{id}/archive}).
     *
     * @param id the id
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabGroup archive(final String id) throws IOException {
        requireNotBlank(id, PARAM_ID);
        return caller.fetch(post(ARCHIVE, id), GitLabGroup.class);
    }

    /**
     * Unarchive ({@code POST /groups/{id}/unarchive}).
     *
     * @param id the id
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabGroup unarchive(final String id) throws IOException {
        requireNotBlank(id, PARAM_ID);
        return caller.fetch(post(UNARCHIVE, id), GitLabGroup.class);
    }

    /**
     * Restore ({@code POST /groups/{id}/restore}).
     *
     * @param id the id
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabGroupDetail restore(final String id) throws IOException {
        requireNotBlank(id, PARAM_ID);
        return caller.fetch(post(RESTORE, id), GitLabGroupDetail.class);
    }

    /**
     * List shared ({@code GET /groups/{id}/groups/shared}).
     *
     * @param id the id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabGroup> listShared(final String id) throws IOException {
        return listShared(id, GitLabGroupListSharedFilter.empty(), GitLabPageRequest.byPage());
    }

    /**
     * List shared ({@code GET /groups/{id}/groups/shared}).
     *
     * @param id the id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabGroup> listShared(final String id, final GitLabPageRequest request) throws IOException {
        return listShared(id, GitLabGroupListSharedFilter.empty(), request);
    }

    /**
     * List shared ({@code GET /groups/{id}/groups/shared}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabGroup> listShared(final String id, final GitLabGroupListSharedFilter filter)
            throws IOException {
        return listShared(id, filter, GitLabPageRequest.byPage());
    }

    /**
     * List shared ({@code GET /groups/{id}/groups/shared}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabGroup> listShared(
            final String id, final GitLabGroupListSharedFilter filter, final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_SHARED, filter.toQueryParameters(), request, GROUP_SPEC, id);
    }

    /**
     * List invited groups ({@code GET /groups/{id}/invited_groups}).
     *
     * @param id the id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabGroup> listInvitedGroups(final String id) throws IOException {
        return listInvitedGroups(id, GitLabGroupListInvitedGroupsFilter.empty(), GitLabPageRequest.byPage());
    }

    /**
     * List invited groups ({@code GET /groups/{id}/invited_groups}).
     *
     * @param id the id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabGroup> listInvitedGroups(final String id, final GitLabPageRequest request)
            throws IOException {
        return listInvitedGroups(id, GitLabGroupListInvitedGroupsFilter.empty(), request);
    }

    /**
     * List invited groups ({@code GET /groups/{id}/invited_groups}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabGroup> listInvitedGroups(final String id, final GitLabGroupListInvitedGroupsFilter filter)
            throws IOException {
        return listInvitedGroups(id, filter, GitLabPageRequest.byPage());
    }

    /**
     * List invited groups ({@code GET /groups/{id}/invited_groups}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabGroup> listInvitedGroups(
            final String id, final GitLabGroupListInvitedGroupsFilter filter, final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_INVITED_GROUPS, filter.toQueryParameters(), request, GROUP_SPEC, id);
    }

    /**
     * List projects ({@code GET /groups/{id}/projects}).
     *
     * @param id the id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabProject> listProjects(final String id) throws IOException {
        return listProjects(id, GitLabGroupListProjectsFilter.empty(), GitLabPageRequest.byPage());
    }

    /**
     * List projects ({@code GET /groups/{id}/projects}).
     *
     * @param id the id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabProject> listProjects(final String id, final GitLabPageRequest request) throws IOException {
        return listProjects(id, GitLabGroupListProjectsFilter.empty(), request);
    }

    /**
     * List projects ({@code GET /groups/{id}/projects}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabProject> listProjects(final String id, final GitLabGroupListProjectsFilter filter)
            throws IOException {
        return listProjects(id, filter, GitLabPageRequest.byPage());
    }

    /**
     * List projects ({@code GET /groups/{id}/projects}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabProject> listProjects(
            final String id, final GitLabGroupListProjectsFilter filter, final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_PROJECTS, filter.toQueryParameters(), request, PROJECT_SPEC, id);
    }

    /**
     * List projects shared ({@code GET /groups/{id}/projects/shared}).
     *
     * @param id the id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabProject> listProjectsShared(final String id) throws IOException {
        return listProjectsShared(id, GitLabGroupListProjectsSharedFilter.empty(), GitLabPageRequest.byPage());
    }

    /**
     * List projects shared ({@code GET /groups/{id}/projects/shared}).
     *
     * @param id the id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabProject> listProjectsShared(final String id, final GitLabPageRequest request)
            throws IOException {
        return listProjectsShared(id, GitLabGroupListProjectsSharedFilter.empty(), request);
    }

    /**
     * List projects shared ({@code GET /groups/{id}/projects/shared}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabProject> listProjectsShared(
            final String id, final GitLabGroupListProjectsSharedFilter filter) throws IOException {
        return listProjectsShared(id, filter, GitLabPageRequest.byPage());
    }

    /**
     * List projects shared ({@code GET /groups/{id}/projects/shared}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabProject> listProjectsShared(
            final String id, final GitLabGroupListProjectsSharedFilter filter, final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_PROJECTS_SHARED, filter.toQueryParameters(), request, PROJECT_SPEC, id);
    }

    /**
     * List group ({@code GET /groups/{id}/subgroups}).
     *
     * @param id the id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabGroup> listGroup(final String id) throws IOException {
        return listGroup(id, GitLabGroupListGroupFilter.empty(), GitLabPageRequest.byPage());
    }

    /**
     * List group ({@code GET /groups/{id}/subgroups}).
     *
     * @param id the id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabGroup> listGroup(final String id, final GitLabPageRequest request) throws IOException {
        return listGroup(id, GitLabGroupListGroupFilter.empty(), request);
    }

    /**
     * List group ({@code GET /groups/{id}/subgroups}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabGroup> listGroup(final String id, final GitLabGroupListGroupFilter filter)
            throws IOException {
        return listGroup(id, filter, GitLabPageRequest.byPage());
    }

    /**
     * List group ({@code GET /groups/{id}/subgroups}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabGroup> listGroup(
            final String id, final GitLabGroupListGroupFilter filter, final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_GROUP, filter.toQueryParameters(), request, GROUP_SPEC, id);
    }

    /**
     * List descendant groups ({@code GET /groups/{id}/descendant_groups}).
     *
     * @param id the id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabGroup> listDescendantGroups(final String id) throws IOException {
        return listDescendantGroups(id, GitLabGroupListDescendantGroupsFilter.empty(), GitLabPageRequest.byPage());
    }

    /**
     * List descendant groups ({@code GET /groups/{id}/descendant_groups}).
     *
     * @param id the id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabGroup> listDescendantGroups(final String id, final GitLabPageRequest request)
            throws IOException {
        return listDescendantGroups(id, GitLabGroupListDescendantGroupsFilter.empty(), request);
    }

    /**
     * List descendant groups ({@code GET /groups/{id}/descendant_groups}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabGroup> listDescendantGroups(
            final String id, final GitLabGroupListDescendantGroupsFilter filter) throws IOException {
        return listDescendantGroups(id, filter, GitLabPageRequest.byPage());
    }

    /**
     * List descendant groups ({@code GET /groups/{id}/descendant_groups}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabGroup> listDescendantGroups(
            final String id, final GitLabGroupListDescendantGroupsFilter filter, final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_DESCENDANT_GROUPS, filter.toQueryParameters(), request, GROUP_SPEC, id);
    }

    /**
     * Create project ({@code POST /groups/{id}/projects/{project_id}}).
     *
     * @param id the id
     * @param projectId the project id
     * @return the resource
     * @throws IllegalArgumentException if {@code id} or {@code projectId} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabGroupDetail createProject(final String id, final String projectId) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNotBlank(projectId, "projectId");
        return caller.fetch(post(CREATE_PROJECT, id, projectId), GitLabGroupDetail.class);
    }

    /**
     * List transfer locations ({@code GET /groups/{id}/transfer_locations}).
     *
     * @param id the id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabGroup> listTransferLocations(final String id) throws IOException {
        return listTransferLocations(id, GitLabGroupListTransferLocationsFilter.empty(), GitLabPageRequest.byPage());
    }

    /**
     * List transfer locations ({@code GET /groups/{id}/transfer_locations}).
     *
     * @param id the id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabGroup> listTransferLocations(final String id, final GitLabPageRequest request)
            throws IOException {
        return listTransferLocations(id, GitLabGroupListTransferLocationsFilter.empty(), request);
    }

    /**
     * List transfer locations ({@code GET /groups/{id}/transfer_locations}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabGroup> listTransferLocations(
            final String id, final GitLabGroupListTransferLocationsFilter filter) throws IOException {
        return listTransferLocations(id, filter, GitLabPageRequest.byPage());
    }

    /**
     * List transfer locations ({@code GET /groups/{id}/transfer_locations}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabPage<GitLabGroup> listTransferLocations(
            final String id, final GitLabGroupListTransferLocationsFilter filter, final GitLabPageRequest request)
            throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_TRANSFER_LOCATIONS, filter.toQueryParameters(), request, GROUP_SPEC, id);
    }

    /**
     * Get transfer ({@code GET /groups/{id}/transfer}).
     *
     * @param id the id
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabNamespaceTransferStatus getTransfer(final String id) throws IOException {
        requireNotBlank(id, PARAM_ID);
        return caller.fetch(get(GET_TRANSFER, id), GitLabNamespaceTransferStatus.class);
    }

    /**
     * Transfer ({@code POST /groups/{id}/transfer}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabGroupDetail transfer(final String id, final GitLabGroupTransferPayload payload) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(GET_TRANSFER, id), payload), GitLabGroupDetail.class);
    }

    /**
     * Transfer ({@code POST /groups/{id}/transfer}).
     *
     * @param id the id
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabGroupDetail transfer(final String id) throws IOException {
        requireNotBlank(id, PARAM_ID);
        return caller.fetch(post(GET_TRANSFER, id), GitLabGroupDetail.class);
    }

    /**
     * Transfer to organization ({@code POST /groups/{id}/transfer_to_organization}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabGroupDetail transferToOrganization(
            final String id, final GitLabGroupTransferToOrganizationPayload payload) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(TRANSFER_TO_ORGANIZATION, id), payload), GitLabGroupDetail.class);
    }

    /**
     * Share ({@code POST /groups/{id}/share}).
     *
     * @param id the id
     * @param payload the request body
     * @return the resource
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code payload} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public GitLabGroupDetail share(final String id, final GitLabGroupSharePayload payload) throws IOException {
        requireNotBlank(id, PARAM_ID);
        requireNonNull(payload, PARAM_PAYLOAD);
        return caller.fetch(caller.json(post(SHARE, id), payload), GitLabGroupDetail.class);
    }

    /**
     * Delete share ({@code DELETE /groups/{id}/share/{group_id}}).
     *
     * @param id the id
     * @param groupId the group id
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void deleteShare(final String id, final long groupId) throws IOException {
        requireNotBlank(id, PARAM_ID);
        caller.send(delete(DELETE_SHARE, id, groupId));
    }

    /**
     * Delete shared project ({@code DELETE /groups/{id}/shared_projects/{project_id}}).
     *
     * @param id the id
     * @param projectId the project id
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     */
    public void deleteSharedProject(final String id, final long projectId) throws IOException {
        requireNotBlank(id, PARAM_ID);
        caller.send(delete(DELETE_SHARED_PROJECT, id, projectId));
    }

    /**
     * Ldap sync ({@code POST /groups/{id}/ldap_sync}).
     *
     * @param id the id
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public void ldapSync(final String id) throws IOException {
        requireTier(GitLabTier.PREMIUM, "postApiV4GroupsIdLdapSync");
        requireNotBlank(id, PARAM_ID);
        caller.send(post(LDAP_SYNC, id));
    }

    /**
     * List audit events ({@code GET /groups/{id}/audit_events}).
     *
     * @param id the id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public GitLabPage<GitLabAuditEvent> listAuditEvents(final String id) throws IOException {
        return listAuditEvents(id, GitLabGroupListAuditEventsFilter.empty(), GitLabPageRequest.byPage());
    }

    /**
     * List audit events ({@code GET /groups/{id}/audit_events}).
     *
     * @param id the id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public GitLabPage<GitLabAuditEvent> listAuditEvents(final String id, final GitLabPageRequest request)
            throws IOException {
        return listAuditEvents(id, GitLabGroupListAuditEventsFilter.empty(), request);
    }

    /**
     * List audit events ({@code GET /groups/{id}/audit_events}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public GitLabPage<GitLabAuditEvent> listAuditEvents(final String id, final GitLabGroupListAuditEventsFilter filter)
            throws IOException {
        return listAuditEvents(id, filter, GitLabPageRequest.byPage());
    }

    /**
     * List audit events ({@code GET /groups/{id}/audit_events}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public GitLabPage<GitLabAuditEvent> listAuditEvents(
            final String id, final GitLabGroupListAuditEventsFilter filter, final GitLabPageRequest request)
            throws IOException {
        requireTier(GitLabTier.PREMIUM, "getApiV4GroupsIdAuditEvents");
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_AUDIT_EVENTS, filter.toQueryParameters(), request, AUDIT_EVENT_KEYSET_SPEC, id);
    }

    /**
     * Get audit event ({@code GET /groups/{id}/audit_events/{audit_event_id}}).
     *
     * @param id the id
     * @param auditEventId the audit event id
     * @return the resource, or empty when GitLab answers 404
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public Optional<GitLabAuditEvent> getAuditEvent(final String id, final long auditEventId) throws IOException {
        requireTier(GitLabTier.PREMIUM, "getApiV4GroupsIdAuditEventsAuditEventId");
        requireNotBlank(id, PARAM_ID);
        return caller.find(get(GET_AUDIT_EVENT, id, auditEventId), GitLabAuditEvent.class);
    }

    /**
     * List saml users ({@code GET /groups/{id}/saml_users}).
     *
     * @param id the id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public GitLabPage<GitLabUserPublic> listSamlUsers(final String id) throws IOException {
        return listSamlUsers(id, GitLabGroupListSamlUsersFilter.empty(), GitLabPageRequest.byPage());
    }

    /**
     * List saml users ({@code GET /groups/{id}/saml_users}).
     *
     * @param id the id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public GitLabPage<GitLabUserPublic> listSamlUsers(final String id, final GitLabPageRequest request)
            throws IOException {
        return listSamlUsers(id, GitLabGroupListSamlUsersFilter.empty(), request);
    }

    /**
     * List saml users ({@code GET /groups/{id}/saml_users}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public GitLabPage<GitLabUserPublic> listSamlUsers(final String id, final GitLabGroupListSamlUsersFilter filter)
            throws IOException {
        return listSamlUsers(id, filter, GitLabPageRequest.byPage());
    }

    /**
     * List saml users ({@code GET /groups/{id}/saml_users}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public GitLabPage<GitLabUserPublic> listSamlUsers(
            final String id, final GitLabGroupListSamlUsersFilter filter, final GitLabPageRequest request)
            throws IOException {
        requireTier(GitLabTier.PREMIUM, "getApiV4GroupsIdSamlUsers");
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_SAML_USERS, filter.toQueryParameters(), request, USER_PUBLIC_SPEC, id);
    }

    /**
     * List provisioned users ({@code GET /groups/{id}/provisioned_users}).
     *
     * @param id the id
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public GitLabPage<GitLabUserPublic> listProvisionedUsers(final String id) throws IOException {
        return listProvisionedUsers(id, GitLabGroupListProvisionedUsersFilter.empty(), GitLabPageRequest.byPage());
    }

    /**
     * List provisioned users ({@code GET /groups/{id}/provisioned_users}).
     *
     * @param id the id
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public GitLabPage<GitLabUserPublic> listProvisionedUsers(final String id, final GitLabPageRequest request)
            throws IOException {
        return listProvisionedUsers(id, GitLabGroupListProvisionedUsersFilter.empty(), request);
    }

    /**
     * List provisioned users ({@code GET /groups/{id}/provisioned_users}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public GitLabPage<GitLabUserPublic> listProvisionedUsers(
            final String id, final GitLabGroupListProvisionedUsersFilter filter) throws IOException {
        return listProvisionedUsers(id, filter, GitLabPageRequest.byPage());
    }

    /**
     * List provisioned users ({@code GET /groups/{id}/provisioned_users}).
     *
     * @param id the id
     * @param filter the optional query parameters
     * @param request the page to start at
     * @return the first page; the others are requested when they are asked for
     * @throws IllegalArgumentException if {@code id} is blank
     * @throws NullPointerException if {@code filter} or {@code request} is {@code null}
     * @throws IOException if the transport fails
     * @throws GitLabApiException if the response is unsuccessful
     * @throws GitLabTierException if the configured tier is lower than premium
     */
    @RequiresTier(GitLabTier.PREMIUM)
    public GitLabPage<GitLabUserPublic> listProvisionedUsers(
            final String id, final GitLabGroupListProvisionedUsersFilter filter, final GitLabPageRequest request)
            throws IOException {
        requireTier(GitLabTier.PREMIUM, "getApiV4GroupsIdProvisionedUsers");
        requireNotBlank(id, PARAM_ID);
        requireNonNull(filter, PARAM_FILTER);
        requireNonNull(request, PARAM_REQUEST);
        return list(LIST_PROVISIONED_USERS, filter.toQueryParameters(), request, USER_PUBLIC_SPEC, id);
    }
}
