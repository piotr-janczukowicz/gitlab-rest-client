package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAccessLevel;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabPackageType;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

public final class GroupsCatalogFixtures {

    private GroupsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabAiSettings aiSettings() {
        return GitLabAiSettingsBuilder.builder()
                .duoAgentPlatformEnabled(true)
                .duoWorkflowMcpEnabled(true)
                .foundationalAgentsDefaultEnabled(true)
                .aiCatalogRestrictedToGroupHierarchy(true)
                .aiUsageDataCollectionEnabled(true)
                .promptInjectionProtectionLevel(GitLabAiSettingsPromptInjectionProtectionLevel.LOG_ONLY)
                .webSearchEnabled(true)
                .duoProjectMemoryEnabled(true)
                .duoWorkflowFileAttachmentsEnabled(true)
                .externalAgentAuditEventContentEnabled(true)
                .includeRecommendedAllowed(true)
                .allowAllUnixSockets(true)
                .allowProjectExtension(true)
                .requireSandbox(true)
                .minimumAccessLevelExecute(GitLabAiSettingsMinimumAccessLevelExecute.GUEST)
                .minimumAccessLevelExecuteAsync(GitLabAiSettingsMinimumAccessLevelExecuteAsync.DEVELOPER)
                .minimumAccessLevelManage(GitLabAiSettingsMinimumAccessLevelManage.DEVELOPER)
                .minimumAccessLevelEnableOnProjects(GitLabAiSettingsMinimumAccessLevelEnableOnProjects.DEVELOPER)
                .build();
    }

    public static GitLabBillableMember billableMember() {
        return GitLabBillableMemberBuilder.builder()
                .id(3_000_000_000L)
                .username("admin")
                .publicEmail("john@example.com")
                .name("Administrator")
                .state("active")
                .locked(true)
                .avatarUrl("https://gravatar.com/avatar/1")
                .avatarPath("/user/avatar/28/The-Big-Lebowski-400-400.png")
                .customAttributes(List.of(CommonCatalogFixtures.customAttribute()))
                .webUrl("https://gitlab.example.com/root")
                .email("email")
                .lastActivityOn(LocalDate.parse("2026-01-01"))
                .membershipType("membership_type")
                .removable(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .isLastOwner(true)
                .lastLoginAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabClusterGroup clusterGroup() {
        return GitLabClusterGroupBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .domain("domain")
                .enabled(true)
                .managed(true)
                .providerType("provider_type")
                .platformType("platform_type")
                .environmentScope("environment_scope")
                .clusterType("cluster_type")
                .namespacePerEnvironment(true)
                .user(CommonCatalogFixtures.userBasic())
                .platformKubernetes(CommonCatalogFixtures.platformKubernetes())
                .providerGcp(CommonCatalogFixtures.providerGcp())
                .managementProject(CommonCatalogFixtures.projectIdentity())
                .group(CommonCatalogFixtures.basicGroupDetails())
                .build();
    }

    public static GitLabGroupApprovalRule groupApprovalRule() {
        return GitLabGroupApprovalRuleBuilder.builder()
                .id(3_000_000_000L)
                .name("QA")
                .ruleType("regular")
                .eligibleApprovers(List.of(CommonCatalogFixtures.userBasic()))
                .approvalsRequired(1)
                .users(List.of(CommonCatalogFixtures.userBasic()))
                .groups(List.of(CommonCatalogFixtures.group()))
                .containsHiddenGroups(true)
                .reportType("report_type")
                .protectedBranches(List.of(CommonCatalogFixtures.protectedBranch()))
                .appliesToAllProtectedBranches(true)
                .build();
    }

    public static GitLabGroupClusterUserCreatePayload groupClusterUserCreatePayload() {
        return GitLabGroupClusterUserCreatePayloadBuilder.builder()
                .name("name")
                .enabled(true)
                .environmentScope("environment_scope")
                .namespacePerEnvironment(true)
                .domain("domain")
                .managementProjectId(3_000_000_000L)
                .managed(true)
                .platformKubernetesAttributes(groupClusterUserCreatePlatformKubernetesAttributes())
                .build();
    }

    public static GitLabGroupClusterUserCreatePlatformKubernetesAttributes
            groupClusterUserCreatePlatformKubernetesAttributes() {
        return GitLabGroupClusterUserCreatePlatformKubernetesAttributesBuilder.builder()
                .apiUrl("api_url")
                .token("token")
                .caCert("ca_cert")
                .namespace("namespace")
                .authorizationType(
                        GitLabGroupClusterUserCreatePlatformKubernetesAttributesAuthorizationType.UNKNOWN_AUTHORIZATION)
                .build();
    }

    public static GitLabGroupCreateAiSettingsAttributes groupCreateAiSettingsAttributes() {
        return GitLabGroupCreateAiSettingsAttributesBuilder.builder()
                .duoAgentPlatformEnabled(true)
                .duoProjectMemoryEnabled(true)
                .duoWorkflowMcpEnabled(true)
                .aiUsageDataCollectionEnabled(true)
                .aiCatalogRestrictedToGroupHierarchy(true)
                .webSearchEnabled(true)
                .duoWorkflowFileAttachmentsEnabled(true)
                .externalAgentAuditEventContentEnabled(true)
                .foundationalAgentsDefaultEnabled(true)
                .promptInjectionProtectionLevel(
                        GitLabGroupCreateAiSettingsAttributesPromptInjectionProtectionLevel.NO_CHECKS)
                .includeRecommendedAllowed(true)
                .allowAllUnixSockets(true)
                .allowProjectExtension(true)
                .requireSandbox(true)
                .autoModelRoutingEnabled(true)
                .autoModeClassifierEnabled(true)
                .minimumAccessLevelExecute(GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelExecute.N_10)
                .minimumAccessLevelExecuteAsync(
                        GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelExecuteAsync.N_30)
                .minimumAccessLevelManage(GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelManage.N_30)
                .minimumAccessLevelEnableOnProjects(
                        GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelEnableOnProjects.N_30)
                .build();
    }

    public static GitLabGroupCreateApprovalRulePayload groupCreateApprovalRulePayload() {
        return GitLabGroupCreateApprovalRulePayloadBuilder.builder()
                .name("name")
                .approvalsRequired(1)
                .ruleType("regular")
                .userIds(List.of(3_000_000_000L))
                .groupIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitLabGroupCreateDebianDistributionPayload groupCreateDebianDistributionPayload() {
        return GitLabGroupCreateDebianDistributionPayloadBuilder.builder()
                .codename("sid")
                .suite("unstable")
                .origin("Grep")
                .label("grep.be")
                .version("12")
                .description("My description")
                .validTimeDurationSeconds(1)
                .components(List.of("component"))
                .architectures(List.of("architecture"))
                .build();
    }

    public static GitLabGroupCreateDefaultBranchProtectionDefaults groupCreateDefaultBranchProtectionDefaults() {
        return GitLabGroupCreateDefaultBranchProtectionDefaultsBuilder.builder()
                .allowedToPush(List.of(groupCreateDefaultBranchProtectionDefaultsAllowedToPush()))
                .allowForcePush(true)
                .allowedToMerge(List.of(groupCreateDefaultBranchProtectionDefaultsAllowedToMerge()))
                .codeOwnerApprovalRequired(true)
                .developerCanInitialPush(true)
                .build();
    }

    public static GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToMerge
            groupCreateDefaultBranchProtectionDefaultsAllowedToMerge() {
        return GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToMergeBuilder.builder()
                .accessLevel(GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToMergeAccessLevel.DEVELOPER)
                .build();
    }

    public static GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToPush
            groupCreateDefaultBranchProtectionDefaultsAllowedToPush() {
        return GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToPushBuilder.builder()
                .accessLevel(GitLabGroupCreateDefaultBranchProtectionDefaultsAllowedToPushAccessLevel.DEVELOPER)
                .build();
    }

    public static GitLabGroupCreateDependencyListExportPayload groupCreateDependencyListExportPayload() {
        return GitLabGroupCreateDependencyListExportPayloadBuilder.builder()
                .sendEmail(true)
                .exportType(GitLabGroupCreateDependencyListExportType.JSON_ARRAY)
                .build();
    }

    public static GitLabGroupCreateFoundationalAgentsStatuse groupCreateFoundationalAgentsStatuse() {
        return GitLabGroupCreateFoundationalAgentsStatuseBuilder.builder()
                .reference("reference")
                .enabled(true)
                .build();
    }

    public static GitLabGroupCreatePayload groupCreatePayload() {
        return GitLabGroupCreatePayloadBuilder.builder()
                .name("name")
                .path("path")
                .parentId(3_000_000_000L)
                .organizationId(3_000_000_000L)
                .description("description")
                .visibility(GitLabGroupCreateVisibility.PRIVATE)
                .shareWithGroupLock(true)
                .requireTwoFactorAuthentication(true)
                .twoFactorGracePeriod(1)
                .projectCreationLevel(GitLabGroupCreateProjectCreationLevel.NOONE)
                .autoDevopsEnabled(true)
                .subgroupCreationLevel(GitLabGroupCreateSubgroupCreationLevel.OWNER)
                .emailsDisabled(true)
                .emailsEnabled(true)
                .showDiffPreviewInEmail(true)
                .mentionsDisabled(true)
                .lfsEnabled(true)
                .requestAccessEnabled(true)
                .defaultBranch("main")
                .defaultBranchProtection(GitLabGroupCreateDefaultBranchProtection.N_0)
                .defaultBranchProtectionDefaults(groupCreateDefaultBranchProtectionDefaults())
                .enabledGitAccessProtocol(GitLabGroupCreateEnabledGitAccessProtocol.SSH)
                .crmEnabled(true)
                .resourceAccessTokenNotifyInherited(true)
                .lockResourceAccessTokenNotifyInherited(true)
                .membershipLock(true)
                .ldapCn("ldap_cn")
                .ldapAccess(1)
                .sharedRunnersMinutesLimit(1)
                .extraSharedRunnersMinutesLimit(1)
                .wikiAccessLevel(GitLabGroupCreateWikiAccessLevel.DISABLED)
                .duoAvailability(GitLabGroupCreateDuoAvailability.ALWAYS_ON)
                .duoRemoteFlowsAvailability(true)
                .duoFoundationalFlowsAvailability(true)
                .duoScheduledAutomationsAvailability(true)
                .duoCodeSuggestionsAvailability(true)
                .duoCustomAgentsAvailability(true)
                .duoCustomFlowsAvailability(true)
                .duoExternalAgentsAvailability(true)
                .toolApprovalForSessionAvailability(GitLabGroupCreateToolApprovalForSessionAvailability.DEFAULT_ON)
                .duoAutoModeAvailability(GitLabGroupCreateDuoAutoModeAvailability.DEFAULT_ON)
                .amazonQAutoReviewEnabled(true)
                .experimentFeaturesEnabled(true)
                .modelPromptCacheEnabled(true)
                .foundationalAgentsStatuses(List.of(groupCreateFoundationalAgentsStatuse()))
                .aiSettingsAttributes(groupCreateAiSettingsAttributes())
                .build();
    }

    public static GitLabGroupCreateRepositoryStorageMovePayload groupCreateRepositoryStorageMovePayload() {
        return GitLabGroupCreateRepositoryStorageMovePayloadBuilder.builder()
                .destinationStorageName("destination_storage_name")
                .build();
    }

    public static GitLabGroupDeleteDebianDistributionFilter groupDeleteDebianDistributionFilter() {
        return GitLabGroupDeleteDebianDistributionFilterBuilder.builder()
                .suite("suite")
                .origin("origin")
                .label("label")
                .version("1.0-1")
                .description("description")
                .validTimeDurationSeconds(1)
                .components(List.of("component"))
                .architectures(List.of("architecture"))
                .build();
    }

    public static GitLabGroupDeleteManageResourceAccessTokenFilter groupDeleteManageResourceAccessTokenFilter() {
        return GitLabGroupDeleteManageResourceAccessTokenFilterBuilder.builder()
                .expiresAt(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitLabGroupDetail groupDetail() {
        return GitLabGroupDetailBuilder.builder()
                .id(3_000_000_000L)
                .webUrl("http://gitlab.example.com/groups/diaspora")
                .name("Diaspora")
                .path("path")
                .description("description")
                .visibility(GitLabVisibility.PRIVATE)
                .shareWithGroupLock(true)
                .requireTwoFactorAuthentication(true)
                .twoFactorGracePeriod(1)
                .projectCreationLevel("project_creation_level")
                .autoDevopsEnabled(true)
                .subgroupCreationLevel("subgroup_creation_level")
                .emailsDisabled(true)
                .emailsEnabled(true)
                .showDiffPreviewInEmail(true)
                .mentionsDisabled(true)
                .lfsEnabled(true)
                .archived(true)
                .mathRenderingLimitsEnabled(true)
                .lockMathRenderingLimitsEnabled(true)
                .crmEnabled(true)
                .resourceAccessTokenNotifyInherited(true)
                .lockResourceAccessTokenNotifyInherited(true)
                .defaultBranch("default_branch")
                .defaultBranchProtection(1)
                .defaultBranchProtectionDefaults(groupDetailDefaultBranchProtectionDefaults())
                .avatarUrl("avatar_url")
                .requestAccessEnabled(true)
                .fullName("full_name")
                .fullPath("full_path")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .parentId(3_000_000_000L)
                .organizationId(3_000_000_000L)
                .sharedRunnersSetting("shared_runners_setting")
                .maxArtifactsSize(3_000_000_000L)
                .customAttributes(List.of(CommonCatalogFixtures.customAttribute()))
                .statistics(groupDetailStatistics())
                .markedForDeletionOn(LocalDate.parse("2026-01-01"))
                .rootStorageStatistics(CommonCatalogFixtures.namespaceRootStorageStatistics())
                .ldapCn("ldap_cn")
                .ldapAccess(1)
                .ldapGroupLinks(List.of(CommonCatalogFixtures.ldapGroupLink()))
                .samlGroupLinks(List.of(CommonCatalogFixtures.samlGroupLink()))
                .fileTemplateProjectId(3_000_000_000L)
                .wikiAccessLevel("wiki_access_level")
                .repositoryStorage("repository_storage")
                .duoCoreFeaturesEnabled(true)
                .duoFeaturesEnabled(true)
                .lockDuoFeaturesEnabled(true)
                .duoCodeSuggestionsEnabled(true)
                .lockDuoCodeSuggestionsEnabled(true)
                .autoDuoCodeReviewEnabled(true)
                .duoCodeReviewLevelAllowed(true)
                .duoCodeReviewDefaultLevel("lite")
                .duoCodeReviewDecisionsEnabled(true)
                .webBasedCommitSigningEnabled(true)
                .allowPersonalSnippets(true)
                .duoNamespaceAccessRules(List.of(Map.of("key", "value")))
                .builtInProjectTemplatesEnabled(true)
                .lockBuiltInProjectTemplatesEnabled(true)
                .requireShaForMerge(true)
                .lockRequireShaForMerge(true)
                .requireTwoFactorAuthenticationFromAncestor(true)
                .markedForDeletion(true)
                .sharedWithGroups(List.of(Map.of("key", "value")))
                .runnersToken("b8bc4a7a29eb76ea83cf79e4908c2b")
                .enabledGitAccessProtocol("ssh")
                .preventSharingGroupsOutsideHierarchy(true)
                .stepUpAuthRequiredOauthProvider("step_up_auth_required_oauth_provider")
                .projects(List.of(CommonCatalogFixtures.project()))
                .sharedProjects(List.of(CommonCatalogFixtures.project()))
                .sharedRunnersMinutesLimit(1)
                .extraSharedRunnersMinutesLimit(1)
                .preventForkingOutsideGroup(true)
                .serviceAccessTokensExpirationEnforced(true)
                .experimentFeaturesEnabled(true)
                .aiSettings(aiSettings())
                .duoRemoteFlowsEnabled(true)
                .lockDuoRemoteFlowsEnabled(true)
                .aiGovernanceEnabled(true)
                .lockAiGovernanceEnabled(true)
                .aiGovernanceDapDashboardEnabled(true)
                .lockAiGovernanceDapDashboardEnabled(true)
                .aiGovernanceExternalAgentsDashboardEnabled(true)
                .lockAiGovernanceExternalAgentsDashboardEnabled(true)
                .aiGovernanceMcpAuditingEnabled(true)
                .lockAiGovernanceMcpAuditingEnabled(true)
                .membershipLock(true)
                .ipRestrictionRanges("ip_restriction_ranges")
                .allowedEmailDomainsList("allowed_email_domains_list")
                .onlyAllowMergeIfPipelineSucceeds(true)
                .allowMergeOnSkippedPipeline(true)
                .onlyAllowMergeIfAllDiscussionsAreResolved(true)
                .uniqueProjectDownloadLimit(1)
                .uniqueProjectDownloadLimitIntervalInSeconds(1)
                .uniqueProjectDownloadLimitAllowlist(List.of("unique_project_download_limit_allowlist"))
                .uniqueProjectDownloadLimitAlertlist(List.of(1))
                .autoBanUserOnExcessiveProjectsDownload(true)
                .build();
    }

    public static GitLabGroupDetailDefaultBranchProtectionDefaults groupDetailDefaultBranchProtectionDefaults() {
        return GitLabGroupDetailDefaultBranchProtectionDefaultsBuilder.builder()
                .allowedToPush(List.of(groupDetailDefaultBranchProtectionDefaultsAllowedToPush()))
                .allowForcePush(true)
                .allowedToMerge(List.of(groupDetailDefaultBranchProtectionDefaultsAllowedToMerge()))
                .codeOwnerApprovalRequired(true)
                .developerCanInitialPush(true)
                .build();
    }

    public static GitLabGroupDetailDefaultBranchProtectionDefaultsAllowedToMerge
            groupDetailDefaultBranchProtectionDefaultsAllowedToMerge() {
        return GitLabGroupDetailDefaultBranchProtectionDefaultsAllowedToMergeBuilder.builder()
                .accessLevel(GitLabGroupDetailBranchProtectionMergeAccessLevel.DEVELOPER)
                .build();
    }

    public static GitLabGroupDetailDefaultBranchProtectionDefaultsAllowedToPush
            groupDetailDefaultBranchProtectionDefaultsAllowedToPush() {
        return GitLabGroupDetailDefaultBranchProtectionDefaultsAllowedToPushBuilder.builder()
                .accessLevel(GitLabGroupDetailBranchProtectionPushAccessLevel.DEVELOPER)
                .build();
    }

    public static GitLabGroupDetailStatistics groupDetailStatistics() {
        return GitLabGroupDetailStatisticsBuilder.builder()
                .storageSize(3_000_000_000L)
                .repositorySize(3_000_000_000L)
                .wikiSize(3_000_000_000L)
                .lfsObjectsSize(3_000_000_000L)
                .jobArtifactsSize(3_000_000_000L)
                .pipelineArtifactsSize(3_000_000_000L)
                .packagesSize(3_000_000_000L)
                .snippetsSize(3_000_000_000L)
                .uploadsSize(3_000_000_000L)
                .build();
    }

    public static GitLabGroupGetFilter groupGetFilter() {
        return GitLabGroupGetFilterBuilder.builder()
                .withCustomAttributes(true)
                .customAttributes(Map.of("key", "value"))
                .withProjects(true)
                .build();
    }

    public static GitLabGroupGetPackagesNugetQueryFilter groupGetPackagesNugetQueryFilter() {
        return GitLabGroupGetPackagesNugetQueryFilterBuilder.builder()
                .q("q")
                .skip(1)
                .take(1)
                .prerelease(true)
                .build();
    }

    public static GitLabGroupListAuditEventsFilter groupListAuditEventsFilter() {
        return GitLabGroupListAuditEventsFilterBuilder.builder()
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabGroupListBillableMembersFilter groupListBillableMembersFilter() {
        return GitLabGroupListBillableMembersFilterBuilder.builder()
                .search("search")
                .sort(GitLabGroupListBillableMembersSort.ACCESS_LEVEL_ASC)
                .build();
    }

    public static GitLabGroupListDebianDistributionsFilter groupListDebianDistributionsFilter() {
        return GitLabGroupListDebianDistributionsFilterBuilder.builder()
                .codename("codename")
                .suite("suite")
                .origin("origin")
                .label("label")
                .version("1.0-1")
                .description("description")
                .validTimeDurationSeconds(1)
                .components(List.of("component"))
                .architectures(List.of("architecture"))
                .build();
    }

    public static GitLabGroupListDescendantGroupsFilter groupListDescendantGroupsFilter() {
        return GitLabGroupListDescendantGroupsFilterBuilder.builder()
                .statistics(true)
                .archived(true)
                .skipGroups(List.of(1))
                .allAvailable(true)
                .visibility(GitLabVisibility.PRIVATE)
                .search("search")
                .owned(true)
                .orderBy(GitLabGroupListDescendantGroupsOrderBy.NAME)
                .sort(GitLabGroupListDescendantGroupsSort.ASC)
                .minAccessLevel(GitLabGroupListDescendantGroupsMinAccessLevel.GUEST)
                .topLevelOnly(true)
                .markedForDeletionOn(LocalDate.parse("2026-01-01"))
                .active(true)
                .repositoryStorage("repository_storage")
                .withCustomAttributes(true)
                .customAttributes(Map.of("key", "value"))
                .build();
    }

    public static GitLabGroupListFilter groupListFilter() {
        return GitLabGroupListFilterBuilder.builder()
                .statistics(true)
                .archived(true)
                .skipGroups(List.of(1))
                .allAvailable(true)
                .visibility(GitLabVisibility.PRIVATE)
                .search("search")
                .owned(true)
                .minAccessLevel(GitLabGroupListMinAccessLevel.GUEST)
                .topLevelOnly(true)
                .markedForDeletionOn(LocalDate.parse("2026-01-01"))
                .active(true)
                .repositoryStorage("repository_storage")
                .withCustomAttributes(true)
                .customAttributes(Map.of("key", "value"))
                .build();
    }

    public static GitLabGroupListGroupFilter groupListGroupFilter() {
        return GitLabGroupListGroupFilterBuilder.builder()
                .statistics(true)
                .archived(true)
                .skipGroups(List.of(1))
                .allAvailable(true)
                .visibility(GitLabVisibility.PRIVATE)
                .search("search")
                .owned(true)
                .orderBy(GitLabGroupListGroupOrderBy.NAME)
                .sort(GitLabGroupListGroupSort.ASC)
                .minAccessLevel(GitLabGroupListGroupMinAccessLevel.GUEST)
                .topLevelOnly(true)
                .markedForDeletionOn(LocalDate.parse("2026-01-01"))
                .active(true)
                .repositoryStorage("repository_storage")
                .withCustomAttributes(true)
                .customAttributes(Map.of("key", "value"))
                .build();
    }

    public static GitLabGroupListInvitedGroupsFilter groupListInvitedGroupsFilter() {
        return GitLabGroupListInvitedGroupsFilterBuilder.builder()
                .relation(List.of(GitLabGroupListInvitedGroupsRelation.DIRECT))
                .search("search")
                .minAccessLevel(GitLabGroupListInvitedGroupsMinAccessLevel.GUEST)
                .withCustomAttributes(true)
                .customAttributes(Map.of("key", "value"))
                .build();
    }

    public static GitLabGroupListManagePersonalAccessTokensFilter groupListManagePersonalAccessTokensFilter() {
        return GitLabGroupListManagePersonalAccessTokensFilterBuilder.builder()
                .revoked(true)
                .state(GitLabGroupListManagePersonalAccessTokensState.ALL)
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .expiresBefore(LocalDate.parse("2026-01-01"))
                .expiresAfter(LocalDate.parse("2026-01-01"))
                .search("search")
                .sort("sort")
                .build();
    }

    public static GitLabGroupListManageResourceAccessTokensFilter groupListManageResourceAccessTokensFilter() {
        return GitLabGroupListManageResourceAccessTokensFilterBuilder.builder()
                .revoked(true)
                .state(GitLabGroupListManageResourceAccessTokensState.ALL)
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .expiresBefore(LocalDate.parse("2026-01-01"))
                .expiresAfter(LocalDate.parse("2026-01-01"))
                .search("search")
                .sort("sort")
                .build();
    }

    public static GitLabGroupListManageSshKeysFilter groupListManageSshKeysFilter() {
        return GitLabGroupListManageSshKeysFilterBuilder.builder()
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .expiresBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .expiresAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabGroupListPackagesFilter groupListPackagesFilter() {
        return GitLabGroupListPackagesFilterBuilder.builder()
                .excludeSubgroups(true)
                .orderBy(GitLabGroupListPackagesOrderBy.CREATED_AT)
                .sort(GitLabGroupListPackagesSort.ASC)
                .packageType(GitLabPackageType.MAVEN)
                .packageName("package_name")
                .packageVersion("package_version")
                .includeVersionless(true)
                .status(GitLabGroupListPackagesStatus.DEFAULT)
                .build();
    }

    public static GitLabGroupListProjectsFilter groupListProjectsFilter() {
        return GitLabGroupListProjectsFilterBuilder.builder()
                .active(true)
                .archived(true)
                .visibility(GitLabVisibility.PRIVATE)
                .search("search")
                .orderBy(GitLabGroupListProjectsOrderBy.ID)
                .sort(GitLabGroupListProjectsSort.ASC)
                .simple(true)
                .owned(true)
                .starred(true)
                .withIssuesEnabled(true)
                .withMergeRequestsEnabled(true)
                .withShared(true)
                .includeSubgroups(true)
                .includeAncestorGroups(true)
                .minAccessLevel(GitLabGroupListProjectsMinAccessLevel.GUEST)
                .idAfter(1)
                .idBefore(1)
                .withCustomAttributes(true)
                .customAttributes(Map.of("key", "value"))
                .withSecurityReports(true)
                .build();
    }

    public static GitLabGroupListProjectsSharedFilter groupListProjectsSharedFilter() {
        return GitLabGroupListProjectsSharedFilterBuilder.builder()
                .archived(true)
                .visibility(GitLabVisibility.PRIVATE)
                .search("search")
                .orderBy(GitLabGroupListProjectsSharedOrderBy.ID)
                .sort(GitLabGroupListProjectsSharedSort.ASC)
                .simple(true)
                .starred(true)
                .withIssuesEnabled(true)
                .withMergeRequestsEnabled(true)
                .minAccessLevel(GitLabGroupListProjectsSharedMinAccessLevel.GUEST)
                .withCustomAttributes(true)
                .customAttributes(Map.of("key", "value"))
                .build();
    }

    public static GitLabGroupListProvisionedUsersFilter groupListProvisionedUsersFilter() {
        return GitLabGroupListProvisionedUsersFilterBuilder.builder()
                .username("username")
                .search("search")
                .active(true)
                .blocked(true)
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabGroupListRunnersFilter groupListRunnersFilter() {
        return GitLabGroupListRunnersFilterBuilder.builder()
                .type(GitLabGroupListRunnersType.INSTANCE_TYPE)
                .paused(true)
                .status(GitLabGroupListRunnersStatus.ACTIVE)
                .tagList(List.of("tag_list"))
                .versionPrefix("1.2")
                .build();
    }

    public static GitLabGroupListSamlUsersFilter groupListSamlUsersFilter() {
        return GitLabGroupListSamlUsersFilterBuilder.builder()
                .username("username")
                .search("search")
                .active(true)
                .blocked(true)
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabGroupListSharedFilter groupListSharedFilter() {
        return GitLabGroupListSharedFilterBuilder.builder()
                .skipGroups(List.of(1))
                .visibility(GitLabVisibility.PRIVATE)
                .search("search")
                .minAccessLevel(GitLabGroupListSharedMinAccessLevel.GUEST)
                .orderBy(GitLabGroupListSharedOrderBy.NAME)
                .sort(GitLabGroupListSharedSort.ASC)
                .withCustomAttributes(true)
                .customAttributes(Map.of("key", "value"))
                .build();
    }

    public static GitLabGroupListTransferLocationsFilter groupListTransferLocationsFilter() {
        return GitLabGroupListTransferLocationsFilterBuilder.builder()
                .search("search")
                .build();
    }

    public static GitLabGroupRotateManagePersonalAccessTokenPayload groupRotateManagePersonalAccessTokenPayload() {
        return GitLabGroupRotateManagePersonalAccessTokenPayloadBuilder.builder()
                .expiresAt(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitLabGroupRotateManageResourceAccessTokenPayload groupRotateManageResourceAccessTokenPayload() {
        return GitLabGroupRotateManageResourceAccessTokenPayloadBuilder.builder()
                .expiresAt(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitLabGroupSharePayload groupSharePayload() {
        return GitLabGroupSharePayloadBuilder.builder()
                .groupId(3_000_000_000L)
                .groupAccess(GitLabAccessLevel.MINIMAL_ACCESS)
                .expiresAt(LocalDate.parse("2026-01-01"))
                .memberRoleId(3_000_000_000L)
                .build();
    }

    public static GitLabGroupTransferPayload groupTransferPayload() {
        return GitLabGroupTransferPayloadBuilder.builder()
                .groupId(3_000_000_000L)
                .build();
    }

    public static GitLabGroupTransferToOrganizationPayload groupTransferToOrganizationPayload() {
        return GitLabGroupTransferToOrganizationPayloadBuilder.builder()
                .organizationId(3_000_000_000L)
                .build();
    }

    public static GitLabGroupUpdateAiSettingsAttributes groupUpdateAiSettingsAttributes() {
        return GitLabGroupUpdateAiSettingsAttributesBuilder.builder()
                .duoAgentPlatformEnabled(true)
                .duoProjectMemoryEnabled(true)
                .duoWorkflowMcpEnabled(true)
                .aiUsageDataCollectionEnabled(true)
                .aiCatalogRestrictedToGroupHierarchy(true)
                .webSearchEnabled(true)
                .duoWorkflowFileAttachmentsEnabled(true)
                .externalAgentAuditEventContentEnabled(true)
                .foundationalAgentsDefaultEnabled(true)
                .promptInjectionProtectionLevel(
                        GitLabGroupUpdateAiSettingsAttributesPromptInjectionProtectionLevel.NO_CHECKS)
                .includeRecommendedAllowed(true)
                .allowAllUnixSockets(true)
                .allowProjectExtension(true)
                .requireSandbox(true)
                .autoModelRoutingEnabled(true)
                .autoModeClassifierEnabled(true)
                .minimumAccessLevelExecute(GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelExecute.N_10)
                .minimumAccessLevelExecuteAsync(
                        GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelExecuteAsync.N_30)
                .minimumAccessLevelManage(GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelManage.N_30)
                .minimumAccessLevelEnableOnProjects(
                        GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelEnableOnProjects.N_30)
                .build();
    }

    public static GitLabGroupUpdateApprovalRulePayload groupUpdateApprovalRulePayload() {
        return GitLabGroupUpdateApprovalRulePayloadBuilder.builder()
                .name("name")
                .approvalsRequired(1)
                .ruleType("regular")
                .userIds(List.of(3_000_000_000L))
                .groupIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitLabGroupUpdateClusterPayload groupUpdateClusterPayload() {
        return GitLabGroupUpdateClusterPayloadBuilder.builder()
                .name("name")
                .enabled(true)
                .domain("domain")
                .environmentScope("environment_scope")
                .namespacePerEnvironment(true)
                .managementProjectId(3_000_000_000L)
                .managed(true)
                .platformKubernetesAttributes(groupUpdateClusterPlatformKubernetesAttributes())
                .build();
    }

    public static GitLabGroupUpdateClusterPlatformKubernetesAttributes
            groupUpdateClusterPlatformKubernetesAttributes() {
        return GitLabGroupUpdateClusterPlatformKubernetesAttributesBuilder.builder()
                .apiUrl("api_url")
                .token("token")
                .caCert("ca_cert")
                .namespace("namespace")
                .build();
    }

    public static GitLabGroupUpdateDebianDistributionPayload groupUpdateDebianDistributionPayload() {
        return GitLabGroupUpdateDebianDistributionPayloadBuilder.builder()
                .suite("unstable")
                .origin("Grep")
                .label("grep.be")
                .version("12")
                .description("My description")
                .validTimeDurationSeconds(1)
                .components(List.of("component"))
                .architectures(List.of("architecture"))
                .build();
    }

    public static GitLabGroupUpdateDefaultBranchProtectionDefaults groupUpdateDefaultBranchProtectionDefaults() {
        return GitLabGroupUpdateDefaultBranchProtectionDefaultsBuilder.builder()
                .allowedToPush(List.of(groupUpdateDefaultBranchProtectionDefaultsAllowedToPush()))
                .allowForcePush(true)
                .allowedToMerge(List.of(groupUpdateDefaultBranchProtectionDefaultsAllowedToMerge()))
                .codeOwnerApprovalRequired(true)
                .developerCanInitialPush(true)
                .build();
    }

    public static GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToMerge
            groupUpdateDefaultBranchProtectionDefaultsAllowedToMerge() {
        return GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToMergeBuilder.builder()
                .accessLevel(GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToMergeAccessLevel.DEVELOPER)
                .build();
    }

    public static GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToPush
            groupUpdateDefaultBranchProtectionDefaultsAllowedToPush() {
        return GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToPushBuilder.builder()
                .accessLevel(GitLabGroupUpdateDefaultBranchProtectionDefaultsAllowedToPushAccessLevel.DEVELOPER)
                .build();
    }

    public static GitLabGroupUpdateDuoNamespaceAccessRule groupUpdateDuoNamespaceAccessRule() {
        return GitLabGroupUpdateDuoNamespaceAccessRuleBuilder.builder()
                .throughNamespace(groupUpdateDuoNamespaceAccessRuleThroughNamespace())
                .features(List.of("feature"))
                .build();
    }

    public static GitLabGroupUpdateDuoNamespaceAccessRuleThroughNamespace
            groupUpdateDuoNamespaceAccessRuleThroughNamespace() {
        return GitLabGroupUpdateDuoNamespaceAccessRuleThroughNamespaceBuilder.builder()
                .id(3_000_000_000L)
                .name("name")
                .fullPath("full_path")
                .build();
    }

    public static GitLabGroupUpdateFoundationalAgentsStatuse groupUpdateFoundationalAgentsStatuse() {
        return GitLabGroupUpdateFoundationalAgentsStatuseBuilder.builder()
                .reference("reference")
                .enabled(true)
                .build();
    }

    public static GitLabGroupUpdatePayload groupUpdatePayload() {
        return GitLabGroupUpdatePayloadBuilder.builder()
                .name("name")
                .path("path")
                .sharedRunnersSetting(GitLabGroupUpdateSharedRunnersSetting.DISABLED_AND_UNOVERRIDABLE)
                .description("description")
                .visibility(GitLabGroupUpdateVisibility.PRIVATE)
                .shareWithGroupLock(true)
                .requireTwoFactorAuthentication(true)
                .twoFactorGracePeriod(1)
                .projectCreationLevel(GitLabGroupUpdateProjectCreationLevel.NOONE)
                .autoDevopsEnabled(true)
                .subgroupCreationLevel(GitLabGroupUpdateSubgroupCreationLevel.OWNER)
                .emailsDisabled(true)
                .emailsEnabled(true)
                .showDiffPreviewInEmail(true)
                .mentionsDisabled(true)
                .lfsEnabled(true)
                .requestAccessEnabled(true)
                .defaultBranch("main")
                .defaultBranchProtection(GitLabGroupUpdateDefaultBranchProtection.N_0)
                .defaultBranchProtectionDefaults(groupUpdateDefaultBranchProtectionDefaults())
                .enabledGitAccessProtocol(GitLabGroupUpdateEnabledGitAccessProtocol.SSH)
                .crmEnabled(true)
                .resourceAccessTokenNotifyInherited(true)
                .lockResourceAccessTokenNotifyInherited(true)
                .membershipLock(true)
                .ldapCn("ldap_cn")
                .ldapAccess(1)
                .sharedRunnersMinutesLimit(1)
                .extraSharedRunnersMinutesLimit(1)
                .wikiAccessLevel(GitLabGroupUpdateWikiAccessLevel.DISABLED)
                .duoAvailability(GitLabGroupUpdateDuoAvailability.ALWAYS_ON)
                .duoRemoteFlowsAvailability(true)
                .duoFoundationalFlowsAvailability(true)
                .duoScheduledAutomationsAvailability(true)
                .duoCodeSuggestionsAvailability(true)
                .duoCustomAgentsAvailability(true)
                .duoCustomFlowsAvailability(true)
                .duoExternalAgentsAvailability(true)
                .toolApprovalForSessionAvailability(GitLabGroupUpdateToolApprovalForSessionAvailability.DEFAULT_ON)
                .duoAutoModeAvailability(GitLabGroupUpdateDuoAutoModeAvailability.DEFAULT_ON)
                .amazonQAutoReviewEnabled(true)
                .experimentFeaturesEnabled(true)
                .modelPromptCacheEnabled(true)
                .foundationalAgentsStatuses(List.of(groupUpdateFoundationalAgentsStatuse()))
                .aiSettingsAttributes(groupUpdateAiSettingsAttributes())
                .preventSharingGroupsOutsideHierarchy(true)
                .stepUpAuthRequiredOauthProvider("step_up_auth_required_oauth_provider")
                .lockMathRenderingLimitsEnabled(true)
                .mathRenderingLimitsEnabled(true)
                .requireShaForMerge(true)
                .lockRequireShaForMerge(true)
                .maxArtifactsSize(3_000_000_000L)
                .fileTemplateProjectId(3_000_000_000L)
                .preventForkingOutsideGroup(true)
                .uniqueProjectDownloadLimit(1)
                .uniqueProjectDownloadLimitIntervalInSeconds(1)
                .uniqueProjectDownloadLimitAllowlist(List.of("unique_project_download_limit_allowlist"))
                .uniqueProjectDownloadLimitAlertlist(List.of(3_000_000_000L))
                .autoBanUserOnExcessiveProjectsDownload(true)
                .ipRestrictionRanges("ip_restriction_ranges")
                .allowedEmailDomainsList("allowed_email_domains_list")
                .serviceAccessTokensExpirationEnforced(true)
                .duoCoreFeaturesEnabled(true)
                .duoFeaturesEnabled(true)
                .lockDuoFeaturesEnabled(true)
                .autoDuoCodeReviewEnabled(true)
                .duoCodeReviewDecisionsEnabled(true)
                .duoCodeReviewLevelAllowed(true)
                .duoCodeReviewDefaultLevel(GitLabGroupUpdateDuoCodeReviewDefaultLevel.LITE)
                .aiAuditEventsStorageEnabled(true)
                .lockAiAuditEventsStorageEnabled(true)
                .aiGovernanceEnabled(true)
                .lockAiGovernanceEnabled(true)
                .aiGovernanceDapDashboardEnabled(true)
                .lockAiGovernanceDapDashboardEnabled(true)
                .aiGovernanceExternalAgentsDashboardEnabled(true)
                .lockAiGovernanceExternalAgentsDashboardEnabled(true)
                .aiGovernanceMcpAuditingEnabled(true)
                .lockAiGovernanceMcpAuditingEnabled(true)
                .webBasedCommitSigningEnabled(true)
                .onlyAllowMergeIfPipelineSucceeds(true)
                .allowMergeOnSkippedPipeline(true)
                .onlyAllowMergeIfAllDiscussionsAreResolved(true)
                .enabledFoundationalFlows(List.of("enabled_foundational_flow"))
                .duoTemplateProjectId(3_000_000_000L)
                .allowPersonalSnippets(true)
                .duoNamespaceAccessRules(List.of(groupUpdateDuoNamespaceAccessRule()))
                .builtInProjectTemplatesEnabled(true)
                .lockBuiltInProjectTemplatesEnabled(true)
                .createCodeReviewFlowConsent(true)
                .build();
    }

    public static GitLabGroupUpdateSamlPayload groupUpdateSamlPayload() {
        return GitLabGroupUpdateSamlPayloadBuilder.builder()
                .externUid("extern_uid")
                .build();
    }

    public static GitLabGroupUpdateScimPayload groupUpdateScimPayload() {
        return GitLabGroupUpdateScimPayloadBuilder.builder()
                .externUid("extern_uid")
                .build();
    }

    public static GitLabSshKeyWithUserId sshKeyWithUserId() {
        return GitLabSshKeyWithUserIdBuilder.builder()
                .id(3_000_000_000L)
                .title("Sample key 25")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .expiresAt(Instant.parse("2026-01-01T00:00:00Z"))
                .lastUsedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .usageType("auth")
                .userId(3_000_000_000L)
                .build();
    }
}
