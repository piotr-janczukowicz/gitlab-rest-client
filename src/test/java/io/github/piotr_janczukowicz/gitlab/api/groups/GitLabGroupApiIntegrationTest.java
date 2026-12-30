package io.github.piotr_janczukowicz.gitlab.api.groups;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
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
import io.github.piotr_janczukowicz.gitlab.client.GitLabClient;
import io.github.piotr_janczukowicz.gitlab.client.exception.GitLabNotFoundException;
import io.github.piotr_janczukowicz.gitlab.test.GitLabApiStubSupport;
import io.github.piotr_janczukowicz.http.MultipartFormData;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;
import org.junit.jupiter.api.io.TempDir;

@IntegrationTest
class GitLabGroupApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitLabGroupApi, R> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            return request.apply(new GitLabGroupApi(GitLabCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitLabGroupApi> request) throws IOException {
        try (GitLabClient client = GitLabApiStubSupport.client(HTTP)) {
            request.accept(new GitLabGroupApi(GitLabCaller.of(client)));
        }
    }

    @Test
    void createDependencyListExport_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/dependency_list_exports",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabDependencyListExport.class, "dependency-list-export.json")));

        final GitLabDependencyListExport result = call(api -> api.createDependencyListExport(
                "group/sub/project", GroupsCatalogFixtures.groupCreateDependencyListExportPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.dependencyListExport());
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/dependency_list_exports");
        HTTP.verifyBody(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/dependency_list_exports",
                GitLabApiStubSupport.json(GroupsCatalogFixtures.groupCreateDependencyListExportPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/dependency_list_exports",
                "Content-Type",
                "application/json");
    }

    @Test
    void createDependencyListExport_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST, "/api/v4/groups/group%2Fsub%2Fproject/dependency_list_exports", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupApi, Object> request = api -> api.createDependencyListExport(
                "group/sub/project", GroupsCatalogFixtures.groupCreateDependencyListExportPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/dependency_list_exports");
    }

    @Test
    void createDependencyListExportWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/dependency_list_exports",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabDependencyListExport.class, "dependency-list-export.json")));

        final GitLabDependencyListExport result = call(api -> api.createDependencyListExport("group/sub/project"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.dependencyListExport());
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/dependency_list_exports");
        HTTP.verifyAbsentBody(POST, "/api/v4/groups/group%2Fsub%2Fproject/dependency_list_exports");
    }

    @Test
    void createDependencyListExportWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST, "/api/v4/groups/group%2Fsub%2Fproject/dependency_list_exports", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupApi, Object> request = api -> api.createDependencyListExport("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/dependency_list_exports");
    }

    @Test
    void listRepositoryStorageMoves_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/repository_storage_moves",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabGroupRepositoryStorageMove.class, "group-repository-storage-move.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/groups/group%2Fsub%2Fproject/repository_storage_moves?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabGroupRepositoryStorageMove.class, "group-repository-storage-move.json")
                        + "]"));

        final List<GitLabGroupRepositoryStorageMove> items =
                call(api -> api.listRepositoryStorageMoves("group/sub/project").all());

        assertThat(items)
                .containsExactly(
                        CommonCatalogFixtures.groupRepositoryStorageMove(),
                        CommonCatalogFixtures.groupRepositoryStorageMove());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/repository_storage_moves", 2);
    }

    @Test
    void createRepositoryStorageMove_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/repository_storage_moves",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabGroupRepositoryStorageMove.class, "group-repository-storage-move.json")));

        final GitLabGroupRepositoryStorageMove result = call(api -> api.createRepositoryStorageMove(
                "group/sub/project", GroupsCatalogFixtures.groupCreateRepositoryStorageMovePayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.groupRepositoryStorageMove());
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/repository_storage_moves");
        HTTP.verifyBody(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/repository_storage_moves",
                GitLabApiStubSupport.json(GroupsCatalogFixtures.groupCreateRepositoryStorageMovePayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/repository_storage_moves",
                "Content-Type",
                "application/json");
    }

    @Test
    void createRepositoryStorageMove_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST, "/api/v4/groups/group%2Fsub%2Fproject/repository_storage_moves", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupApi, Object> request = api -> api.createRepositoryStorageMove(
                "group/sub/project", GroupsCatalogFixtures.groupCreateRepositoryStorageMovePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/repository_storage_moves");
    }

    @Test
    void createRepositoryStorageMoveWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/repository_storage_moves",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabGroupRepositoryStorageMove.class, "group-repository-storage-move.json")));

        final GitLabGroupRepositoryStorageMove result =
                call(api -> api.createRepositoryStorageMove("group/sub/project"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.groupRepositoryStorageMove());
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/repository_storage_moves");
        HTTP.verifyAbsentBody(POST, "/api/v4/groups/group%2Fsub%2Fproject/repository_storage_moves");
    }

    @Test
    void createRepositoryStorageMoveWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST, "/api/v4/groups/group%2Fsub%2Fproject/repository_storage_moves", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupApi, Object> request = api -> api.createRepositoryStorageMove("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/repository_storage_moves");
    }

    @Test
    void getRepositoryStorageMove_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/repository_storage_moves/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabGroupRepositoryStorageMove.class, "group-repository-storage-move.json")));

        final Optional<GitLabGroupRepositoryStorageMove> result =
                call(api -> api.getRepositoryStorageMove("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.groupRepositoryStorageMove());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/repository_storage_moves/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/repository_storage_moves/3000000000");
    }

    @Test
    void getRepositoryStorageMove_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/repository_storage_moves/3000000000",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabGroupRepositoryStorageMove> result =
                call(api -> api.getRepositoryStorageMove("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/repository_storage_moves/3000000000");
    }

    @Test
    void listManagePersonalAccessTokens_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/manage/personal_access_tokens",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(GitLabPersonalAccessToken.class, "personal-access-token.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/groups/group%2Fsub%2Fproject/manage/personal_access_tokens?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(GitLabPersonalAccessToken.class, "personal-access-token.json") + "]"));

        final List<GitLabPersonalAccessToken> items = call(
                api -> api.listManagePersonalAccessTokens("group/sub/project").all());

        assertThat(items)
                .containsExactly(
                        CommonCatalogFixtures.personalAccessToken(), CommonCatalogFixtures.personalAccessToken());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/manage/personal_access_tokens", 2);
    }

    @Test
    void deleteManagePersonalAccessToken_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/manage/personal_access_tokens/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteManagePersonalAccessToken("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/manage/personal_access_tokens/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/manage/personal_access_tokens/3000000000");
    }

    @Test
    void deleteManagePersonalAccessToken_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/manage/personal_access_tokens/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupApi> request =
                api -> api.deleteManagePersonalAccessToken("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/manage/personal_access_tokens/3000000000");
    }

    @Test
    void rotateManagePersonalAccessToken_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/manage/personal_access_tokens/3000000000/rotate",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabPersonalAccessTokenWithToken.class, "personal-access-token-with-token.json")));

        final GitLabPersonalAccessTokenWithToken result = call(api -> api.rotateManagePersonalAccessToken(
                "group/sub/project",
                3_000_000_000L,
                GroupsCatalogFixtures.groupRotateManagePersonalAccessTokenPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.personalAccessTokenWithToken());
        HTTP.verifyRequested(
                POST, "/api/v4/groups/group%2Fsub%2Fproject/manage/personal_access_tokens/3000000000/rotate");
        HTTP.verifyBody(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/manage/personal_access_tokens/3000000000/rotate",
                GitLabApiStubSupport.json(GroupsCatalogFixtures.groupRotateManagePersonalAccessTokenPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/manage/personal_access_tokens/3000000000/rotate",
                "Content-Type",
                "application/json");
    }

    @Test
    void rotateManagePersonalAccessToken_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/manage/personal_access_tokens/3000000000/rotate",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupApi, Object> request = api -> api.rotateManagePersonalAccessToken(
                "group/sub/project",
                3_000_000_000L,
                GroupsCatalogFixtures.groupRotateManagePersonalAccessTokenPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/groups/group%2Fsub%2Fproject/manage/personal_access_tokens/3000000000/rotate");
    }

    @Test
    void rotateManagePersonalAccessTokenWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/manage/personal_access_tokens/3000000000/rotate",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabPersonalAccessTokenWithToken.class, "personal-access-token-with-token.json")));

        final GitLabPersonalAccessTokenWithToken result =
                call(api -> api.rotateManagePersonalAccessToken("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.personalAccessTokenWithToken());
        HTTP.verifyRequested(
                POST, "/api/v4/groups/group%2Fsub%2Fproject/manage/personal_access_tokens/3000000000/rotate");
        HTTP.verifyAbsentBody(
                POST, "/api/v4/groups/group%2Fsub%2Fproject/manage/personal_access_tokens/3000000000/rotate");
    }

    @Test
    void rotateManagePersonalAccessTokenWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/manage/personal_access_tokens/3000000000/rotate",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupApi, Object> request =
                api -> api.rotateManagePersonalAccessToken("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/groups/group%2Fsub%2Fproject/manage/personal_access_tokens/3000000000/rotate");
    }

    @Test
    void listManageResourceAccessTokens_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/manage/resource_access_tokens",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(GitLabResourceAccessToken.class, "resource-access-token.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/groups/group%2Fsub%2Fproject/manage/resource_access_tokens?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(GitLabResourceAccessToken.class, "resource-access-token.json") + "]"));

        final List<GitLabResourceAccessToken> items = call(
                api -> api.listManageResourceAccessTokens("group/sub/project").all());

        assertThat(items)
                .containsExactly(
                        CommonCatalogFixtures.resourceAccessToken(), CommonCatalogFixtures.resourceAccessToken());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/manage/resource_access_tokens", 2);
    }

    @Test
    void deleteManageResourceAccessToken_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/manage/resource_access_tokens/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteManageResourceAccessToken("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/manage/resource_access_tokens/3000000000");
        HTTP.verifyNoQueryParam(
                DELETE, "/api/v4/groups/group%2Fsub%2Fproject/manage/resource_access_tokens/3000000000", "expires_at");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/manage/resource_access_tokens/3000000000");
    }

    @Test
    void deleteManageResourceAccessToken_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/manage/resource_access_tokens/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupApi> request =
                api -> api.deleteManageResourceAccessToken("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/manage/resource_access_tokens/3000000000");
    }

    @Test
    void rotateManageResourceAccessToken_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/manage/resource_access_tokens/3000000000/rotate",
                GitLabApiStubSupport.noContent());

        run(api -> api.rotateManageResourceAccessToken(
                "group/sub/project",
                3_000_000_000L,
                GroupsCatalogFixtures.groupRotateManageResourceAccessTokenPayload()));

        HTTP.verifyRequested(
                POST, "/api/v4/groups/group%2Fsub%2Fproject/manage/resource_access_tokens/3000000000/rotate");
        HTTP.verifyBody(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/manage/resource_access_tokens/3000000000/rotate",
                GitLabApiStubSupport.json(GroupsCatalogFixtures.groupRotateManageResourceAccessTokenPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/manage/resource_access_tokens/3000000000/rotate",
                "Content-Type",
                "application/json");
    }

    @Test
    void rotateManageResourceAccessToken_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/manage/resource_access_tokens/3000000000/rotate",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupApi> request = api -> api.rotateManageResourceAccessToken(
                "group/sub/project",
                3_000_000_000L,
                GroupsCatalogFixtures.groupRotateManageResourceAccessTokenPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/groups/group%2Fsub%2Fproject/manage/resource_access_tokens/3000000000/rotate");
    }

    @Test
    void rotateManageResourceAccessTokenWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/manage/resource_access_tokens/3000000000/rotate",
                GitLabApiStubSupport.noContent());

        run(api -> api.rotateManageResourceAccessToken("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(
                POST, "/api/v4/groups/group%2Fsub%2Fproject/manage/resource_access_tokens/3000000000/rotate");
        HTTP.verifyAbsentBody(
                POST, "/api/v4/groups/group%2Fsub%2Fproject/manage/resource_access_tokens/3000000000/rotate");
    }

    @Test
    void rotateManageResourceAccessTokenWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/manage/resource_access_tokens/3000000000/rotate",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupApi> request =
                api -> api.rotateManageResourceAccessToken("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                POST, "/api/v4/groups/group%2Fsub%2Fproject/manage/resource_access_tokens/3000000000/rotate");
    }

    @Test
    void listManageSshKeys_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/manage/ssh_keys",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(GitLabSshKeyWithUserId.class, "ssh-key-with-user-id.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/groups/group%2Fsub%2Fproject/manage/ssh_keys?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabSshKeyWithUserId.class, "ssh-key-with-user-id.json") + "]"));

        final List<GitLabSshKeyWithUserId> items =
                call(api -> api.listManageSshKeys("group/sub/project").all());

        assertThat(items)
                .containsExactly(GroupsCatalogFixtures.sshKeyWithUserId(), GroupsCatalogFixtures.sshKeyWithUserId());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/manage/ssh_keys", 2);
    }

    @Test
    void deleteManageSshKey_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/manage/ssh_keys/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteManageSshKey("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/manage/ssh_keys/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/manage/ssh_keys/3000000000");
    }

    @Test
    void deleteManageSshKey_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/manage/ssh_keys/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupApi> request = api -> api.deleteManageSshKey("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/manage/ssh_keys/3000000000");
    }

    @Test
    void getSaml_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/saml/uid",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabIdentityDetail.class, "identity-detail.json")));

        final Optional<GitLabIdentityDetail> result = call(api -> api.getSaml("group/sub/project", "uid"));

        assertThat(result).contains(CommonCatalogFixtures.identityDetail());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/saml/uid");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/saml/uid");
    }

    @Test
    void getSaml_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/groups/group%2Fsub%2Fproject/saml/uid", GitLabApiStubSupport.notFound());

        final Optional<GitLabIdentityDetail> result = call(api -> api.getSaml("group/sub/project", "uid"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/saml/uid");
    }

    @Test
    void updateSaml_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/api/v4/groups/group%2Fsub%2Fproject/saml/uid",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabIdentityDetail.class, "identity-detail.json")));

        final GitLabIdentityDetail result =
                call(api -> api.updateSaml("group/sub/project", "uid", GroupsCatalogFixtures.groupUpdateSamlPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.identityDetail());
        HTTP.verifyRequested(PATCH, "/api/v4/groups/group%2Fsub%2Fproject/saml/uid");
        HTTP.verifyBody(
                PATCH,
                "/api/v4/groups/group%2Fsub%2Fproject/saml/uid",
                GitLabApiStubSupport.json(GroupsCatalogFixtures.groupUpdateSamlPayload()));
        HTTP.verifyHeader(PATCH, "/api/v4/groups/group%2Fsub%2Fproject/saml/uid", "Content-Type", "application/json");
    }

    @Test
    void updateSaml_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/api/v4/groups/group%2Fsub%2Fproject/saml/uid", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupApi, Object> request =
                api -> api.updateSaml("group/sub/project", "uid", GroupsCatalogFixtures.groupUpdateSamlPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/api/v4/groups/group%2Fsub%2Fproject/saml/uid");
    }

    @Test
    void deleteSaml_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/saml/uid", GitLabApiStubSupport.noContent());

        run(api -> api.deleteSaml("group/sub/project", "uid"));

        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/saml/uid");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/saml/uid");
    }

    @Test
    void deleteSaml_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/saml/uid", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupApi> request = api -> api.deleteSaml("group/sub/project", "uid");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/saml/uid");
    }

    @Test
    void getScim_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/scim/uid",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabIdentityDetail.class, "identity-detail.json")));

        final Optional<GitLabIdentityDetail> result = call(api -> api.getScim("group/sub/project", "uid"));

        assertThat(result).contains(CommonCatalogFixtures.identityDetail());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/scim/uid");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/scim/uid");
    }

    @Test
    void getScim_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/groups/group%2Fsub%2Fproject/scim/uid", GitLabApiStubSupport.notFound());

        final Optional<GitLabIdentityDetail> result = call(api -> api.getScim("group/sub/project", "uid"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/scim/uid");
    }

    @Test
    void updateScim_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/api/v4/groups/group%2Fsub%2Fproject/scim/uid",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabIdentityDetail.class, "identity-detail.json")));

        final GitLabIdentityDetail result =
                call(api -> api.updateScim("group/sub/project", "uid", GroupsCatalogFixtures.groupUpdateScimPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.identityDetail());
        HTTP.verifyRequested(PATCH, "/api/v4/groups/group%2Fsub%2Fproject/scim/uid");
        HTTP.verifyBody(
                PATCH,
                "/api/v4/groups/group%2Fsub%2Fproject/scim/uid",
                GitLabApiStubSupport.json(GroupsCatalogFixtures.groupUpdateScimPayload()));
        HTTP.verifyHeader(PATCH, "/api/v4/groups/group%2Fsub%2Fproject/scim/uid", "Content-Type", "application/json");
    }

    @Test
    void updateScim_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/api/v4/groups/group%2Fsub%2Fproject/scim/uid", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupApi, Object> request =
                api -> api.updateScim("group/sub/project", "uid", GroupsCatalogFixtures.groupUpdateScimPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/api/v4/groups/group%2Fsub%2Fproject/scim/uid");
    }

    @Test
    void deleteScim_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/scim/uid", GitLabApiStubSupport.noContent());

        run(api -> api.deleteScim("group/sub/project", "uid"));

        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/scim/uid");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/scim/uid");
    }

    @Test
    void deleteScim_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/scim/uid", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupApi> request = api -> api.deleteScim("group/sub/project", "uid");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/scim/uid");
    }

    @Test
    void listApprovalRules_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/approval_rules",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(GitLabGroupApprovalRule.class, "group-approval-rule.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/groups/group%2Fsub%2Fproject/approval_rules?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabGroupApprovalRule.class, "group-approval-rule.json") + "]"));

        final List<GitLabGroupApprovalRule> items =
                call(api -> api.listApprovalRules("group/sub/project").all());

        assertThat(items)
                .containsExactly(GroupsCatalogFixtures.groupApprovalRule(), GroupsCatalogFixtures.groupApprovalRule());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/approval_rules", 2);
    }

    @Test
    void createApprovalRule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/approval_rules",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabGroupApprovalRule.class, "group-approval-rule.json")));

        final GitLabGroupApprovalRule result = call(api ->
                api.createApprovalRule("group/sub/project", GroupsCatalogFixtures.groupCreateApprovalRulePayload()));

        assertThat(result).isEqualTo(GroupsCatalogFixtures.groupApprovalRule());
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/approval_rules");
        HTTP.verifyBody(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/approval_rules",
                GitLabApiStubSupport.json(GroupsCatalogFixtures.groupCreateApprovalRulePayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/groups/group%2Fsub%2Fproject/approval_rules", "Content-Type", "application/json");
    }

    @Test
    void createApprovalRule_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/groups/group%2Fsub%2Fproject/approval_rules", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupApi, Object> request = api ->
                api.createApprovalRule("group/sub/project", GroupsCatalogFixtures.groupCreateApprovalRulePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/approval_rules");
    }

    @Test
    void updateApprovalRule_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/approval_rules/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabGroupApprovalRule.class, "group-approval-rule.json")));

        final GitLabGroupApprovalRule result = call(api -> api.updateApprovalRule(
                "group/sub/project", 3_000_000_000L, GroupsCatalogFixtures.groupUpdateApprovalRulePayload()));

        assertThat(result).isEqualTo(GroupsCatalogFixtures.groupApprovalRule());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/approval_rules/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/approval_rules/3000000000",
                GitLabApiStubSupport.json(GroupsCatalogFixtures.groupUpdateApprovalRulePayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/approval_rules/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateApprovalRule_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/approval_rules/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupApi, Object> request = api -> api.updateApprovalRule(
                "group/sub/project", 3_000_000_000L, GroupsCatalogFixtures.groupUpdateApprovalRulePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/approval_rules/3000000000");
    }

    @Test
    void updateApprovalRuleWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/approval_rules/3000000000",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabGroupApprovalRule.class, "group-approval-rule.json")));

        final GitLabGroupApprovalRule result = call(api -> api.updateApprovalRule("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(GroupsCatalogFixtures.groupApprovalRule());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/approval_rules/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/groups/group%2Fsub%2Fproject/approval_rules/3000000000");
    }

    @Test
    void updateApprovalRuleWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/approval_rules/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupApi, Object> request =
                api -> api.updateApprovalRule("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/approval_rules/3000000000");
    }

    @Test
    void callPackagesPypiFile_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/pypi/files/sha256/file_identifier",
                GitLabApiStubSupport.noContent());

        run(api -> api.callPackagesPypiFile("group/sub/project", "sha256", "file_identifier"));

        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/pypi/files/sha256/file_identifier");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/pypi/files/sha256/file_identifier");
    }

    @Test
    void callPackagesPypiFile_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/pypi/files/sha256/file_identifier",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupApi> request =
                api -> api.callPackagesPypiFile("group/sub/project", "sha256", "file_identifier");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/pypi/files/sha256/file_identifier");
    }

    @Test
    void callPackagesPypiSimple_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/pypi/simple", GitLabApiStubSupport.noContent());

        run(api -> api.callPackagesPypiSimple("group/sub/project"));

        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/pypi/simple");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/pypi/simple");
    }

    @Test
    void callPackagesPypiSimple_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/pypi/simple", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupApi> request = api -> api.callPackagesPypiSimple("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/pypi/simple");
    }

    @Test
    void callPackagesPypiSimpleByPackageName_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/pypi/simple/package_name",
                GitLabApiStubSupport.noContent());

        run(api -> api.callPackagesPypiSimpleByPackageName("group/sub/project", "package_name"));

        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/pypi/simple/package_name");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/pypi/simple/package_name");
    }

    @Test
    void callPackagesPypiSimpleByPackageName_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/pypi/simple/package_name",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupApi> request =
                api -> api.callPackagesPypiSimpleByPackageName("group/sub/project", "package_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/pypi/simple/package_name");
    }

    @Test
    void getPackagesNugetIndex_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/index",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabNugetServiceIndex.class, "nuget-service-index.json")));

        final GitLabNugetServiceIndex result = call(api -> api.getPackagesNugetIndex("group/sub/project"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.nugetServiceIndex());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/index");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/index");
    }

    @Test
    void getPackagesNugetIndex_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/index", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupApi, Object> request = api -> api.getPackagesNugetIndex("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/index");
    }

    @Test
    void callPackagesNugetSymbolfile_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/symbolfiles/file_name/signature/same_file_name",
                GitLabApiStubSupport.noContent());

        run(api -> api.callPackagesNugetSymbolfile("group/sub/project", "file_name", "signature", "same_file_name"));

        HTTP.verifyRequested(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/symbolfiles/file_name/signature/same_file_name");
        HTTP.verifyAbsentBody(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/symbolfiles/file_name/signature/same_file_name");
    }

    @Test
    void callPackagesNugetSymbolfile_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/symbolfiles/file_name/signature/same_file_name",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupApi> request =
                api -> api.callPackagesNugetSymbolfile("group/sub/project", "file_name", "signature", "same_file_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/symbolfiles/file_name/signature/same_file_name");
    }

    @Test
    void callPackagesNugetV2_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/v2", GitLabApiStubSupport.noContent());

        run(api -> api.callPackagesNugetV2("group/sub/project"));

        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/v2");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/v2");
    }

    @Test
    void callPackagesNugetV2_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/v2", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupApi> request = api -> api.callPackagesNugetV2("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/v2");
    }

    @Test
    void callPackagesNugetV2Metadata_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/v2/$metadata",
                GitLabApiStubSupport.noContent());

        run(api -> api.callPackagesNugetV2Metadata("group/sub/project"));

        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/v2/$metadata");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/v2/$metadata");
    }

    @Test
    void callPackagesNugetV2Metadata_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/v2/$metadata",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupApi> request = api -> api.callPackagesNugetV2Metadata("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/v2/$metadata");
    }

    @Test
    void getPackagesNugetMetadataIndex_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/metadata/package_name/index",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabNugetPackagesMetadata.class, "nuget-packages-metadata.json")));

        final Optional<GitLabNugetPackagesMetadata> result =
                call(api -> api.getPackagesNugetMetadataIndex("group/sub/project", "package_name"));

        assertThat(result).contains(CommonCatalogFixtures.nugetPackagesMetadata());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/metadata/package_name/index");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/metadata/package_name/index");
    }

    @Test
    void getPackagesNugetMetadataIndex_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/metadata/package_name/index",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabNugetPackagesMetadata> result =
                call(api -> api.getPackagesNugetMetadataIndex("group/sub/project", "package_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/metadata/package_name/index");
    }

    @Test
    void getPackagesNugetMetadata_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/metadata/package_name/package_version",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabNugetPackageMetadata.class, "nuget-package-metadata.json")));

        final Optional<GitLabNugetPackageMetadata> result =
                call(api -> api.getPackagesNugetMetadata("group/sub/project", "package_name", "package_version"));

        assertThat(result).contains(CommonCatalogFixtures.nugetPackageMetadata());
        HTTP.verifyRequested(
                GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/metadata/package_name/package_version");
        HTTP.verifyAbsentBody(
                GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/metadata/package_name/package_version");
    }

    @Test
    void getPackagesNugetMetadata_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/metadata/package_name/package_version",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabNugetPackageMetadata> result =
                call(api -> api.getPackagesNugetMetadata("group/sub/project", "package_name", "package_version"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/metadata/package_name/package_version");
    }

    @Test
    void getPackagesNugetQuery_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/query",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabNugetSearchResults.class, "nuget-search-results.json")));

        final GitLabNugetSearchResults result = call(api -> api.getPackagesNugetQuery("group/sub/project"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.nugetSearchResults());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/query");
        HTTP.verifyNoQueryParam(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/query", "q");
        HTTP.verifyNoQueryParam(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/query", "skip");
        HTTP.verifyNoQueryParam(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/query", "take");
        HTTP.verifyNoQueryParam(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/query", "prerelease");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/query");
    }

    @Test
    void getPackagesNugetQuery_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/query", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupApi, Object> request = api -> api.getPackagesNugetQuery("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/nuget/query");
    }

    @Test
    void listBillableMembers_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/billable_members",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabBillableMember.class, "billable-member.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/groups/group%2Fsub%2Fproject/billable_members?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabBillableMember.class, "billable-member.json") + "]"));

        final List<GitLabBillableMember> items =
                call(api -> api.listBillableMembers("group/sub/project").all());

        assertThat(items)
                .containsExactly(GroupsCatalogFixtures.billableMember(), GroupsCatalogFixtures.billableMember());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/billable_members", 2);
    }

    @Test
    void callPackagesMaven_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/maven/path/file_name",
                GitLabApiStubSupport.noContent());

        run(api -> api.callPackagesMaven("group/sub/project", "path", "file_name"));

        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/maven/path/file_name");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/maven/path/file_name");
    }

    @Test
    void callPackagesMaven_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/packages/maven/path/file_name",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupApi> request =
                api -> api.callPackagesMaven("group/sub/project", "path", "file_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/packages/maven/path/file_name");
    }

    @Test
    void listPackages_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/packages",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabPackage.class, "package.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/api/v4/groups/group%2Fsub%2Fproject/packages?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabPackage.class, "package.json") + "]"));

        final List<GitLabPackage> items =
                call(api -> api.listPackages("group/sub/project").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.packageValue(), CommonCatalogFixtures.packageValue());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/packages", 2);
    }

    @Test
    void listDebianDistributions_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabPackageDebianDistribution.class, "package-debian-distribution.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabPackageDebianDistribution.class, "package-debian-distribution.json")
                        + "]"));

        final List<GitLabPackageDebianDistribution> items =
                call(api -> api.listDebianDistributions("group/sub/project").all());

        assertThat(items)
                .containsExactly(
                        CommonCatalogFixtures.packageDebianDistribution(),
                        CommonCatalogFixtures.packageDebianDistribution());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions", 2);
    }

    @Test
    void createDebianDistribution_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabPackageDebianDistribution.class, "package-debian-distribution.json")));

        final GitLabPackageDebianDistribution result = call(api -> api.createDebianDistribution(
                "group/sub/project", GroupsCatalogFixtures.groupCreateDebianDistributionPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.packageDebianDistribution());
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions");
        HTTP.verifyBody(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions",
                GitLabApiStubSupport.json(GroupsCatalogFixtures.groupCreateDebianDistributionPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions",
                "Content-Type",
                "application/json");
    }

    @Test
    void createDebianDistribution_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupApi, Object> request = api -> api.createDebianDistribution(
                "group/sub/project", GroupsCatalogFixtures.groupCreateDebianDistributionPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions");
    }

    @Test
    void getDebianDistribution_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions/codename",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabPackageDebianDistribution.class, "package-debian-distribution.json")));

        final Optional<GitLabPackageDebianDistribution> result =
                call(api -> api.getDebianDistribution("group/sub/project", "codename"));

        assertThat(result).contains(CommonCatalogFixtures.packageDebianDistribution());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions/codename");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions/codename");
    }

    @Test
    void getDebianDistribution_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions/codename",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabPackageDebianDistribution> result =
                call(api -> api.getDebianDistribution("group/sub/project", "codename"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions/codename");
    }

    @Test
    void updateDebianDistribution_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions/codename",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabPackageDebianDistribution.class, "package-debian-distribution.json")));

        final GitLabPackageDebianDistribution result = call(api -> api.updateDebianDistribution(
                "group/sub/project", "codename", GroupsCatalogFixtures.groupUpdateDebianDistributionPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.packageDebianDistribution());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions/codename");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions/codename",
                GitLabApiStubSupport.json(GroupsCatalogFixtures.groupUpdateDebianDistributionPayload()));
        HTTP.verifyHeader(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions/codename",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateDebianDistribution_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions/codename",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupApi, Object> request = api -> api.updateDebianDistribution(
                "group/sub/project", "codename", GroupsCatalogFixtures.groupUpdateDebianDistributionPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions/codename");
    }

    @Test
    void updateDebianDistributionWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions/codename",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabPackageDebianDistribution.class, "package-debian-distribution.json")));

        final GitLabPackageDebianDistribution result =
                call(api -> api.updateDebianDistribution("group/sub/project", "codename"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.packageDebianDistribution());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions/codename");
        HTTP.verifyAbsentBody(PUT, "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions/codename");
    }

    @Test
    void updateDebianDistributionWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions/codename",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupApi, Object> request =
                api -> api.updateDebianDistribution("group/sub/project", "codename");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions/codename");
    }

    @Test
    void deleteDebianDistribution_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions/codename",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteDebianDistribution("group/sub/project", "codename"));

        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions/codename");
        HTTP.verifyNoQueryParam(
                DELETE, "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions/codename", "suite");
        HTTP.verifyNoQueryParam(
                DELETE, "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions/codename", "origin");
        HTTP.verifyNoQueryParam(
                DELETE, "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions/codename", "label");
        HTTP.verifyNoQueryParam(
                DELETE, "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions/codename", "version");
        HTTP.verifyNoQueryParam(
                DELETE, "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions/codename", "description");
        HTTP.verifyNoQueryParam(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions/codename",
                "valid_time_duration_seconds");
        HTTP.verifyNoQueryParam(
                DELETE, "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions/codename", "components");
        HTTP.verifyNoQueryParam(
                DELETE, "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions/codename", "architectures");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions/codename");
    }

    @Test
    void deleteDebianDistribution_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions/codename",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupApi> request = api -> api.deleteDebianDistribution("group/sub/project", "codename");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions/codename");
    }

    @Test
    void getDebianDistributionsKeyAsc_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions/codename/key.asc",
                GitLabApiStubSupport.okJson(FileUtils.readString(
                        GitLabPackageDebianDistribution.class, "package-debian-distribution.json")));

        final Optional<GitLabPackageDebianDistribution> result =
                call(api -> api.getDebianDistributionsKeyAsc("group/sub/project", "codename"));

        assertThat(result).contains(CommonCatalogFixtures.packageDebianDistribution());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions/codename/key.asc");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions/codename/key.asc");
    }

    @Test
    void getDebianDistributionsKeyAsc_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions/codename/key.asc",
                GitLabApiStubSupport.notFound());

        final Optional<GitLabPackageDebianDistribution> result =
                call(api -> api.getDebianDistributionsKeyAsc("group/sub/project", "codename"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/-/debian_distributions/codename/key.asc");
    }

    @Test
    void listRegistryRepositories_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/registry/repositories",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitLabContainerRegistryRepository.class, "container-registry-repository.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/groups/group%2Fsub%2Fproject/registry/repositories?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitLabContainerRegistryRepository.class, "container-registry-repository.json")
                        + "]"));

        final List<GitLabContainerRegistryRepository> items =
                call(api -> api.listRegistryRepositories("group/sub/project").all());

        assertThat(items)
                .containsExactly(
                        CommonCatalogFixtures.containerRegistryRepository(),
                        CommonCatalogFixtures.containerRegistryRepository());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/registry/repositories", 2);
    }

    @Test
    void listClusters_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/clusters",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabCluster.class, "cluster.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/api/v4/groups/group%2Fsub%2Fproject/clusters?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabCluster.class, "cluster.json") + "]"));

        final List<GitLabCluster> items =
                call(api -> api.listClusters("group/sub/project").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.cluster(), CommonCatalogFixtures.cluster());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/clusters", 2);
    }

    @Test
    void getCluster_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/clusters/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabClusterGroup.class, "cluster-group.json")));

        final Optional<GitLabClusterGroup> result = call(api -> api.getCluster("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(GroupsCatalogFixtures.clusterGroup());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/clusters/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/clusters/3000000000");
    }

    @Test
    void getCluster_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/groups/group%2Fsub%2Fproject/clusters/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabClusterGroup> result = call(api -> api.getCluster("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/clusters/3000000000");
    }

    @Test
    void updateCluster_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/clusters/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabClusterGroup.class, "cluster-group.json")));

        final GitLabClusterGroup result = call(api -> api.updateCluster(
                "group/sub/project", 3_000_000_000L, GroupsCatalogFixtures.groupUpdateClusterPayload()));

        assertThat(result).isEqualTo(GroupsCatalogFixtures.clusterGroup());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/clusters/3000000000");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/clusters/3000000000",
                GitLabApiStubSupport.json(GroupsCatalogFixtures.groupUpdateClusterPayload()));
        HTTP.verifyHeader(
                PUT, "/api/v4/groups/group%2Fsub%2Fproject/clusters/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateCluster_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/clusters/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupApi, Object> request = api -> api.updateCluster(
                "group/sub/project", 3_000_000_000L, GroupsCatalogFixtures.groupUpdateClusterPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/clusters/3000000000");
    }

    @Test
    void updateClusterWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject/clusters/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabClusterGroup.class, "cluster-group.json")));

        final GitLabClusterGroup result = call(api -> api.updateCluster("group/sub/project", 3_000_000_000L));

        assertThat(result).isEqualTo(GroupsCatalogFixtures.clusterGroup());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/clusters/3000000000");
        HTTP.verifyAbsentBody(PUT, "/api/v4/groups/group%2Fsub%2Fproject/clusters/3000000000");
    }

    @Test
    void updateClusterWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject/clusters/3000000000", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupApi, Object> request =
                api -> api.updateCluster("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject/clusters/3000000000");
    }

    @Test
    void deleteCluster_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/clusters/3000000000", GitLabApiStubSupport.noContent());

        run(api -> api.deleteCluster("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/clusters/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/clusters/3000000000");
    }

    @Test
    void deleteCluster_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/clusters/3000000000", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupApi> request = api -> api.deleteCluster("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/clusters/3000000000");
    }

    @Test
    void userCluster_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/clusters/user",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabClusterGroup.class, "cluster-group.json")));

        final GitLabClusterGroup result = call(
                api -> api.userCluster("group/sub/project", GroupsCatalogFixtures.groupClusterUserCreatePayload()));

        assertThat(result).isEqualTo(GroupsCatalogFixtures.clusterGroup());
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/clusters/user");
        HTTP.verifyBody(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/clusters/user",
                GitLabApiStubSupport.json(GroupsCatalogFixtures.groupClusterUserCreatePayload()));
        HTTP.verifyHeader(
                POST, "/api/v4/groups/group%2Fsub%2Fproject/clusters/user", "Content-Type", "application/json");
    }

    @Test
    void userCluster_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/groups/group%2Fsub%2Fproject/clusters/user", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupApi, Object> request =
                api -> api.userCluster("group/sub/project", GroupsCatalogFixtures.groupClusterUserCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/clusters/user");
    }

    @Test
    void getAvatar_shouldWriteTheBytes_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/avatar",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.getAvatar("group/sub/project", out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/avatar");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/avatar");
        HTTP.verifyHeader(
                GET, "/api/v4/groups/group%2Fsub%2Fproject/avatar", "Accept", "application/octet-stream, */*;q=0.1");
    }

    @Test
    void getAvatar_shouldWriteTheFile_whenTheTargetIsAPath(@TempDir final Path directory) throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/avatar",
                StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final Path target = directory.resolve("download.bin");

        final Path written = call(api -> api.getAvatar("group/sub/project", target));

        assertThat(written).hasBinaryContent(new byte[] {1, 2, 3});
    }

    @Test
    void listRunners_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/runners",
                GitLabApiStubSupport.okJson("["
                                + FileUtils.readString(GitLabCiRunnerWithUuid.class, "ci-runner-with-uuid.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/api/v4/groups/group%2Fsub%2Fproject/runners?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabCiRunnerWithUuid.class, "ci-runner-with-uuid.json") + "]"));

        final List<GitLabCiRunnerWithUuid> items =
                call(api -> api.listRunners("group/sub/project").all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.ciRunnerWithUuid(), CommonCatalogFixtures.ciRunnerWithUuid());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/runners", 2);
    }

    @Test
    void resetRegistrationTokenRunner_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/runners/reset_registration_token",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabCiResetTokenResult.class, "ci-reset-token-result.json")));

        final GitLabCiResetTokenResult result = call(api -> api.resetRegistrationTokenRunner("group/sub/project"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.ciResetTokenResult());
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/runners/reset_registration_token");
        HTTP.verifyAbsentBody(POST, "/api/v4/groups/group%2Fsub%2Fproject/runners/reset_registration_token");
    }

    @Test
    void resetRegistrationTokenRunner_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/runners/reset_registration_token",
                GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupApi, Object> request = api -> api.resetRegistrationTokenRunner("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/runners/reset_registration_token");
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabGroup.class, "group.json") + "]")
                        .header("Link", "<" + base + "/api/v4/groups?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabGroup.class, "group.json") + "]"));

        final List<GitLabGroup> items = call(api -> api.list().all());

        assertThat(items).containsExactly(CommonCatalogFixtures.group(), CommonCatalogFixtures.group());
        HTTP.verifyRequested(GET, "/api/v4/groups", 2);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGroupDetail.class, "group-detail.json")));

        final GitLabGroupDetail result = call(api -> api.create(GroupsCatalogFixtures.groupCreatePayload()));

        assertThat(result).isEqualTo(GroupsCatalogFixtures.groupDetail());
        HTTP.verifyRequested(POST, "/api/v4/groups");
        HTTP.verifyBody(POST, "/api/v4/groups", GitLabApiStubSupport.json(GroupsCatalogFixtures.groupCreatePayload()));
        HTTP.verifyHeader(POST, "/api/v4/groups", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/groups", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupApi, Object> request =
                api -> api.create(GroupsCatalogFixtures.groupCreatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups");
    }

    @Test
    void createWithForm_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGroupDetail.class, "group-detail.json")));

        final GitLabGroupDetail result = call(api ->
                api.create(MultipartFormData.builder().text("field", "value").build()));

        assertThat(result).isEqualTo(GroupsCatalogFixtures.groupDetail());
        HTTP.verifyRequested(POST, "/api/v4/groups");
    }

    @Test
    void createWithForm_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/groups", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupApi, Object> request = api ->
                api.create(MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGroupDetail.class, "group-detail.json")));

        final Optional<GitLabGroupDetail> result = call(api -> api.get("group/sub/project"));

        assertThat(result).contains(GroupsCatalogFixtures.groupDetail());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject");
        HTTP.verifyNoQueryParam(GET, "/api/v4/groups/group%2Fsub%2Fproject", "with_custom_attributes");
        HTTP.verifyNoQueryParam(GET, "/api/v4/groups/group%2Fsub%2Fproject", "custom_attributes");
        HTTP.verifyNoQueryParam(GET, "/api/v4/groups/group%2Fsub%2Fproject", "with_projects");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/groups/group%2Fsub%2Fproject", GitLabApiStubSupport.notFound());

        final Optional<GitLabGroupDetail> result = call(api -> api.get("group/sub/project"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGroupDetail.class, "group-detail.json")));

        final GitLabGroupDetail result =
                call(api -> api.update("group/sub/project", GroupsCatalogFixtures.groupUpdatePayload()));

        assertThat(result).isEqualTo(GroupsCatalogFixtures.groupDetail());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject");
        HTTP.verifyBody(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject",
                GitLabApiStubSupport.json(GroupsCatalogFixtures.groupUpdatePayload()));
        HTTP.verifyHeader(PUT, "/api/v4/groups/group%2Fsub%2Fproject", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupApi, Object> request =
                api -> api.update("group/sub/project", GroupsCatalogFixtures.groupUpdatePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject");
    }

    @Test
    void updateWithForm_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGroupDetail.class, "group-detail.json")));

        final GitLabGroupDetail result = call(api -> api.update(
                "group/sub/project",
                MultipartFormData.builder().text("field", "value").build()));

        assertThat(result).isEqualTo(GroupsCatalogFixtures.groupDetail());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject");
    }

    @Test
    void updateWithForm_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupApi, Object> request = api -> api.update(
                "group/sub/project",
                MultipartFormData.builder().text("field", "value").build());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/api/v4/groups/group%2Fsub%2Fproject",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGroupDetail.class, "group-detail.json")));

        final GitLabGroupDetail result = call(api -> api.update("group/sub/project"));

        assertThat(result).isEqualTo(GroupsCatalogFixtures.groupDetail());
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject");
        HTTP.verifyAbsentBody(PUT, "/api/v4/groups/group%2Fsub%2Fproject");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/api/v4/groups/group%2Fsub%2Fproject", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupApi, Object> request = api -> api.update("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(PUT, "/api/v4/groups/group%2Fsub%2Fproject");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/groups/group%2Fsub%2Fproject", GitLabApiStubSupport.noContent());

        run(api -> api.delete("group/sub/project"));

        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/groups/group%2Fsub%2Fproject");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/groups/group%2Fsub%2Fproject", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupApi> request = api -> api.delete("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject");
    }

    @Test
    void archive_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/archive",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGroup.class, "group.json")));

        final GitLabGroup result = call(api -> api.archive("group/sub/project"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.group());
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/archive");
        HTTP.verifyAbsentBody(POST, "/api/v4/groups/group%2Fsub%2Fproject/archive");
    }

    @Test
    void archive_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/groups/group%2Fsub%2Fproject/archive", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupApi, Object> request = api -> api.archive("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/archive");
    }

    @Test
    void unarchive_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/unarchive",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGroup.class, "group.json")));

        final GitLabGroup result = call(api -> api.unarchive("group/sub/project"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.group());
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/unarchive");
        HTTP.verifyAbsentBody(POST, "/api/v4/groups/group%2Fsub%2Fproject/unarchive");
    }

    @Test
    void unarchive_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/groups/group%2Fsub%2Fproject/unarchive", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupApi, Object> request = api -> api.unarchive("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/unarchive");
    }

    @Test
    void restore_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/restore",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGroupDetail.class, "group-detail.json")));

        final GitLabGroupDetail result = call(api -> api.restore("group/sub/project"));

        assertThat(result).isEqualTo(GroupsCatalogFixtures.groupDetail());
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/restore");
        HTTP.verifyAbsentBody(POST, "/api/v4/groups/group%2Fsub%2Fproject/restore");
    }

    @Test
    void restore_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/groups/group%2Fsub%2Fproject/restore", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupApi, Object> request = api -> api.restore("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/restore");
    }

    @Test
    void listShared_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/groups/shared",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabGroup.class, "group.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/groups/group%2Fsub%2Fproject/groups/shared?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabGroup.class, "group.json") + "]"));

        final List<GitLabGroup> items =
                call(api -> api.listShared("group/sub/project").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.group(), CommonCatalogFixtures.group());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/groups/shared", 2);
    }

    @Test
    void listInvitedGroups_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/invited_groups",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabGroup.class, "group.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/groups/group%2Fsub%2Fproject/invited_groups?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabGroup.class, "group.json") + "]"));

        final List<GitLabGroup> items =
                call(api -> api.listInvitedGroups("group/sub/project").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.group(), CommonCatalogFixtures.group());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/invited_groups", 2);
    }

    @Test
    void listProjects_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/projects",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabProject.class, "project.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/api/v4/groups/group%2Fsub%2Fproject/projects?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabProject.class, "project.json") + "]"));

        final List<GitLabProject> items =
                call(api -> api.listProjects("group/sub/project").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.project(), CommonCatalogFixtures.project());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/projects", 2);
    }

    @Test
    void listProjectsShared_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/projects/shared",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabProject.class, "project.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/groups/group%2Fsub%2Fproject/projects/shared?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabProject.class, "project.json") + "]"));

        final List<GitLabProject> items =
                call(api -> api.listProjectsShared("group/sub/project").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.project(), CommonCatalogFixtures.project());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/projects/shared", 2);
    }

    @Test
    void listGroup_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/subgroups",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabGroup.class, "group.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/api/v4/groups/group%2Fsub%2Fproject/subgroups?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabGroup.class, "group.json") + "]"));

        final List<GitLabGroup> items =
                call(api -> api.listGroup("group/sub/project").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.group(), CommonCatalogFixtures.group());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/subgroups", 2);
    }

    @Test
    void listDescendantGroups_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/descendant_groups",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabGroup.class, "group.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/groups/group%2Fsub%2Fproject/descendant_groups?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabGroup.class, "group.json") + "]"));

        final List<GitLabGroup> items =
                call(api -> api.listDescendantGroups("group/sub/project").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.group(), CommonCatalogFixtures.group());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/descendant_groups", 2);
    }

    @Test
    void createProject_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/projects/project_id",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGroupDetail.class, "group-detail.json")));

        final GitLabGroupDetail result = call(api -> api.createProject("group/sub/project", "project_id"));

        assertThat(result).isEqualTo(GroupsCatalogFixtures.groupDetail());
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/projects/project_id");
        HTTP.verifyAbsentBody(POST, "/api/v4/groups/group%2Fsub%2Fproject/projects/project_id");
    }

    @Test
    void createProject_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/groups/group%2Fsub%2Fproject/projects/project_id", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupApi, Object> request = api -> api.createProject("group/sub/project", "project_id");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/projects/project_id");
    }

    @Test
    void listTransferLocations_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/transfer_locations",
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabGroup.class, "group.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/groups/group%2Fsub%2Fproject/transfer_locations?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson("[" + FileUtils.readString(GitLabGroup.class, "group.json") + "]"));

        final List<GitLabGroup> items =
                call(api -> api.listTransferLocations("group/sub/project").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.group(), CommonCatalogFixtures.group());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/transfer_locations", 2);
    }

    @Test
    void getTransfer_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/transfer",
                GitLabApiStubSupport.okJson(
                        FileUtils.readString(GitLabNamespaceTransferStatus.class, "namespace-transfer-status.json")));

        final GitLabNamespaceTransferStatus result = call(api -> api.getTransfer("group/sub/project"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.namespaceTransferStatus());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/transfer");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/transfer");
    }

    @Test
    void getTransfer_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/api/v4/groups/group%2Fsub%2Fproject/transfer", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupApi, Object> request = api -> api.getTransfer("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/transfer");
    }

    @Test
    void transfer_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/transfer",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGroupDetail.class, "group-detail.json")));

        final GitLabGroupDetail result =
                call(api -> api.transfer("group/sub/project", GroupsCatalogFixtures.groupTransferPayload()));

        assertThat(result).isEqualTo(GroupsCatalogFixtures.groupDetail());
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/transfer");
        HTTP.verifyBody(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/transfer",
                GitLabApiStubSupport.json(GroupsCatalogFixtures.groupTransferPayload()));
        HTTP.verifyHeader(POST, "/api/v4/groups/group%2Fsub%2Fproject/transfer", "Content-Type", "application/json");
    }

    @Test
    void transfer_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/groups/group%2Fsub%2Fproject/transfer", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupApi, Object> request =
                api -> api.transfer("group/sub/project", GroupsCatalogFixtures.groupTransferPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/transfer");
    }

    @Test
    void transferWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/transfer",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGroupDetail.class, "group-detail.json")));

        final GitLabGroupDetail result = call(api -> api.transfer("group/sub/project"));

        assertThat(result).isEqualTo(GroupsCatalogFixtures.groupDetail());
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/transfer");
        HTTP.verifyAbsentBody(POST, "/api/v4/groups/group%2Fsub%2Fproject/transfer");
    }

    @Test
    void transferWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/groups/group%2Fsub%2Fproject/transfer", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupApi, Object> request = api -> api.transfer("group/sub/project");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/transfer");
    }

    @Test
    void transferToOrganization_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/transfer_to_organization",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGroupDetail.class, "group-detail.json")));

        final GitLabGroupDetail result = call(api -> api.transferToOrganization(
                "group/sub/project", GroupsCatalogFixtures.groupTransferToOrganizationPayload()));

        assertThat(result).isEqualTo(GroupsCatalogFixtures.groupDetail());
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/transfer_to_organization");
        HTTP.verifyBody(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/transfer_to_organization",
                GitLabApiStubSupport.json(GroupsCatalogFixtures.groupTransferToOrganizationPayload()));
        HTTP.verifyHeader(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/transfer_to_organization",
                "Content-Type",
                "application/json");
    }

    @Test
    void transferToOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST, "/api/v4/groups/group%2Fsub%2Fproject/transfer_to_organization", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupApi, Object> request = api -> api.transferToOrganization(
                "group/sub/project", GroupsCatalogFixtures.groupTransferToOrganizationPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/transfer_to_organization");
    }

    @Test
    void share_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/share",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabGroupDetail.class, "group-detail.json")));

        final GitLabGroupDetail result =
                call(api -> api.share("group/sub/project", GroupsCatalogFixtures.groupSharePayload()));

        assertThat(result).isEqualTo(GroupsCatalogFixtures.groupDetail());
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/share");
        HTTP.verifyBody(
                POST,
                "/api/v4/groups/group%2Fsub%2Fproject/share",
                GitLabApiStubSupport.json(GroupsCatalogFixtures.groupSharePayload()));
        HTTP.verifyHeader(POST, "/api/v4/groups/group%2Fsub%2Fproject/share", "Content-Type", "application/json");
    }

    @Test
    void share_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/groups/group%2Fsub%2Fproject/share", GitLabApiStubSupport.notFound());
        final IoFunction<GitLabGroupApi, Object> request =
                api -> api.share("group/sub/project", GroupsCatalogFixtures.groupSharePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/share");
    }

    @Test
    void deleteShare_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/share/3000000000", GitLabApiStubSupport.noContent());

        run(api -> api.deleteShare("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/share/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/share/3000000000");
    }

    @Test
    void deleteShare_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/share/3000000000", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupApi> request = api -> api.deleteShare("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/share/3000000000");
    }

    @Test
    void deleteSharedProject_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/shared_projects/3000000000",
                GitLabApiStubSupport.noContent());

        run(api -> api.deleteSharedProject("group/sub/project", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/shared_projects/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/shared_projects/3000000000");
    }

    @Test
    void deleteSharedProject_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/api/v4/groups/group%2Fsub%2Fproject/shared_projects/3000000000",
                GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupApi> request = api -> api.deleteSharedProject("group/sub/project", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/api/v4/groups/group%2Fsub%2Fproject/shared_projects/3000000000");
    }

    @Test
    void ldapSync_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/api/v4/groups/group%2Fsub%2Fproject/ldap_sync", GitLabApiStubSupport.noContent());

        run(api -> api.ldapSync("group/sub/project"));

        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/ldap_sync");
        HTTP.verifyAbsentBody(POST, "/api/v4/groups/group%2Fsub%2Fproject/ldap_sync");
    }

    @Test
    void ldapSync_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/api/v4/groups/group%2Fsub%2Fproject/ldap_sync", GitLabApiStubSupport.notFound());
        final IoConsumer<GitLabGroupApi> request = api -> api.ldapSync("group/sub/project");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitLabNotFoundException.class);
        HTTP.verifyRequested(POST, "/api/v4/groups/group%2Fsub%2Fproject/ldap_sync");
    }

    @Test
    void listAuditEvents_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/audit_events",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabAuditEvent.class, "audit-event.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/api/v4/groups/group%2Fsub%2Fproject/audit_events?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabAuditEvent.class, "audit-event.json") + "]"));

        final List<GitLabAuditEvent> items =
                call(api -> api.listAuditEvents("group/sub/project").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.auditEvent(), CommonCatalogFixtures.auditEvent());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/audit_events", 2);
    }

    @Test
    void getAuditEvent_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/audit_events/3000000000",
                GitLabApiStubSupport.okJson(FileUtils.readString(GitLabAuditEvent.class, "audit-event.json")));

        final Optional<GitLabAuditEvent> result = call(api -> api.getAuditEvent("group/sub/project", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.auditEvent());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/audit_events/3000000000");
        HTTP.verifyAbsentBody(GET, "/api/v4/groups/group%2Fsub%2Fproject/audit_events/3000000000");
    }

    @Test
    void getAuditEvent_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/api/v4/groups/group%2Fsub%2Fproject/audit_events/3000000000", GitLabApiStubSupport.notFound());

        final Optional<GitLabAuditEvent> result = call(api -> api.getAuditEvent("group/sub/project", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/audit_events/3000000000");
    }

    @Test
    void listSamlUsers_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/saml_users",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabUserPublic.class, "user-public.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/api/v4/groups/group%2Fsub%2Fproject/saml_users?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabUserPublic.class, "user-public.json") + "]"));

        final List<GitLabUserPublic> items =
                call(api -> api.listSamlUsers("group/sub/project").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.userPublic(), CommonCatalogFixtures.userPublic());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/saml_users", 2);
    }

    @Test
    void listProvisionedUsers_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitLabApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/api/v4/groups/group%2Fsub%2Fproject/provisioned_users",
                GitLabApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitLabUserPublic.class, "user-public.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/api/v4/groups/group%2Fsub%2Fproject/provisioned_users?page=2>; rel=\"next\""),
                GitLabApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitLabUserPublic.class, "user-public.json") + "]"));

        final List<GitLabUserPublic> items =
                call(api -> api.listProvisionedUsers("group/sub/project").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.userPublic(), CommonCatalogFixtures.userPublic());
        HTTP.verifyRequested(GET, "/api/v4/groups/group%2Fsub%2Fproject/provisioned_users", 2);
    }
}
