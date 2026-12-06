package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabApplicationSettingOtherFurtherBuilder {

    private String offlineTransferExportsEnabled;
    private String offlineTransferImportsEnabled;
    private List<String> validRunnerRegistrars;
    private String deactivationEmailAdditionalText;
    private String projectsApiRateLimitUnauthenticated;
    private String projectsApiLimit;
    private String glqlDbSecondsPerIpLimit;
    private String glqlDbSecondsPerQueryLimit;
    private String glqlDbSecondsPerUserLimit;
    private String glqlDuoDbSecondsPerUserLimit;
    private String groupsApiLimit;
    private String issuableCsvImportLimit;
    private String labelDeleteLimit;
    private String createOrganizationApiLimit;
    private String crossReferenceChecksLimit;
    private String tagsCreateLimit;
    private String todosListApiLimit;
    private String systemHooksCreateLimit;
    private String webHookEventResendLimit;
    private String webHookTestLimit;
    private String graphqlParticipantFieldsRequestLimit;
    private String workItemHierarchyAddChildrenLimit;
    private String workItemMoveLimit;
    private String workItemUpdateLimit;
    private String trackNamespaceVisitsLimit;
    private String githubGistsImportLimit;
    private String ipv6RateLimitPrefixLength;
    private String gitPushPerProjectLimit;
    private String gitPushPipelineLimit;
    private String gitTwoFactorSessionExpiry;
    private List<String> gitRateLimitUsersAllowlist;
    private List<Integer> gitRateLimitUsersAlertlist;
    private String namespaceAggregationScheduleLeaseDurationInSeconds;
    private String securityTxtContent;
    private String securityPolicyGlobalGroupApproversEnabled;
    private String securityApprovalPoliciesLimit;
    private String securityMrReportCacheLifetimeMinutes;
    private String securityScanStaleAfterDays;
    private String downstreamPipelineTriggerLimitPerProjectUserSha;
    private String jobRetryLimitPerUserProject;
    private String jobPlayLimitPerUserProject;
    private String jobEraseLimitPerUserProject;
    private String jobCancelLimitPerUserProject;
    private String asciidocMaxIncludes;
    private String aiActionApiRateLimit;
    private Boolean aiAuditEventsStreamingEnabled;
    private String observabilityBackendSslVerificationEnabled;
    private String showMigrateFromJenkinsBanner;
    private Map<String, Object> vscodeExtensionMarketplace;
    private String vscodeExtensionMarketplaceEnabled;
    private String vscodeExtensionMarketplaceExtensionHostDomain;
    private String vscodeExtensionMarketplaceSingleOriginFallbackEnabled;
    private String reindexingMinimumIndexSize;
    private String reindexingMinimumRelativeBloatSize;
    private String anonymousSearchesAllowed;
    private String delayUserAccountSelfDeletion;
    private String backgroundOperationsMaxJobs;
    private String pgAshSamplingEnabled;
    private String pgAshSampleIntervalSeconds;
    private String granularTokensEnforcedAfter;
    private Integer loggingFieldSchemaVersion;
    private Integer loggingFieldDualEmitTarget;
    private String deactivateDormantUsers;
    private String deactivateDormantUsersPeriod;
    private String nugetSkipMetadataUrlValidation;
    private String helmMaxPackagesCount;
    private String mcpServerEnabled;
    private String dynamicClientRegistrationEnabled;
    private String activeContextPauseIndexing;
    private List<String> allowedIntegrations;
    private String automaticPurchasedStorageAllocation;
    private String checkNamespacePlan;
    private String geoNodeAllowedIps;
    private String geoStatusTimeout;
    private String modelPromptCacheEnabled;
    private String receptiveClusterAgentsEnabled;
    private String secretDetectionTokenRevocationEnabled;
    private String secretDetectionTokenRevocationUrl;
    private String secretDetectionTokenRevocationToken;
    private String secretDetectionRevocationTokenTypesUrl;
    private String secretDetectionServiceAuthToken;
    private String secretDetectionServiceUrl;
    private String secretPushProtectionAvailable;
    private String productAnalyticsEnabled;
    private String productAnalyticsDataCollectorHost;
    private String productAnalyticsConfiguratorConnectionString;
    private String cubeApiBaseUrl;
    private String cubeApiKey;
    private String toolApprovalForSessionEnabled;
    private String toolApprovalForSessionAvailability;
    private String foundationalAgentsDefaultEnabled;
    private List<Map<String, Object>> foundationalAgentsStatuses;
    private String orbitAutoIndexRootNamespace;
    private String orbitDapEnabledByDefault;
    private String orbitQueryLimit;
    private String orbitIndexingStatusLimit;
    private String orbitItemCountsLimit;
    private String orbitRateLimitAllowlistRaw;
    private String epicMoveListLimit;
    private String previewBillableUserChangeLimit;
    private String insightsQueryLimit;
    private String dastConfigurationShowLimit;
    private String scannedResourcesArtifactsCountLimit;
    private String scannedResourcesArtifactsSizeLimitMegabytes;
    private String scannedResourcesCsvDownloadLimit;
    private String scannedResourcesPipelinesQueryLimit;
    private String subscriptionUsagePerMinuteLimit;
    private String subscriptionUsagePerHourLimit;
    private String subscriptionUsagePerDayLimit;
    private String budgetCapUpdatePerMinuteLimit;
    private String budgetCapUpdatePerHourLimit;
    private String budgetCapUpdatePerDayLimit;
    private String subscriptionsPaymentFormPerHourLimit;
    private String subscriptionsValidatePaymentMethodPerHourLimit;
    private String creditsUsagePerMinuteLimit;
    private String creditsUsagePerHourLimit;
    private String creditsUsagePerDayLimit;
    private String trialCreateLimit;
    private String handRaiseLeadCreateLimit;
    private String billedUsersScanPerMinuteLimit;
    private String billedUsersScanPerHourLimit;
    private String billedUsersScanPerDayLimit;
    private String seatUsageExportLimit;
    private String scanExecutionPoliciesActionLimit;
    private String scanExecutionPoliciesScheduleLimit;
    private String scanExecutionPoliciesPerConfigurationLimit;
    private String vulnerabilityManagementPoliciesPerConfigurationLimit;
    private String policyStoreExperimentEnabled;
    private String fetchObservabilityAlertsFromCloud;
    private String elasticMigrationWorkerEnabled;
    private String displayGitlabCreditsUserData;
    private String vacProjectIdsRaw;
    private String signinEnabled;
    private String preventMergeRequestsAuthorApproval;
    private String preventMergeRequestsCommittersApproval;
    private String fileTemplateProjectId;
    private String updatingNameDisabledForUsers;
    private String mavenPackageRequestsForwarding;
    private String npmPackageRequestsForwarding;
    private String virtualRegistriesEndpointsApiLimit;
    private String auditEventsApiLimit;
    private String preReceiveSecretDetectionEnabled;
    private String pypiPackageRequestsForwarding;
    private String rubygemsPackageRequestsForwarding;
    private String maintenanceMode;
    private String maintenanceModeMessage;
    private String serviceAccessTokensExpirationEnforced;
    private String unconfirmedUsersDeleteAfterDays;
    private String makeProfilePrivate;
    private Boolean builtInProjectTemplatesEnabled;

    private GitLabApplicationSettingOtherFurtherBuilder() {}

    public static GitLabApplicationSettingOtherFurtherBuilder builder() {
        return new GitLabApplicationSettingOtherFurtherBuilder();
    }

    public static GitLabApplicationSettingOtherFurtherBuilder builder(final GitLabApplicationSettingOtherFurther from) {
        return new GitLabApplicationSettingOtherFurtherBuilder()
                .offlineTransferExportsEnabled(from.offlineTransferExportsEnabled())
                .offlineTransferImportsEnabled(from.offlineTransferImportsEnabled())
                .validRunnerRegistrars(from.validRunnerRegistrars())
                .deactivationEmailAdditionalText(from.deactivationEmailAdditionalText())
                .projectsApiRateLimitUnauthenticated(from.projectsApiRateLimitUnauthenticated())
                .projectsApiLimit(from.projectsApiLimit())
                .glqlDbSecondsPerIpLimit(from.glqlDbSecondsPerIpLimit())
                .glqlDbSecondsPerQueryLimit(from.glqlDbSecondsPerQueryLimit())
                .glqlDbSecondsPerUserLimit(from.glqlDbSecondsPerUserLimit())
                .glqlDuoDbSecondsPerUserLimit(from.glqlDuoDbSecondsPerUserLimit())
                .groupsApiLimit(from.groupsApiLimit())
                .issuableCsvImportLimit(from.issuableCsvImportLimit())
                .labelDeleteLimit(from.labelDeleteLimit())
                .createOrganizationApiLimit(from.createOrganizationApiLimit())
                .crossReferenceChecksLimit(from.crossReferenceChecksLimit())
                .tagsCreateLimit(from.tagsCreateLimit())
                .todosListApiLimit(from.todosListApiLimit())
                .systemHooksCreateLimit(from.systemHooksCreateLimit())
                .webHookEventResendLimit(from.webHookEventResendLimit())
                .webHookTestLimit(from.webHookTestLimit())
                .graphqlParticipantFieldsRequestLimit(from.graphqlParticipantFieldsRequestLimit())
                .workItemHierarchyAddChildrenLimit(from.workItemHierarchyAddChildrenLimit())
                .workItemMoveLimit(from.workItemMoveLimit())
                .workItemUpdateLimit(from.workItemUpdateLimit())
                .trackNamespaceVisitsLimit(from.trackNamespaceVisitsLimit())
                .githubGistsImportLimit(from.githubGistsImportLimit())
                .ipv6RateLimitPrefixLength(from.ipv6RateLimitPrefixLength())
                .gitPushPerProjectLimit(from.gitPushPerProjectLimit())
                .gitPushPipelineLimit(from.gitPushPipelineLimit())
                .gitTwoFactorSessionExpiry(from.gitTwoFactorSessionExpiry())
                .gitRateLimitUsersAllowlist(from.gitRateLimitUsersAllowlist())
                .gitRateLimitUsersAlertlist(from.gitRateLimitUsersAlertlist())
                .namespaceAggregationScheduleLeaseDurationInSeconds(from.namespaceAggregationScheduleLeaseDurationInSeconds())
                .securityTxtContent(from.securityTxtContent())
                .securityPolicyGlobalGroupApproversEnabled(from.securityPolicyGlobalGroupApproversEnabled())
                .securityApprovalPoliciesLimit(from.securityApprovalPoliciesLimit())
                .securityMrReportCacheLifetimeMinutes(from.securityMrReportCacheLifetimeMinutes())
                .securityScanStaleAfterDays(from.securityScanStaleAfterDays())
                .downstreamPipelineTriggerLimitPerProjectUserSha(from.downstreamPipelineTriggerLimitPerProjectUserSha())
                .jobRetryLimitPerUserProject(from.jobRetryLimitPerUserProject())
                .jobPlayLimitPerUserProject(from.jobPlayLimitPerUserProject())
                .jobEraseLimitPerUserProject(from.jobEraseLimitPerUserProject())
                .jobCancelLimitPerUserProject(from.jobCancelLimitPerUserProject())
                .asciidocMaxIncludes(from.asciidocMaxIncludes())
                .aiActionApiRateLimit(from.aiActionApiRateLimit())
                .aiAuditEventsStreamingEnabled(from.aiAuditEventsStreamingEnabled())
                .observabilityBackendSslVerificationEnabled(from.observabilityBackendSslVerificationEnabled())
                .showMigrateFromJenkinsBanner(from.showMigrateFromJenkinsBanner())
                .vscodeExtensionMarketplace(from.vscodeExtensionMarketplace())
                .vscodeExtensionMarketplaceEnabled(from.vscodeExtensionMarketplaceEnabled())
                .vscodeExtensionMarketplaceExtensionHostDomain(from.vscodeExtensionMarketplaceExtensionHostDomain())
                .vscodeExtensionMarketplaceSingleOriginFallbackEnabled(from.vscodeExtensionMarketplaceSingleOriginFallbackEnabled())
                .reindexingMinimumIndexSize(from.reindexingMinimumIndexSize())
                .reindexingMinimumRelativeBloatSize(from.reindexingMinimumRelativeBloatSize())
                .anonymousSearchesAllowed(from.anonymousSearchesAllowed())
                .delayUserAccountSelfDeletion(from.delayUserAccountSelfDeletion())
                .backgroundOperationsMaxJobs(from.backgroundOperationsMaxJobs())
                .pgAshSamplingEnabled(from.pgAshSamplingEnabled())
                .pgAshSampleIntervalSeconds(from.pgAshSampleIntervalSeconds())
                .granularTokensEnforcedAfter(from.granularTokensEnforcedAfter())
                .loggingFieldSchemaVersion(from.loggingFieldSchemaVersion())
                .loggingFieldDualEmitTarget(from.loggingFieldDualEmitTarget())
                .deactivateDormantUsers(from.deactivateDormantUsers())
                .deactivateDormantUsersPeriod(from.deactivateDormantUsersPeriod())
                .nugetSkipMetadataUrlValidation(from.nugetSkipMetadataUrlValidation())
                .helmMaxPackagesCount(from.helmMaxPackagesCount())
                .mcpServerEnabled(from.mcpServerEnabled())
                .dynamicClientRegistrationEnabled(from.dynamicClientRegistrationEnabled())
                .activeContextPauseIndexing(from.activeContextPauseIndexing())
                .allowedIntegrations(from.allowedIntegrations())
                .automaticPurchasedStorageAllocation(from.automaticPurchasedStorageAllocation())
                .checkNamespacePlan(from.checkNamespacePlan())
                .geoNodeAllowedIps(from.geoNodeAllowedIps())
                .geoStatusTimeout(from.geoStatusTimeout())
                .modelPromptCacheEnabled(from.modelPromptCacheEnabled())
                .receptiveClusterAgentsEnabled(from.receptiveClusterAgentsEnabled())
                .secretDetectionTokenRevocationEnabled(from.secretDetectionTokenRevocationEnabled())
                .secretDetectionTokenRevocationUrl(from.secretDetectionTokenRevocationUrl())
                .secretDetectionTokenRevocationToken(from.secretDetectionTokenRevocationToken())
                .secretDetectionRevocationTokenTypesUrl(from.secretDetectionRevocationTokenTypesUrl())
                .secretDetectionServiceAuthToken(from.secretDetectionServiceAuthToken())
                .secretDetectionServiceUrl(from.secretDetectionServiceUrl())
                .secretPushProtectionAvailable(from.secretPushProtectionAvailable())
                .productAnalyticsEnabled(from.productAnalyticsEnabled())
                .productAnalyticsDataCollectorHost(from.productAnalyticsDataCollectorHost())
                .productAnalyticsConfiguratorConnectionString(from.productAnalyticsConfiguratorConnectionString())
                .cubeApiBaseUrl(from.cubeApiBaseUrl())
                .cubeApiKey(from.cubeApiKey())
                .toolApprovalForSessionEnabled(from.toolApprovalForSessionEnabled())
                .toolApprovalForSessionAvailability(from.toolApprovalForSessionAvailability())
                .foundationalAgentsDefaultEnabled(from.foundationalAgentsDefaultEnabled())
                .foundationalAgentsStatuses(from.foundationalAgentsStatuses())
                .orbitAutoIndexRootNamespace(from.orbitAutoIndexRootNamespace())
                .orbitDapEnabledByDefault(from.orbitDapEnabledByDefault())
                .orbitQueryLimit(from.orbitQueryLimit())
                .orbitIndexingStatusLimit(from.orbitIndexingStatusLimit())
                .orbitItemCountsLimit(from.orbitItemCountsLimit())
                .orbitRateLimitAllowlistRaw(from.orbitRateLimitAllowlistRaw())
                .epicMoveListLimit(from.epicMoveListLimit())
                .previewBillableUserChangeLimit(from.previewBillableUserChangeLimit())
                .insightsQueryLimit(from.insightsQueryLimit())
                .dastConfigurationShowLimit(from.dastConfigurationShowLimit())
                .scannedResourcesArtifactsCountLimit(from.scannedResourcesArtifactsCountLimit())
                .scannedResourcesArtifactsSizeLimitMegabytes(from.scannedResourcesArtifactsSizeLimitMegabytes())
                .scannedResourcesCsvDownloadLimit(from.scannedResourcesCsvDownloadLimit())
                .scannedResourcesPipelinesQueryLimit(from.scannedResourcesPipelinesQueryLimit())
                .subscriptionUsagePerMinuteLimit(from.subscriptionUsagePerMinuteLimit())
                .subscriptionUsagePerHourLimit(from.subscriptionUsagePerHourLimit())
                .subscriptionUsagePerDayLimit(from.subscriptionUsagePerDayLimit())
                .budgetCapUpdatePerMinuteLimit(from.budgetCapUpdatePerMinuteLimit())
                .budgetCapUpdatePerHourLimit(from.budgetCapUpdatePerHourLimit())
                .budgetCapUpdatePerDayLimit(from.budgetCapUpdatePerDayLimit())
                .subscriptionsPaymentFormPerHourLimit(from.subscriptionsPaymentFormPerHourLimit())
                .subscriptionsValidatePaymentMethodPerHourLimit(from.subscriptionsValidatePaymentMethodPerHourLimit())
                .creditsUsagePerMinuteLimit(from.creditsUsagePerMinuteLimit())
                .creditsUsagePerHourLimit(from.creditsUsagePerHourLimit())
                .creditsUsagePerDayLimit(from.creditsUsagePerDayLimit())
                .trialCreateLimit(from.trialCreateLimit())
                .handRaiseLeadCreateLimit(from.handRaiseLeadCreateLimit())
                .billedUsersScanPerMinuteLimit(from.billedUsersScanPerMinuteLimit())
                .billedUsersScanPerHourLimit(from.billedUsersScanPerHourLimit())
                .billedUsersScanPerDayLimit(from.billedUsersScanPerDayLimit())
                .seatUsageExportLimit(from.seatUsageExportLimit())
                .scanExecutionPoliciesActionLimit(from.scanExecutionPoliciesActionLimit())
                .scanExecutionPoliciesScheduleLimit(from.scanExecutionPoliciesScheduleLimit())
                .scanExecutionPoliciesPerConfigurationLimit(from.scanExecutionPoliciesPerConfigurationLimit())
                .vulnerabilityManagementPoliciesPerConfigurationLimit(from.vulnerabilityManagementPoliciesPerConfigurationLimit())
                .policyStoreExperimentEnabled(from.policyStoreExperimentEnabled())
                .fetchObservabilityAlertsFromCloud(from.fetchObservabilityAlertsFromCloud())
                .elasticMigrationWorkerEnabled(from.elasticMigrationWorkerEnabled())
                .displayGitlabCreditsUserData(from.displayGitlabCreditsUserData())
                .vacProjectIdsRaw(from.vacProjectIdsRaw())
                .signinEnabled(from.signinEnabled())
                .preventMergeRequestsAuthorApproval(from.preventMergeRequestsAuthorApproval())
                .preventMergeRequestsCommittersApproval(from.preventMergeRequestsCommittersApproval())
                .fileTemplateProjectId(from.fileTemplateProjectId())
                .updatingNameDisabledForUsers(from.updatingNameDisabledForUsers())
                .mavenPackageRequestsForwarding(from.mavenPackageRequestsForwarding())
                .npmPackageRequestsForwarding(from.npmPackageRequestsForwarding())
                .virtualRegistriesEndpointsApiLimit(from.virtualRegistriesEndpointsApiLimit())
                .auditEventsApiLimit(from.auditEventsApiLimit())
                .preReceiveSecretDetectionEnabled(from.preReceiveSecretDetectionEnabled())
                .pypiPackageRequestsForwarding(from.pypiPackageRequestsForwarding())
                .rubygemsPackageRequestsForwarding(from.rubygemsPackageRequestsForwarding())
                .maintenanceMode(from.maintenanceMode())
                .maintenanceModeMessage(from.maintenanceModeMessage())
                .serviceAccessTokensExpirationEnforced(from.serviceAccessTokensExpirationEnforced())
                .unconfirmedUsersDeleteAfterDays(from.unconfirmedUsersDeleteAfterDays())
                .makeProfilePrivate(from.makeProfilePrivate())
                .builtInProjectTemplatesEnabled(from.builtInProjectTemplatesEnabled());
    }

    public GitLabApplicationSettingOtherFurtherBuilder offlineTransferExportsEnabled(final String offlineTransferExportsEnabled) {
        this.offlineTransferExportsEnabled = offlineTransferExportsEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder offlineTransferImportsEnabled(final String offlineTransferImportsEnabled) {
        this.offlineTransferImportsEnabled = offlineTransferImportsEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder validRunnerRegistrars(final List<String> validRunnerRegistrars) {
        this.validRunnerRegistrars = validRunnerRegistrars;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder deactivationEmailAdditionalText(final String deactivationEmailAdditionalText) {
        this.deactivationEmailAdditionalText = deactivationEmailAdditionalText;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder projectsApiRateLimitUnauthenticated(final String projectsApiRateLimitUnauthenticated) {
        this.projectsApiRateLimitUnauthenticated = projectsApiRateLimitUnauthenticated;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder projectsApiLimit(final String projectsApiLimit) {
        this.projectsApiLimit = projectsApiLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder glqlDbSecondsPerIpLimit(final String glqlDbSecondsPerIpLimit) {
        this.glqlDbSecondsPerIpLimit = glqlDbSecondsPerIpLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder glqlDbSecondsPerQueryLimit(final String glqlDbSecondsPerQueryLimit) {
        this.glqlDbSecondsPerQueryLimit = glqlDbSecondsPerQueryLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder glqlDbSecondsPerUserLimit(final String glqlDbSecondsPerUserLimit) {
        this.glqlDbSecondsPerUserLimit = glqlDbSecondsPerUserLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder glqlDuoDbSecondsPerUserLimit(final String glqlDuoDbSecondsPerUserLimit) {
        this.glqlDuoDbSecondsPerUserLimit = glqlDuoDbSecondsPerUserLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder groupsApiLimit(final String groupsApiLimit) {
        this.groupsApiLimit = groupsApiLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder issuableCsvImportLimit(final String issuableCsvImportLimit) {
        this.issuableCsvImportLimit = issuableCsvImportLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder labelDeleteLimit(final String labelDeleteLimit) {
        this.labelDeleteLimit = labelDeleteLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder createOrganizationApiLimit(final String createOrganizationApiLimit) {
        this.createOrganizationApiLimit = createOrganizationApiLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder crossReferenceChecksLimit(final String crossReferenceChecksLimit) {
        this.crossReferenceChecksLimit = crossReferenceChecksLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder tagsCreateLimit(final String tagsCreateLimit) {
        this.tagsCreateLimit = tagsCreateLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder todosListApiLimit(final String todosListApiLimit) {
        this.todosListApiLimit = todosListApiLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder systemHooksCreateLimit(final String systemHooksCreateLimit) {
        this.systemHooksCreateLimit = systemHooksCreateLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder webHookEventResendLimit(final String webHookEventResendLimit) {
        this.webHookEventResendLimit = webHookEventResendLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder webHookTestLimit(final String webHookTestLimit) {
        this.webHookTestLimit = webHookTestLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder graphqlParticipantFieldsRequestLimit(final String graphqlParticipantFieldsRequestLimit) {
        this.graphqlParticipantFieldsRequestLimit = graphqlParticipantFieldsRequestLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder workItemHierarchyAddChildrenLimit(final String workItemHierarchyAddChildrenLimit) {
        this.workItemHierarchyAddChildrenLimit = workItemHierarchyAddChildrenLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder workItemMoveLimit(final String workItemMoveLimit) {
        this.workItemMoveLimit = workItemMoveLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder workItemUpdateLimit(final String workItemUpdateLimit) {
        this.workItemUpdateLimit = workItemUpdateLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder trackNamespaceVisitsLimit(final String trackNamespaceVisitsLimit) {
        this.trackNamespaceVisitsLimit = trackNamespaceVisitsLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder githubGistsImportLimit(final String githubGistsImportLimit) {
        this.githubGistsImportLimit = githubGistsImportLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder ipv6RateLimitPrefixLength(final String ipv6RateLimitPrefixLength) {
        this.ipv6RateLimitPrefixLength = ipv6RateLimitPrefixLength;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder gitPushPerProjectLimit(final String gitPushPerProjectLimit) {
        this.gitPushPerProjectLimit = gitPushPerProjectLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder gitPushPipelineLimit(final String gitPushPipelineLimit) {
        this.gitPushPipelineLimit = gitPushPipelineLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder gitTwoFactorSessionExpiry(final String gitTwoFactorSessionExpiry) {
        this.gitTwoFactorSessionExpiry = gitTwoFactorSessionExpiry;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder gitRateLimitUsersAllowlist(final List<String> gitRateLimitUsersAllowlist) {
        this.gitRateLimitUsersAllowlist = gitRateLimitUsersAllowlist;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder gitRateLimitUsersAlertlist(final List<Integer> gitRateLimitUsersAlertlist) {
        this.gitRateLimitUsersAlertlist = gitRateLimitUsersAlertlist;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder namespaceAggregationScheduleLeaseDurationInSeconds(final String namespaceAggregationScheduleLeaseDurationInSeconds) {
        this.namespaceAggregationScheduleLeaseDurationInSeconds = namespaceAggregationScheduleLeaseDurationInSeconds;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder securityTxtContent(final String securityTxtContent) {
        this.securityTxtContent = securityTxtContent;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder securityPolicyGlobalGroupApproversEnabled(final String securityPolicyGlobalGroupApproversEnabled) {
        this.securityPolicyGlobalGroupApproversEnabled = securityPolicyGlobalGroupApproversEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder securityApprovalPoliciesLimit(final String securityApprovalPoliciesLimit) {
        this.securityApprovalPoliciesLimit = securityApprovalPoliciesLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder securityMrReportCacheLifetimeMinutes(final String securityMrReportCacheLifetimeMinutes) {
        this.securityMrReportCacheLifetimeMinutes = securityMrReportCacheLifetimeMinutes;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder securityScanStaleAfterDays(final String securityScanStaleAfterDays) {
        this.securityScanStaleAfterDays = securityScanStaleAfterDays;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder downstreamPipelineTriggerLimitPerProjectUserSha(final String downstreamPipelineTriggerLimitPerProjectUserSha) {
        this.downstreamPipelineTriggerLimitPerProjectUserSha = downstreamPipelineTriggerLimitPerProjectUserSha;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder jobRetryLimitPerUserProject(final String jobRetryLimitPerUserProject) {
        this.jobRetryLimitPerUserProject = jobRetryLimitPerUserProject;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder jobPlayLimitPerUserProject(final String jobPlayLimitPerUserProject) {
        this.jobPlayLimitPerUserProject = jobPlayLimitPerUserProject;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder jobEraseLimitPerUserProject(final String jobEraseLimitPerUserProject) {
        this.jobEraseLimitPerUserProject = jobEraseLimitPerUserProject;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder jobCancelLimitPerUserProject(final String jobCancelLimitPerUserProject) {
        this.jobCancelLimitPerUserProject = jobCancelLimitPerUserProject;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder asciidocMaxIncludes(final String asciidocMaxIncludes) {
        this.asciidocMaxIncludes = asciidocMaxIncludes;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder aiActionApiRateLimit(final String aiActionApiRateLimit) {
        this.aiActionApiRateLimit = aiActionApiRateLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder aiAuditEventsStreamingEnabled(final Boolean aiAuditEventsStreamingEnabled) {
        this.aiAuditEventsStreamingEnabled = aiAuditEventsStreamingEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder observabilityBackendSslVerificationEnabled(final String observabilityBackendSslVerificationEnabled) {
        this.observabilityBackendSslVerificationEnabled = observabilityBackendSslVerificationEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder showMigrateFromJenkinsBanner(final String showMigrateFromJenkinsBanner) {
        this.showMigrateFromJenkinsBanner = showMigrateFromJenkinsBanner;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder vscodeExtensionMarketplace(final Map<String, Object> vscodeExtensionMarketplace) {
        this.vscodeExtensionMarketplace = vscodeExtensionMarketplace;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder vscodeExtensionMarketplaceEnabled(final String vscodeExtensionMarketplaceEnabled) {
        this.vscodeExtensionMarketplaceEnabled = vscodeExtensionMarketplaceEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder vscodeExtensionMarketplaceExtensionHostDomain(final String vscodeExtensionMarketplaceExtensionHostDomain) {
        this.vscodeExtensionMarketplaceExtensionHostDomain = vscodeExtensionMarketplaceExtensionHostDomain;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder vscodeExtensionMarketplaceSingleOriginFallbackEnabled(final String vscodeExtensionMarketplaceSingleOriginFallbackEnabled) {
        this.vscodeExtensionMarketplaceSingleOriginFallbackEnabled = vscodeExtensionMarketplaceSingleOriginFallbackEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder reindexingMinimumIndexSize(final String reindexingMinimumIndexSize) {
        this.reindexingMinimumIndexSize = reindexingMinimumIndexSize;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder reindexingMinimumRelativeBloatSize(final String reindexingMinimumRelativeBloatSize) {
        this.reindexingMinimumRelativeBloatSize = reindexingMinimumRelativeBloatSize;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder anonymousSearchesAllowed(final String anonymousSearchesAllowed) {
        this.anonymousSearchesAllowed = anonymousSearchesAllowed;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder delayUserAccountSelfDeletion(final String delayUserAccountSelfDeletion) {
        this.delayUserAccountSelfDeletion = delayUserAccountSelfDeletion;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder backgroundOperationsMaxJobs(final String backgroundOperationsMaxJobs) {
        this.backgroundOperationsMaxJobs = backgroundOperationsMaxJobs;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder pgAshSamplingEnabled(final String pgAshSamplingEnabled) {
        this.pgAshSamplingEnabled = pgAshSamplingEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder pgAshSampleIntervalSeconds(final String pgAshSampleIntervalSeconds) {
        this.pgAshSampleIntervalSeconds = pgAshSampleIntervalSeconds;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder granularTokensEnforcedAfter(final String granularTokensEnforcedAfter) {
        this.granularTokensEnforcedAfter = granularTokensEnforcedAfter;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder loggingFieldSchemaVersion(final Integer loggingFieldSchemaVersion) {
        this.loggingFieldSchemaVersion = loggingFieldSchemaVersion;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder loggingFieldDualEmitTarget(final Integer loggingFieldDualEmitTarget) {
        this.loggingFieldDualEmitTarget = loggingFieldDualEmitTarget;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder deactivateDormantUsers(final String deactivateDormantUsers) {
        this.deactivateDormantUsers = deactivateDormantUsers;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder deactivateDormantUsersPeriod(final String deactivateDormantUsersPeriod) {
        this.deactivateDormantUsersPeriod = deactivateDormantUsersPeriod;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder nugetSkipMetadataUrlValidation(final String nugetSkipMetadataUrlValidation) {
        this.nugetSkipMetadataUrlValidation = nugetSkipMetadataUrlValidation;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder helmMaxPackagesCount(final String helmMaxPackagesCount) {
        this.helmMaxPackagesCount = helmMaxPackagesCount;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder mcpServerEnabled(final String mcpServerEnabled) {
        this.mcpServerEnabled = mcpServerEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder dynamicClientRegistrationEnabled(final String dynamicClientRegistrationEnabled) {
        this.dynamicClientRegistrationEnabled = dynamicClientRegistrationEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder activeContextPauseIndexing(final String activeContextPauseIndexing) {
        this.activeContextPauseIndexing = activeContextPauseIndexing;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder allowedIntegrations(final List<String> allowedIntegrations) {
        this.allowedIntegrations = allowedIntegrations;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder automaticPurchasedStorageAllocation(final String automaticPurchasedStorageAllocation) {
        this.automaticPurchasedStorageAllocation = automaticPurchasedStorageAllocation;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder checkNamespacePlan(final String checkNamespacePlan) {
        this.checkNamespacePlan = checkNamespacePlan;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder geoNodeAllowedIps(final String geoNodeAllowedIps) {
        this.geoNodeAllowedIps = geoNodeAllowedIps;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder geoStatusTimeout(final String geoStatusTimeout) {
        this.geoStatusTimeout = geoStatusTimeout;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder modelPromptCacheEnabled(final String modelPromptCacheEnabled) {
        this.modelPromptCacheEnabled = modelPromptCacheEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder receptiveClusterAgentsEnabled(final String receptiveClusterAgentsEnabled) {
        this.receptiveClusterAgentsEnabled = receptiveClusterAgentsEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder secretDetectionTokenRevocationEnabled(final String secretDetectionTokenRevocationEnabled) {
        this.secretDetectionTokenRevocationEnabled = secretDetectionTokenRevocationEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder secretDetectionTokenRevocationUrl(final String secretDetectionTokenRevocationUrl) {
        this.secretDetectionTokenRevocationUrl = secretDetectionTokenRevocationUrl;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder secretDetectionTokenRevocationToken(final String secretDetectionTokenRevocationToken) {
        this.secretDetectionTokenRevocationToken = secretDetectionTokenRevocationToken;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder secretDetectionRevocationTokenTypesUrl(final String secretDetectionRevocationTokenTypesUrl) {
        this.secretDetectionRevocationTokenTypesUrl = secretDetectionRevocationTokenTypesUrl;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder secretDetectionServiceAuthToken(final String secretDetectionServiceAuthToken) {
        this.secretDetectionServiceAuthToken = secretDetectionServiceAuthToken;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder secretDetectionServiceUrl(final String secretDetectionServiceUrl) {
        this.secretDetectionServiceUrl = secretDetectionServiceUrl;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder secretPushProtectionAvailable(final String secretPushProtectionAvailable) {
        this.secretPushProtectionAvailable = secretPushProtectionAvailable;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder productAnalyticsEnabled(final String productAnalyticsEnabled) {
        this.productAnalyticsEnabled = productAnalyticsEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder productAnalyticsDataCollectorHost(final String productAnalyticsDataCollectorHost) {
        this.productAnalyticsDataCollectorHost = productAnalyticsDataCollectorHost;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder productAnalyticsConfiguratorConnectionString(final String productAnalyticsConfiguratorConnectionString) {
        this.productAnalyticsConfiguratorConnectionString = productAnalyticsConfiguratorConnectionString;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder cubeApiBaseUrl(final String cubeApiBaseUrl) {
        this.cubeApiBaseUrl = cubeApiBaseUrl;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder cubeApiKey(final String cubeApiKey) {
        this.cubeApiKey = cubeApiKey;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder toolApprovalForSessionEnabled(final String toolApprovalForSessionEnabled) {
        this.toolApprovalForSessionEnabled = toolApprovalForSessionEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder toolApprovalForSessionAvailability(final String toolApprovalForSessionAvailability) {
        this.toolApprovalForSessionAvailability = toolApprovalForSessionAvailability;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder foundationalAgentsDefaultEnabled(final String foundationalAgentsDefaultEnabled) {
        this.foundationalAgentsDefaultEnabled = foundationalAgentsDefaultEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder foundationalAgentsStatuses(final List<Map<String, Object>> foundationalAgentsStatuses) {
        this.foundationalAgentsStatuses = foundationalAgentsStatuses;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder orbitAutoIndexRootNamespace(final String orbitAutoIndexRootNamespace) {
        this.orbitAutoIndexRootNamespace = orbitAutoIndexRootNamespace;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder orbitDapEnabledByDefault(final String orbitDapEnabledByDefault) {
        this.orbitDapEnabledByDefault = orbitDapEnabledByDefault;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder orbitQueryLimit(final String orbitQueryLimit) {
        this.orbitQueryLimit = orbitQueryLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder orbitIndexingStatusLimit(final String orbitIndexingStatusLimit) {
        this.orbitIndexingStatusLimit = orbitIndexingStatusLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder orbitItemCountsLimit(final String orbitItemCountsLimit) {
        this.orbitItemCountsLimit = orbitItemCountsLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder orbitRateLimitAllowlistRaw(final String orbitRateLimitAllowlistRaw) {
        this.orbitRateLimitAllowlistRaw = orbitRateLimitAllowlistRaw;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder epicMoveListLimit(final String epicMoveListLimit) {
        this.epicMoveListLimit = epicMoveListLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder previewBillableUserChangeLimit(final String previewBillableUserChangeLimit) {
        this.previewBillableUserChangeLimit = previewBillableUserChangeLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder insightsQueryLimit(final String insightsQueryLimit) {
        this.insightsQueryLimit = insightsQueryLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder dastConfigurationShowLimit(final String dastConfigurationShowLimit) {
        this.dastConfigurationShowLimit = dastConfigurationShowLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder scannedResourcesArtifactsCountLimit(final String scannedResourcesArtifactsCountLimit) {
        this.scannedResourcesArtifactsCountLimit = scannedResourcesArtifactsCountLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder scannedResourcesArtifactsSizeLimitMegabytes(final String scannedResourcesArtifactsSizeLimitMegabytes) {
        this.scannedResourcesArtifactsSizeLimitMegabytes = scannedResourcesArtifactsSizeLimitMegabytes;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder scannedResourcesCsvDownloadLimit(final String scannedResourcesCsvDownloadLimit) {
        this.scannedResourcesCsvDownloadLimit = scannedResourcesCsvDownloadLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder scannedResourcesPipelinesQueryLimit(final String scannedResourcesPipelinesQueryLimit) {
        this.scannedResourcesPipelinesQueryLimit = scannedResourcesPipelinesQueryLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder subscriptionUsagePerMinuteLimit(final String subscriptionUsagePerMinuteLimit) {
        this.subscriptionUsagePerMinuteLimit = subscriptionUsagePerMinuteLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder subscriptionUsagePerHourLimit(final String subscriptionUsagePerHourLimit) {
        this.subscriptionUsagePerHourLimit = subscriptionUsagePerHourLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder subscriptionUsagePerDayLimit(final String subscriptionUsagePerDayLimit) {
        this.subscriptionUsagePerDayLimit = subscriptionUsagePerDayLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder budgetCapUpdatePerMinuteLimit(final String budgetCapUpdatePerMinuteLimit) {
        this.budgetCapUpdatePerMinuteLimit = budgetCapUpdatePerMinuteLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder budgetCapUpdatePerHourLimit(final String budgetCapUpdatePerHourLimit) {
        this.budgetCapUpdatePerHourLimit = budgetCapUpdatePerHourLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder budgetCapUpdatePerDayLimit(final String budgetCapUpdatePerDayLimit) {
        this.budgetCapUpdatePerDayLimit = budgetCapUpdatePerDayLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder subscriptionsPaymentFormPerHourLimit(final String subscriptionsPaymentFormPerHourLimit) {
        this.subscriptionsPaymentFormPerHourLimit = subscriptionsPaymentFormPerHourLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder subscriptionsValidatePaymentMethodPerHourLimit(final String subscriptionsValidatePaymentMethodPerHourLimit) {
        this.subscriptionsValidatePaymentMethodPerHourLimit = subscriptionsValidatePaymentMethodPerHourLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder creditsUsagePerMinuteLimit(final String creditsUsagePerMinuteLimit) {
        this.creditsUsagePerMinuteLimit = creditsUsagePerMinuteLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder creditsUsagePerHourLimit(final String creditsUsagePerHourLimit) {
        this.creditsUsagePerHourLimit = creditsUsagePerHourLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder creditsUsagePerDayLimit(final String creditsUsagePerDayLimit) {
        this.creditsUsagePerDayLimit = creditsUsagePerDayLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder trialCreateLimit(final String trialCreateLimit) {
        this.trialCreateLimit = trialCreateLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder handRaiseLeadCreateLimit(final String handRaiseLeadCreateLimit) {
        this.handRaiseLeadCreateLimit = handRaiseLeadCreateLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder billedUsersScanPerMinuteLimit(final String billedUsersScanPerMinuteLimit) {
        this.billedUsersScanPerMinuteLimit = billedUsersScanPerMinuteLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder billedUsersScanPerHourLimit(final String billedUsersScanPerHourLimit) {
        this.billedUsersScanPerHourLimit = billedUsersScanPerHourLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder billedUsersScanPerDayLimit(final String billedUsersScanPerDayLimit) {
        this.billedUsersScanPerDayLimit = billedUsersScanPerDayLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder seatUsageExportLimit(final String seatUsageExportLimit) {
        this.seatUsageExportLimit = seatUsageExportLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder scanExecutionPoliciesActionLimit(final String scanExecutionPoliciesActionLimit) {
        this.scanExecutionPoliciesActionLimit = scanExecutionPoliciesActionLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder scanExecutionPoliciesScheduleLimit(final String scanExecutionPoliciesScheduleLimit) {
        this.scanExecutionPoliciesScheduleLimit = scanExecutionPoliciesScheduleLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder scanExecutionPoliciesPerConfigurationLimit(final String scanExecutionPoliciesPerConfigurationLimit) {
        this.scanExecutionPoliciesPerConfigurationLimit = scanExecutionPoliciesPerConfigurationLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder vulnerabilityManagementPoliciesPerConfigurationLimit(final String vulnerabilityManagementPoliciesPerConfigurationLimit) {
        this.vulnerabilityManagementPoliciesPerConfigurationLimit = vulnerabilityManagementPoliciesPerConfigurationLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder policyStoreExperimentEnabled(final String policyStoreExperimentEnabled) {
        this.policyStoreExperimentEnabled = policyStoreExperimentEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder fetchObservabilityAlertsFromCloud(final String fetchObservabilityAlertsFromCloud) {
        this.fetchObservabilityAlertsFromCloud = fetchObservabilityAlertsFromCloud;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder elasticMigrationWorkerEnabled(final String elasticMigrationWorkerEnabled) {
        this.elasticMigrationWorkerEnabled = elasticMigrationWorkerEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder displayGitlabCreditsUserData(final String displayGitlabCreditsUserData) {
        this.displayGitlabCreditsUserData = displayGitlabCreditsUserData;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder vacProjectIdsRaw(final String vacProjectIdsRaw) {
        this.vacProjectIdsRaw = vacProjectIdsRaw;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder signinEnabled(final String signinEnabled) {
        this.signinEnabled = signinEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder preventMergeRequestsAuthorApproval(final String preventMergeRequestsAuthorApproval) {
        this.preventMergeRequestsAuthorApproval = preventMergeRequestsAuthorApproval;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder preventMergeRequestsCommittersApproval(final String preventMergeRequestsCommittersApproval) {
        this.preventMergeRequestsCommittersApproval = preventMergeRequestsCommittersApproval;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder fileTemplateProjectId(final String fileTemplateProjectId) {
        this.fileTemplateProjectId = fileTemplateProjectId;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder updatingNameDisabledForUsers(final String updatingNameDisabledForUsers) {
        this.updatingNameDisabledForUsers = updatingNameDisabledForUsers;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder mavenPackageRequestsForwarding(final String mavenPackageRequestsForwarding) {
        this.mavenPackageRequestsForwarding = mavenPackageRequestsForwarding;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder npmPackageRequestsForwarding(final String npmPackageRequestsForwarding) {
        this.npmPackageRequestsForwarding = npmPackageRequestsForwarding;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder virtualRegistriesEndpointsApiLimit(final String virtualRegistriesEndpointsApiLimit) {
        this.virtualRegistriesEndpointsApiLimit = virtualRegistriesEndpointsApiLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder auditEventsApiLimit(final String auditEventsApiLimit) {
        this.auditEventsApiLimit = auditEventsApiLimit;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder preReceiveSecretDetectionEnabled(final String preReceiveSecretDetectionEnabled) {
        this.preReceiveSecretDetectionEnabled = preReceiveSecretDetectionEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder pypiPackageRequestsForwarding(final String pypiPackageRequestsForwarding) {
        this.pypiPackageRequestsForwarding = pypiPackageRequestsForwarding;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder rubygemsPackageRequestsForwarding(final String rubygemsPackageRequestsForwarding) {
        this.rubygemsPackageRequestsForwarding = rubygemsPackageRequestsForwarding;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder maintenanceMode(final String maintenanceMode) {
        this.maintenanceMode = maintenanceMode;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder maintenanceModeMessage(final String maintenanceModeMessage) {
        this.maintenanceModeMessage = maintenanceModeMessage;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder serviceAccessTokensExpirationEnforced(final String serviceAccessTokensExpirationEnforced) {
        this.serviceAccessTokensExpirationEnforced = serviceAccessTokensExpirationEnforced;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder unconfirmedUsersDeleteAfterDays(final String unconfirmedUsersDeleteAfterDays) {
        this.unconfirmedUsersDeleteAfterDays = unconfirmedUsersDeleteAfterDays;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder makeProfilePrivate(final String makeProfilePrivate) {
        this.makeProfilePrivate = makeProfilePrivate;
        return this;
    }

    public GitLabApplicationSettingOtherFurtherBuilder builtInProjectTemplatesEnabled(final Boolean builtInProjectTemplatesEnabled) {
        this.builtInProjectTemplatesEnabled = builtInProjectTemplatesEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherFurther build() {
        return new GitLabApplicationSettingOtherFurther(offlineTransferExportsEnabled, offlineTransferImportsEnabled, validRunnerRegistrars, deactivationEmailAdditionalText, projectsApiRateLimitUnauthenticated, projectsApiLimit, glqlDbSecondsPerIpLimit, glqlDbSecondsPerQueryLimit, glqlDbSecondsPerUserLimit, glqlDuoDbSecondsPerUserLimit, groupsApiLimit, issuableCsvImportLimit, labelDeleteLimit, createOrganizationApiLimit, crossReferenceChecksLimit, tagsCreateLimit, todosListApiLimit, systemHooksCreateLimit, webHookEventResendLimit, webHookTestLimit, graphqlParticipantFieldsRequestLimit, workItemHierarchyAddChildrenLimit, workItemMoveLimit, workItemUpdateLimit, trackNamespaceVisitsLimit, githubGistsImportLimit, ipv6RateLimitPrefixLength, gitPushPerProjectLimit, gitPushPipelineLimit, gitTwoFactorSessionExpiry, gitRateLimitUsersAllowlist, gitRateLimitUsersAlertlist, namespaceAggregationScheduleLeaseDurationInSeconds, securityTxtContent, securityPolicyGlobalGroupApproversEnabled, securityApprovalPoliciesLimit, securityMrReportCacheLifetimeMinutes, securityScanStaleAfterDays, downstreamPipelineTriggerLimitPerProjectUserSha, jobRetryLimitPerUserProject, jobPlayLimitPerUserProject, jobEraseLimitPerUserProject, jobCancelLimitPerUserProject, asciidocMaxIncludes, aiActionApiRateLimit, aiAuditEventsStreamingEnabled, observabilityBackendSslVerificationEnabled, showMigrateFromJenkinsBanner, vscodeExtensionMarketplace, vscodeExtensionMarketplaceEnabled, vscodeExtensionMarketplaceExtensionHostDomain, vscodeExtensionMarketplaceSingleOriginFallbackEnabled, reindexingMinimumIndexSize, reindexingMinimumRelativeBloatSize, anonymousSearchesAllowed, delayUserAccountSelfDeletion, backgroundOperationsMaxJobs, pgAshSamplingEnabled, pgAshSampleIntervalSeconds, granularTokensEnforcedAfter, loggingFieldSchemaVersion, loggingFieldDualEmitTarget, deactivateDormantUsers, deactivateDormantUsersPeriod, nugetSkipMetadataUrlValidation, helmMaxPackagesCount, mcpServerEnabled, dynamicClientRegistrationEnabled, activeContextPauseIndexing, allowedIntegrations, automaticPurchasedStorageAllocation, checkNamespacePlan, geoNodeAllowedIps, geoStatusTimeout, modelPromptCacheEnabled, receptiveClusterAgentsEnabled, secretDetectionTokenRevocationEnabled, secretDetectionTokenRevocationUrl, secretDetectionTokenRevocationToken, secretDetectionRevocationTokenTypesUrl, secretDetectionServiceAuthToken, secretDetectionServiceUrl, secretPushProtectionAvailable, productAnalyticsEnabled, productAnalyticsDataCollectorHost, productAnalyticsConfiguratorConnectionString, cubeApiBaseUrl, cubeApiKey, toolApprovalForSessionEnabled, toolApprovalForSessionAvailability, foundationalAgentsDefaultEnabled, foundationalAgentsStatuses, orbitAutoIndexRootNamespace, orbitDapEnabledByDefault, orbitQueryLimit, orbitIndexingStatusLimit, orbitItemCountsLimit, orbitRateLimitAllowlistRaw, epicMoveListLimit, previewBillableUserChangeLimit, insightsQueryLimit, dastConfigurationShowLimit, scannedResourcesArtifactsCountLimit, scannedResourcesArtifactsSizeLimitMegabytes, scannedResourcesCsvDownloadLimit, scannedResourcesPipelinesQueryLimit, subscriptionUsagePerMinuteLimit, subscriptionUsagePerHourLimit, subscriptionUsagePerDayLimit, budgetCapUpdatePerMinuteLimit, budgetCapUpdatePerHourLimit, budgetCapUpdatePerDayLimit, subscriptionsPaymentFormPerHourLimit, subscriptionsValidatePaymentMethodPerHourLimit, creditsUsagePerMinuteLimit, creditsUsagePerHourLimit, creditsUsagePerDayLimit, trialCreateLimit, handRaiseLeadCreateLimit, billedUsersScanPerMinuteLimit, billedUsersScanPerHourLimit, billedUsersScanPerDayLimit, seatUsageExportLimit, scanExecutionPoliciesActionLimit, scanExecutionPoliciesScheduleLimit, scanExecutionPoliciesPerConfigurationLimit, vulnerabilityManagementPoliciesPerConfigurationLimit, policyStoreExperimentEnabled, fetchObservabilityAlertsFromCloud, elasticMigrationWorkerEnabled, displayGitlabCreditsUserData, vacProjectIdsRaw, signinEnabled, preventMergeRequestsAuthorApproval, preventMergeRequestsCommittersApproval, fileTemplateProjectId, updatingNameDisabledForUsers, mavenPackageRequestsForwarding, npmPackageRequestsForwarding, virtualRegistriesEndpointsApiLimit, auditEventsApiLimit, preReceiveSecretDetectionEnabled, pypiPackageRequestsForwarding, rubygemsPackageRequestsForwarding, maintenanceMode, maintenanceModeMessage, serviceAccessTokensExpirationEnforced, unconfirmedUsersDeleteAfterDays, makeProfilePrivate, builtInProjectTemplatesEnabled);
    }
}
