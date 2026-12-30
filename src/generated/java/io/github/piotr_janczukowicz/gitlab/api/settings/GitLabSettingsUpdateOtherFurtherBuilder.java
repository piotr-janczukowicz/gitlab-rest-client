package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabSettingsUpdateOtherFurtherBuilder {

    private Integer packageRegistryCleanupPoliciesWorkerCapacity;
    private List<Integer> packageMetadataPurlTypes;
    private Integer pgAshSampleIntervalSeconds;
    private Boolean pgAshSamplingEnabled;
    private Integer projectsApiLimit;
    private Integer projectsApiRateLimitUnauthenticated;
    private Boolean protectedCiVariables;
    private String protectedPathsRaw;
    private String protectedPathsForGetRequestRaw;
    private String protectedBranchWriteLimit;
    private String rateLimitingResponseText;
    private Long receiveMaxInputSize;
    private Long relationExportBatchSize;
    private Boolean rememberMeEnabled;
    private Integer searchRateLimit;
    private String searchRateLimitAllowlistRaw;
    private Integer searchRateLimitUnauthenticated;
    private Long sidekiqJobLimiterCompressionThresholdBytes;
    private Long sidekiqJobLimiterLimitBytes;
    private GitLabSettingsUpdateSidekiqJobLimiterMode sidekiqJobLimiterMode;
    private String sidekiqTimezoneOverride;
    private Map<String, Object> signInRestrictions;
    private Boolean silentAdminExportsEnabled;
    private Boolean silentModeEnabled;
    private Integer snippetSizeLimit;
    private String staticObjectsExternalStorageAuthToken;
    private String staticObjectsExternalStorageUrl;
    private Integer systemHooksCreateLimit;
    private Integer tagsCreateLimit;
    private String terms;
    private Boolean timeTrackingLimitToHours;
    private Integer todosListApiLimit;
    private Boolean topLevelGroupCreationEnabled;
    private Boolean uniqueIpsLimitEnabled;
    private Integer uniqueIpsLimitPerUser;
    private Integer uniqueIpsLimitTimeWindow;
    private Boolean updateRunnerVersionsEnabled;
    private Boolean useClickhouseForAnalytics;
    private Boolean useNatsForAuditStreaming;
    private Boolean versionCheckEnabled;
    private Integer webHookEventResendLimit;
    private Integer webHookTestLimit;
    private Integer workItemHierarchyAddChildrenLimit;
    private String workItemMoveLimit;
    private String workItemUpdateLimit;
    private Boolean activeContextPauseIndexing;
    private Boolean secretDetectionTokenRevocationEnabled;
    private String secretDetectionTokenRevocationUrl;
    private String secretDetectionRevocationTokenTypesUrl;
    private Boolean secretPushProtectionAvailable;
    private String secretDetectionTokenRevocationToken;
    private String secretDetectionServiceAuthToken;
    private String secretDetectionServiceUrl;
    private Long fileTemplateProjectId;
    private Boolean updatingNameDisabledForUsers;
    private Boolean preventMergeRequestsAuthorApproval;
    private Boolean preventMergeRequestsCommittersApproval;
    private Boolean mavenPackageRequestsForwarding;
    private Boolean npmPackageRequestsForwarding;
    private Boolean pypiPackageRequestsForwarding;
    private Boolean rubygemsPackageRequestsForwarding;
    private Integer virtualRegistriesEndpointsApiLimit;
    private Integer auditEventsApiLimit;
    private Integer insightsQueryLimit;
    private Integer dastConfigurationShowLimit;
    private Integer scannedResourcesArtifactsCountLimit;
    private Integer scannedResourcesArtifactsSizeLimitMegabytes;
    private Integer scannedResourcesCsvDownloadLimit;
    private Integer scannedResourcesPipelinesQueryLimit;
    private Integer previewBillableUserChangeLimit;
    private Integer orbitQueryLimit;
    private Integer orbitIndexingStatusLimit;
    private Integer orbitItemCountsLimit;
    private String orbitRateLimitAllowlistRaw;
    private String orbitAutoIndexRootNamespace;
    private String orbitDapEnabledByDefault;
    private Integer subscriptionUsagePerMinuteLimit;
    private Integer subscriptionUsagePerHourLimit;
    private Integer subscriptionUsagePerDayLimit;
    private Integer budgetCapUpdatePerMinuteLimit;
    private Integer budgetCapUpdatePerHourLimit;
    private Integer budgetCapUpdatePerDayLimit;
    private Integer subscriptionsPaymentFormPerHourLimit;
    private Integer subscriptionsValidatePaymentMethodPerHourLimit;
    private Integer creditsUsagePerMinuteLimit;
    private Integer creditsUsagePerHourLimit;
    private Integer creditsUsagePerDayLimit;
    private Integer trialCreateLimit;
    private Integer handRaiseLeadCreateLimit;
    private Integer billedUsersScanPerMinuteLimit;
    private Integer billedUsersScanPerHourLimit;
    private Integer billedUsersScanPerDayLimit;
    private Integer seatUsageExportLimit;
    private Boolean maintenanceMode;
    private String maintenanceModeMessage;
    private Boolean makeProfilePrivate;
    private Boolean serviceAccessTokensExpirationEnforced;
    private Boolean receptiveClusterAgentsEnabled;
    private Boolean builtInProjectTemplatesEnabled;
    private List<String> allowedIntegrations;
    private Boolean automaticPurchasedStorageAllocation;
    private Boolean checkNamespacePlan;
    private String geoNodeAllowedIps;
    private Integer geoStatusTimeout;
    private String globallyAllowedIps;
    private Integer scanExecutionPoliciesActionLimit;
    private Integer scanExecutionPoliciesPerConfigurationLimit;
    private Integer scanExecutionPoliciesScheduleLimit;
    private Integer unconfirmedUsersDeleteAfterDays;
    private Integer vulnerabilityManagementPoliciesPerConfigurationLimit;
    private String denyAllRequestsExceptAllowed;
    private String rootMovedPermanentlyRedirection;
    private String errorTrackingEnabled;
    private String errorTrackingApiUrl;
    private String forcePagesAccessControl;
    private String mathRenderingLimitsEnabled;
    private String organizationClusterAgentAuthorizationEnabled;
    private String instanceTokenPrefix;
    private String instanceLevelAiBetaFeaturesEnabled;
    private String markdownUploadLimitMegabytesPerDay;
    private String milestoneDestroyLimit;
    private String sentryEnabled;
    private String sentryDsn;
    private String sentryClientsideDsn;
    private String sentryEnvironment;
    private String sentryClientsideTracesSampleRate;
    private String invitationFlowEnforcement;
    private String deactivationEmailAdditionalText;
    private String glqlDbSecondsPerIpLimit;
    private String glqlDbSecondsPerQueryLimit;
    private String glqlDbSecondsPerUserLimit;
    private String glqlDuoDbSecondsPerUserLimit;
    private String crossReferenceChecksLimit;
    private String trackNamespaceVisitsLimit;
    private String ipv6RateLimitPrefixLength;
    private String observabilityBackendSslVerificationEnabled;
    private String reindexingMinimumIndexSize;
    private String reindexingMinimumRelativeBloatSize;
    private String anonymousSearchesAllowed;
    private String delayUserAccountSelfDeletion;
    private String backgroundOperationsMaxJobs;
    private String granularTokensEnforcedAfter;
    private String deactivateDormantUsers;
    private String deactivateDormantUsersPeriod;
    private String mcpServerEnabled;
    private String dynamicClientRegistrationEnabled;
    private String modelPromptCacheEnabled;
    private String productAnalyticsEnabled;
    private String productAnalyticsDataCollectorHost;
    private String productAnalyticsConfiguratorConnectionString;

    private GitLabSettingsUpdateOtherFurtherBuilder() {}

    public static GitLabSettingsUpdateOtherFurtherBuilder builder() {
        return new GitLabSettingsUpdateOtherFurtherBuilder();
    }

    public static GitLabSettingsUpdateOtherFurtherBuilder builder(final GitLabSettingsUpdateOtherFurther from) {
        return new GitLabSettingsUpdateOtherFurtherBuilder()
                .packageRegistryCleanupPoliciesWorkerCapacity(from.packageRegistryCleanupPoliciesWorkerCapacity())
                .packageMetadataPurlTypes(from.packageMetadataPurlTypes())
                .pgAshSampleIntervalSeconds(from.pgAshSampleIntervalSeconds())
                .pgAshSamplingEnabled(from.pgAshSamplingEnabled())
                .projectsApiLimit(from.projectsApiLimit())
                .projectsApiRateLimitUnauthenticated(from.projectsApiRateLimitUnauthenticated())
                .protectedCiVariables(from.protectedCiVariables())
                .protectedPathsRaw(from.protectedPathsRaw())
                .protectedPathsForGetRequestRaw(from.protectedPathsForGetRequestRaw())
                .protectedBranchWriteLimit(from.protectedBranchWriteLimit())
                .rateLimitingResponseText(from.rateLimitingResponseText())
                .receiveMaxInputSize(from.receiveMaxInputSize())
                .relationExportBatchSize(from.relationExportBatchSize())
                .rememberMeEnabled(from.rememberMeEnabled())
                .searchRateLimit(from.searchRateLimit())
                .searchRateLimitAllowlistRaw(from.searchRateLimitAllowlistRaw())
                .searchRateLimitUnauthenticated(from.searchRateLimitUnauthenticated())
                .sidekiqJobLimiterCompressionThresholdBytes(from.sidekiqJobLimiterCompressionThresholdBytes())
                .sidekiqJobLimiterLimitBytes(from.sidekiqJobLimiterLimitBytes())
                .sidekiqJobLimiterMode(from.sidekiqJobLimiterMode())
                .sidekiqTimezoneOverride(from.sidekiqTimezoneOverride())
                .signInRestrictions(from.signInRestrictions())
                .silentAdminExportsEnabled(from.silentAdminExportsEnabled())
                .silentModeEnabled(from.silentModeEnabled())
                .snippetSizeLimit(from.snippetSizeLimit())
                .staticObjectsExternalStorageAuthToken(from.staticObjectsExternalStorageAuthToken())
                .staticObjectsExternalStorageUrl(from.staticObjectsExternalStorageUrl())
                .systemHooksCreateLimit(from.systemHooksCreateLimit())
                .tagsCreateLimit(from.tagsCreateLimit())
                .terms(from.terms())
                .timeTrackingLimitToHours(from.timeTrackingLimitToHours())
                .todosListApiLimit(from.todosListApiLimit())
                .topLevelGroupCreationEnabled(from.topLevelGroupCreationEnabled())
                .uniqueIpsLimitEnabled(from.uniqueIpsLimitEnabled())
                .uniqueIpsLimitPerUser(from.uniqueIpsLimitPerUser())
                .uniqueIpsLimitTimeWindow(from.uniqueIpsLimitTimeWindow())
                .updateRunnerVersionsEnabled(from.updateRunnerVersionsEnabled())
                .useClickhouseForAnalytics(from.useClickhouseForAnalytics())
                .useNatsForAuditStreaming(from.useNatsForAuditStreaming())
                .versionCheckEnabled(from.versionCheckEnabled())
                .webHookEventResendLimit(from.webHookEventResendLimit())
                .webHookTestLimit(from.webHookTestLimit())
                .workItemHierarchyAddChildrenLimit(from.workItemHierarchyAddChildrenLimit())
                .workItemMoveLimit(from.workItemMoveLimit())
                .workItemUpdateLimit(from.workItemUpdateLimit())
                .activeContextPauseIndexing(from.activeContextPauseIndexing())
                .secretDetectionTokenRevocationEnabled(from.secretDetectionTokenRevocationEnabled())
                .secretDetectionTokenRevocationUrl(from.secretDetectionTokenRevocationUrl())
                .secretDetectionRevocationTokenTypesUrl(from.secretDetectionRevocationTokenTypesUrl())
                .secretPushProtectionAvailable(from.secretPushProtectionAvailable())
                .secretDetectionTokenRevocationToken(from.secretDetectionTokenRevocationToken())
                .secretDetectionServiceAuthToken(from.secretDetectionServiceAuthToken())
                .secretDetectionServiceUrl(from.secretDetectionServiceUrl())
                .fileTemplateProjectId(from.fileTemplateProjectId())
                .updatingNameDisabledForUsers(from.updatingNameDisabledForUsers())
                .preventMergeRequestsAuthorApproval(from.preventMergeRequestsAuthorApproval())
                .preventMergeRequestsCommittersApproval(from.preventMergeRequestsCommittersApproval())
                .mavenPackageRequestsForwarding(from.mavenPackageRequestsForwarding())
                .npmPackageRequestsForwarding(from.npmPackageRequestsForwarding())
                .pypiPackageRequestsForwarding(from.pypiPackageRequestsForwarding())
                .rubygemsPackageRequestsForwarding(from.rubygemsPackageRequestsForwarding())
                .virtualRegistriesEndpointsApiLimit(from.virtualRegistriesEndpointsApiLimit())
                .auditEventsApiLimit(from.auditEventsApiLimit())
                .insightsQueryLimit(from.insightsQueryLimit())
                .dastConfigurationShowLimit(from.dastConfigurationShowLimit())
                .scannedResourcesArtifactsCountLimit(from.scannedResourcesArtifactsCountLimit())
                .scannedResourcesArtifactsSizeLimitMegabytes(from.scannedResourcesArtifactsSizeLimitMegabytes())
                .scannedResourcesCsvDownloadLimit(from.scannedResourcesCsvDownloadLimit())
                .scannedResourcesPipelinesQueryLimit(from.scannedResourcesPipelinesQueryLimit())
                .previewBillableUserChangeLimit(from.previewBillableUserChangeLimit())
                .orbitQueryLimit(from.orbitQueryLimit())
                .orbitIndexingStatusLimit(from.orbitIndexingStatusLimit())
                .orbitItemCountsLimit(from.orbitItemCountsLimit())
                .orbitRateLimitAllowlistRaw(from.orbitRateLimitAllowlistRaw())
                .orbitAutoIndexRootNamespace(from.orbitAutoIndexRootNamespace())
                .orbitDapEnabledByDefault(from.orbitDapEnabledByDefault())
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
                .maintenanceMode(from.maintenanceMode())
                .maintenanceModeMessage(from.maintenanceModeMessage())
                .makeProfilePrivate(from.makeProfilePrivate())
                .serviceAccessTokensExpirationEnforced(from.serviceAccessTokensExpirationEnforced())
                .receptiveClusterAgentsEnabled(from.receptiveClusterAgentsEnabled())
                .builtInProjectTemplatesEnabled(from.builtInProjectTemplatesEnabled())
                .allowedIntegrations(from.allowedIntegrations())
                .automaticPurchasedStorageAllocation(from.automaticPurchasedStorageAllocation())
                .checkNamespacePlan(from.checkNamespacePlan())
                .geoNodeAllowedIps(from.geoNodeAllowedIps())
                .geoStatusTimeout(from.geoStatusTimeout())
                .globallyAllowedIps(from.globallyAllowedIps())
                .scanExecutionPoliciesActionLimit(from.scanExecutionPoliciesActionLimit())
                .scanExecutionPoliciesPerConfigurationLimit(from.scanExecutionPoliciesPerConfigurationLimit())
                .scanExecutionPoliciesScheduleLimit(from.scanExecutionPoliciesScheduleLimit())
                .unconfirmedUsersDeleteAfterDays(from.unconfirmedUsersDeleteAfterDays())
                .vulnerabilityManagementPoliciesPerConfigurationLimit(from.vulnerabilityManagementPoliciesPerConfigurationLimit())
                .denyAllRequestsExceptAllowed(from.denyAllRequestsExceptAllowed())
                .rootMovedPermanentlyRedirection(from.rootMovedPermanentlyRedirection())
                .errorTrackingEnabled(from.errorTrackingEnabled())
                .errorTrackingApiUrl(from.errorTrackingApiUrl())
                .forcePagesAccessControl(from.forcePagesAccessControl())
                .mathRenderingLimitsEnabled(from.mathRenderingLimitsEnabled())
                .organizationClusterAgentAuthorizationEnabled(from.organizationClusterAgentAuthorizationEnabled())
                .instanceTokenPrefix(from.instanceTokenPrefix())
                .instanceLevelAiBetaFeaturesEnabled(from.instanceLevelAiBetaFeaturesEnabled())
                .markdownUploadLimitMegabytesPerDay(from.markdownUploadLimitMegabytesPerDay())
                .milestoneDestroyLimit(from.milestoneDestroyLimit())
                .sentryEnabled(from.sentryEnabled())
                .sentryDsn(from.sentryDsn())
                .sentryClientsideDsn(from.sentryClientsideDsn())
                .sentryEnvironment(from.sentryEnvironment())
                .sentryClientsideTracesSampleRate(from.sentryClientsideTracesSampleRate())
                .invitationFlowEnforcement(from.invitationFlowEnforcement())
                .deactivationEmailAdditionalText(from.deactivationEmailAdditionalText())
                .glqlDbSecondsPerIpLimit(from.glqlDbSecondsPerIpLimit())
                .glqlDbSecondsPerQueryLimit(from.glqlDbSecondsPerQueryLimit())
                .glqlDbSecondsPerUserLimit(from.glqlDbSecondsPerUserLimit())
                .glqlDuoDbSecondsPerUserLimit(from.glqlDuoDbSecondsPerUserLimit())
                .crossReferenceChecksLimit(from.crossReferenceChecksLimit())
                .trackNamespaceVisitsLimit(from.trackNamespaceVisitsLimit())
                .ipv6RateLimitPrefixLength(from.ipv6RateLimitPrefixLength())
                .observabilityBackendSslVerificationEnabled(from.observabilityBackendSslVerificationEnabled())
                .reindexingMinimumIndexSize(from.reindexingMinimumIndexSize())
                .reindexingMinimumRelativeBloatSize(from.reindexingMinimumRelativeBloatSize())
                .anonymousSearchesAllowed(from.anonymousSearchesAllowed())
                .delayUserAccountSelfDeletion(from.delayUserAccountSelfDeletion())
                .backgroundOperationsMaxJobs(from.backgroundOperationsMaxJobs())
                .granularTokensEnforcedAfter(from.granularTokensEnforcedAfter())
                .deactivateDormantUsers(from.deactivateDormantUsers())
                .deactivateDormantUsersPeriod(from.deactivateDormantUsersPeriod())
                .mcpServerEnabled(from.mcpServerEnabled())
                .dynamicClientRegistrationEnabled(from.dynamicClientRegistrationEnabled())
                .modelPromptCacheEnabled(from.modelPromptCacheEnabled())
                .productAnalyticsEnabled(from.productAnalyticsEnabled())
                .productAnalyticsDataCollectorHost(from.productAnalyticsDataCollectorHost())
                .productAnalyticsConfiguratorConnectionString(from.productAnalyticsConfiguratorConnectionString());
    }

    public GitLabSettingsUpdateOtherFurtherBuilder packageRegistryCleanupPoliciesWorkerCapacity(final Integer packageRegistryCleanupPoliciesWorkerCapacity) {
        this.packageRegistryCleanupPoliciesWorkerCapacity = packageRegistryCleanupPoliciesWorkerCapacity;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder packageMetadataPurlTypes(final List<Integer> packageMetadataPurlTypes) {
        this.packageMetadataPurlTypes = packageMetadataPurlTypes;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder pgAshSampleIntervalSeconds(final Integer pgAshSampleIntervalSeconds) {
        this.pgAshSampleIntervalSeconds = pgAshSampleIntervalSeconds;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder pgAshSamplingEnabled(final Boolean pgAshSamplingEnabled) {
        this.pgAshSamplingEnabled = pgAshSamplingEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder projectsApiLimit(final Integer projectsApiLimit) {
        this.projectsApiLimit = projectsApiLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder projectsApiRateLimitUnauthenticated(final Integer projectsApiRateLimitUnauthenticated) {
        this.projectsApiRateLimitUnauthenticated = projectsApiRateLimitUnauthenticated;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder protectedCiVariables(final Boolean protectedCiVariables) {
        this.protectedCiVariables = protectedCiVariables;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder protectedPathsRaw(final String protectedPathsRaw) {
        this.protectedPathsRaw = protectedPathsRaw;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder protectedPathsForGetRequestRaw(final String protectedPathsForGetRequestRaw) {
        this.protectedPathsForGetRequestRaw = protectedPathsForGetRequestRaw;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder protectedBranchWriteLimit(final String protectedBranchWriteLimit) {
        this.protectedBranchWriteLimit = protectedBranchWriteLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder rateLimitingResponseText(final String rateLimitingResponseText) {
        this.rateLimitingResponseText = rateLimitingResponseText;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder receiveMaxInputSize(final Long receiveMaxInputSize) {
        this.receiveMaxInputSize = receiveMaxInputSize;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder relationExportBatchSize(final Long relationExportBatchSize) {
        this.relationExportBatchSize = relationExportBatchSize;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder rememberMeEnabled(final Boolean rememberMeEnabled) {
        this.rememberMeEnabled = rememberMeEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder searchRateLimit(final Integer searchRateLimit) {
        this.searchRateLimit = searchRateLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder searchRateLimitAllowlistRaw(final String searchRateLimitAllowlistRaw) {
        this.searchRateLimitAllowlistRaw = searchRateLimitAllowlistRaw;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder searchRateLimitUnauthenticated(final Integer searchRateLimitUnauthenticated) {
        this.searchRateLimitUnauthenticated = searchRateLimitUnauthenticated;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder sidekiqJobLimiterCompressionThresholdBytes(final Long sidekiqJobLimiterCompressionThresholdBytes) {
        this.sidekiqJobLimiterCompressionThresholdBytes = sidekiqJobLimiterCompressionThresholdBytes;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder sidekiqJobLimiterLimitBytes(final Long sidekiqJobLimiterLimitBytes) {
        this.sidekiqJobLimiterLimitBytes = sidekiqJobLimiterLimitBytes;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder sidekiqJobLimiterMode(final GitLabSettingsUpdateSidekiqJobLimiterMode sidekiqJobLimiterMode) {
        this.sidekiqJobLimiterMode = sidekiqJobLimiterMode;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder sidekiqTimezoneOverride(final String sidekiqTimezoneOverride) {
        this.sidekiqTimezoneOverride = sidekiqTimezoneOverride;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder signInRestrictions(final Map<String, Object> signInRestrictions) {
        this.signInRestrictions = signInRestrictions;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder silentAdminExportsEnabled(final Boolean silentAdminExportsEnabled) {
        this.silentAdminExportsEnabled = silentAdminExportsEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder silentModeEnabled(final Boolean silentModeEnabled) {
        this.silentModeEnabled = silentModeEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder snippetSizeLimit(final Integer snippetSizeLimit) {
        this.snippetSizeLimit = snippetSizeLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder staticObjectsExternalStorageAuthToken(final String staticObjectsExternalStorageAuthToken) {
        this.staticObjectsExternalStorageAuthToken = staticObjectsExternalStorageAuthToken;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder staticObjectsExternalStorageUrl(final String staticObjectsExternalStorageUrl) {
        this.staticObjectsExternalStorageUrl = staticObjectsExternalStorageUrl;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder systemHooksCreateLimit(final Integer systemHooksCreateLimit) {
        this.systemHooksCreateLimit = systemHooksCreateLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder tagsCreateLimit(final Integer tagsCreateLimit) {
        this.tagsCreateLimit = tagsCreateLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder terms(final String terms) {
        this.terms = terms;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder timeTrackingLimitToHours(final Boolean timeTrackingLimitToHours) {
        this.timeTrackingLimitToHours = timeTrackingLimitToHours;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder todosListApiLimit(final Integer todosListApiLimit) {
        this.todosListApiLimit = todosListApiLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder topLevelGroupCreationEnabled(final Boolean topLevelGroupCreationEnabled) {
        this.topLevelGroupCreationEnabled = topLevelGroupCreationEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder uniqueIpsLimitEnabled(final Boolean uniqueIpsLimitEnabled) {
        this.uniqueIpsLimitEnabled = uniqueIpsLimitEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder uniqueIpsLimitPerUser(final Integer uniqueIpsLimitPerUser) {
        this.uniqueIpsLimitPerUser = uniqueIpsLimitPerUser;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder uniqueIpsLimitTimeWindow(final Integer uniqueIpsLimitTimeWindow) {
        this.uniqueIpsLimitTimeWindow = uniqueIpsLimitTimeWindow;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder updateRunnerVersionsEnabled(final Boolean updateRunnerVersionsEnabled) {
        this.updateRunnerVersionsEnabled = updateRunnerVersionsEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder useClickhouseForAnalytics(final Boolean useClickhouseForAnalytics) {
        this.useClickhouseForAnalytics = useClickhouseForAnalytics;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder useNatsForAuditStreaming(final Boolean useNatsForAuditStreaming) {
        this.useNatsForAuditStreaming = useNatsForAuditStreaming;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder versionCheckEnabled(final Boolean versionCheckEnabled) {
        this.versionCheckEnabled = versionCheckEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder webHookEventResendLimit(final Integer webHookEventResendLimit) {
        this.webHookEventResendLimit = webHookEventResendLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder webHookTestLimit(final Integer webHookTestLimit) {
        this.webHookTestLimit = webHookTestLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder workItemHierarchyAddChildrenLimit(final Integer workItemHierarchyAddChildrenLimit) {
        this.workItemHierarchyAddChildrenLimit = workItemHierarchyAddChildrenLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder workItemMoveLimit(final String workItemMoveLimit) {
        this.workItemMoveLimit = workItemMoveLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder workItemUpdateLimit(final String workItemUpdateLimit) {
        this.workItemUpdateLimit = workItemUpdateLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder activeContextPauseIndexing(final Boolean activeContextPauseIndexing) {
        this.activeContextPauseIndexing = activeContextPauseIndexing;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder secretDetectionTokenRevocationEnabled(final Boolean secretDetectionTokenRevocationEnabled) {
        this.secretDetectionTokenRevocationEnabled = secretDetectionTokenRevocationEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder secretDetectionTokenRevocationUrl(final String secretDetectionTokenRevocationUrl) {
        this.secretDetectionTokenRevocationUrl = secretDetectionTokenRevocationUrl;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder secretDetectionRevocationTokenTypesUrl(final String secretDetectionRevocationTokenTypesUrl) {
        this.secretDetectionRevocationTokenTypesUrl = secretDetectionRevocationTokenTypesUrl;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder secretPushProtectionAvailable(final Boolean secretPushProtectionAvailable) {
        this.secretPushProtectionAvailable = secretPushProtectionAvailable;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder secretDetectionTokenRevocationToken(final String secretDetectionTokenRevocationToken) {
        this.secretDetectionTokenRevocationToken = secretDetectionTokenRevocationToken;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder secretDetectionServiceAuthToken(final String secretDetectionServiceAuthToken) {
        this.secretDetectionServiceAuthToken = secretDetectionServiceAuthToken;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder secretDetectionServiceUrl(final String secretDetectionServiceUrl) {
        this.secretDetectionServiceUrl = secretDetectionServiceUrl;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder fileTemplateProjectId(final Long fileTemplateProjectId) {
        this.fileTemplateProjectId = fileTemplateProjectId;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder updatingNameDisabledForUsers(final Boolean updatingNameDisabledForUsers) {
        this.updatingNameDisabledForUsers = updatingNameDisabledForUsers;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder preventMergeRequestsAuthorApproval(final Boolean preventMergeRequestsAuthorApproval) {
        this.preventMergeRequestsAuthorApproval = preventMergeRequestsAuthorApproval;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder preventMergeRequestsCommittersApproval(final Boolean preventMergeRequestsCommittersApproval) {
        this.preventMergeRequestsCommittersApproval = preventMergeRequestsCommittersApproval;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder mavenPackageRequestsForwarding(final Boolean mavenPackageRequestsForwarding) {
        this.mavenPackageRequestsForwarding = mavenPackageRequestsForwarding;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder npmPackageRequestsForwarding(final Boolean npmPackageRequestsForwarding) {
        this.npmPackageRequestsForwarding = npmPackageRequestsForwarding;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder pypiPackageRequestsForwarding(final Boolean pypiPackageRequestsForwarding) {
        this.pypiPackageRequestsForwarding = pypiPackageRequestsForwarding;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder rubygemsPackageRequestsForwarding(final Boolean rubygemsPackageRequestsForwarding) {
        this.rubygemsPackageRequestsForwarding = rubygemsPackageRequestsForwarding;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder virtualRegistriesEndpointsApiLimit(final Integer virtualRegistriesEndpointsApiLimit) {
        this.virtualRegistriesEndpointsApiLimit = virtualRegistriesEndpointsApiLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder auditEventsApiLimit(final Integer auditEventsApiLimit) {
        this.auditEventsApiLimit = auditEventsApiLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder insightsQueryLimit(final Integer insightsQueryLimit) {
        this.insightsQueryLimit = insightsQueryLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder dastConfigurationShowLimit(final Integer dastConfigurationShowLimit) {
        this.dastConfigurationShowLimit = dastConfigurationShowLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder scannedResourcesArtifactsCountLimit(final Integer scannedResourcesArtifactsCountLimit) {
        this.scannedResourcesArtifactsCountLimit = scannedResourcesArtifactsCountLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder scannedResourcesArtifactsSizeLimitMegabytes(final Integer scannedResourcesArtifactsSizeLimitMegabytes) {
        this.scannedResourcesArtifactsSizeLimitMegabytes = scannedResourcesArtifactsSizeLimitMegabytes;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder scannedResourcesCsvDownloadLimit(final Integer scannedResourcesCsvDownloadLimit) {
        this.scannedResourcesCsvDownloadLimit = scannedResourcesCsvDownloadLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder scannedResourcesPipelinesQueryLimit(final Integer scannedResourcesPipelinesQueryLimit) {
        this.scannedResourcesPipelinesQueryLimit = scannedResourcesPipelinesQueryLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder previewBillableUserChangeLimit(final Integer previewBillableUserChangeLimit) {
        this.previewBillableUserChangeLimit = previewBillableUserChangeLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder orbitQueryLimit(final Integer orbitQueryLimit) {
        this.orbitQueryLimit = orbitQueryLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder orbitIndexingStatusLimit(final Integer orbitIndexingStatusLimit) {
        this.orbitIndexingStatusLimit = orbitIndexingStatusLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder orbitItemCountsLimit(final Integer orbitItemCountsLimit) {
        this.orbitItemCountsLimit = orbitItemCountsLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder orbitRateLimitAllowlistRaw(final String orbitRateLimitAllowlistRaw) {
        this.orbitRateLimitAllowlistRaw = orbitRateLimitAllowlistRaw;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder orbitAutoIndexRootNamespace(final String orbitAutoIndexRootNamespace) {
        this.orbitAutoIndexRootNamespace = orbitAutoIndexRootNamespace;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder orbitDapEnabledByDefault(final String orbitDapEnabledByDefault) {
        this.orbitDapEnabledByDefault = orbitDapEnabledByDefault;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder subscriptionUsagePerMinuteLimit(final Integer subscriptionUsagePerMinuteLimit) {
        this.subscriptionUsagePerMinuteLimit = subscriptionUsagePerMinuteLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder subscriptionUsagePerHourLimit(final Integer subscriptionUsagePerHourLimit) {
        this.subscriptionUsagePerHourLimit = subscriptionUsagePerHourLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder subscriptionUsagePerDayLimit(final Integer subscriptionUsagePerDayLimit) {
        this.subscriptionUsagePerDayLimit = subscriptionUsagePerDayLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder budgetCapUpdatePerMinuteLimit(final Integer budgetCapUpdatePerMinuteLimit) {
        this.budgetCapUpdatePerMinuteLimit = budgetCapUpdatePerMinuteLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder budgetCapUpdatePerHourLimit(final Integer budgetCapUpdatePerHourLimit) {
        this.budgetCapUpdatePerHourLimit = budgetCapUpdatePerHourLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder budgetCapUpdatePerDayLimit(final Integer budgetCapUpdatePerDayLimit) {
        this.budgetCapUpdatePerDayLimit = budgetCapUpdatePerDayLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder subscriptionsPaymentFormPerHourLimit(final Integer subscriptionsPaymentFormPerHourLimit) {
        this.subscriptionsPaymentFormPerHourLimit = subscriptionsPaymentFormPerHourLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder subscriptionsValidatePaymentMethodPerHourLimit(final Integer subscriptionsValidatePaymentMethodPerHourLimit) {
        this.subscriptionsValidatePaymentMethodPerHourLimit = subscriptionsValidatePaymentMethodPerHourLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder creditsUsagePerMinuteLimit(final Integer creditsUsagePerMinuteLimit) {
        this.creditsUsagePerMinuteLimit = creditsUsagePerMinuteLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder creditsUsagePerHourLimit(final Integer creditsUsagePerHourLimit) {
        this.creditsUsagePerHourLimit = creditsUsagePerHourLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder creditsUsagePerDayLimit(final Integer creditsUsagePerDayLimit) {
        this.creditsUsagePerDayLimit = creditsUsagePerDayLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder trialCreateLimit(final Integer trialCreateLimit) {
        this.trialCreateLimit = trialCreateLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder handRaiseLeadCreateLimit(final Integer handRaiseLeadCreateLimit) {
        this.handRaiseLeadCreateLimit = handRaiseLeadCreateLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder billedUsersScanPerMinuteLimit(final Integer billedUsersScanPerMinuteLimit) {
        this.billedUsersScanPerMinuteLimit = billedUsersScanPerMinuteLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder billedUsersScanPerHourLimit(final Integer billedUsersScanPerHourLimit) {
        this.billedUsersScanPerHourLimit = billedUsersScanPerHourLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder billedUsersScanPerDayLimit(final Integer billedUsersScanPerDayLimit) {
        this.billedUsersScanPerDayLimit = billedUsersScanPerDayLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder seatUsageExportLimit(final Integer seatUsageExportLimit) {
        this.seatUsageExportLimit = seatUsageExportLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder maintenanceMode(final Boolean maintenanceMode) {
        this.maintenanceMode = maintenanceMode;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder maintenanceModeMessage(final String maintenanceModeMessage) {
        this.maintenanceModeMessage = maintenanceModeMessage;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder makeProfilePrivate(final Boolean makeProfilePrivate) {
        this.makeProfilePrivate = makeProfilePrivate;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder serviceAccessTokensExpirationEnforced(final Boolean serviceAccessTokensExpirationEnforced) {
        this.serviceAccessTokensExpirationEnforced = serviceAccessTokensExpirationEnforced;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder receptiveClusterAgentsEnabled(final Boolean receptiveClusterAgentsEnabled) {
        this.receptiveClusterAgentsEnabled = receptiveClusterAgentsEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder builtInProjectTemplatesEnabled(final Boolean builtInProjectTemplatesEnabled) {
        this.builtInProjectTemplatesEnabled = builtInProjectTemplatesEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder allowedIntegrations(final List<String> allowedIntegrations) {
        this.allowedIntegrations = allowedIntegrations;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder automaticPurchasedStorageAllocation(final Boolean automaticPurchasedStorageAllocation) {
        this.automaticPurchasedStorageAllocation = automaticPurchasedStorageAllocation;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder checkNamespacePlan(final Boolean checkNamespacePlan) {
        this.checkNamespacePlan = checkNamespacePlan;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder geoNodeAllowedIps(final String geoNodeAllowedIps) {
        this.geoNodeAllowedIps = geoNodeAllowedIps;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder geoStatusTimeout(final Integer geoStatusTimeout) {
        this.geoStatusTimeout = geoStatusTimeout;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder globallyAllowedIps(final String globallyAllowedIps) {
        this.globallyAllowedIps = globallyAllowedIps;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder scanExecutionPoliciesActionLimit(final Integer scanExecutionPoliciesActionLimit) {
        this.scanExecutionPoliciesActionLimit = scanExecutionPoliciesActionLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder scanExecutionPoliciesPerConfigurationLimit(final Integer scanExecutionPoliciesPerConfigurationLimit) {
        this.scanExecutionPoliciesPerConfigurationLimit = scanExecutionPoliciesPerConfigurationLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder scanExecutionPoliciesScheduleLimit(final Integer scanExecutionPoliciesScheduleLimit) {
        this.scanExecutionPoliciesScheduleLimit = scanExecutionPoliciesScheduleLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder unconfirmedUsersDeleteAfterDays(final Integer unconfirmedUsersDeleteAfterDays) {
        this.unconfirmedUsersDeleteAfterDays = unconfirmedUsersDeleteAfterDays;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder vulnerabilityManagementPoliciesPerConfigurationLimit(final Integer vulnerabilityManagementPoliciesPerConfigurationLimit) {
        this.vulnerabilityManagementPoliciesPerConfigurationLimit = vulnerabilityManagementPoliciesPerConfigurationLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder denyAllRequestsExceptAllowed(final String denyAllRequestsExceptAllowed) {
        this.denyAllRequestsExceptAllowed = denyAllRequestsExceptAllowed;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder rootMovedPermanentlyRedirection(final String rootMovedPermanentlyRedirection) {
        this.rootMovedPermanentlyRedirection = rootMovedPermanentlyRedirection;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder errorTrackingEnabled(final String errorTrackingEnabled) {
        this.errorTrackingEnabled = errorTrackingEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder errorTrackingApiUrl(final String errorTrackingApiUrl) {
        this.errorTrackingApiUrl = errorTrackingApiUrl;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder forcePagesAccessControl(final String forcePagesAccessControl) {
        this.forcePagesAccessControl = forcePagesAccessControl;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder mathRenderingLimitsEnabled(final String mathRenderingLimitsEnabled) {
        this.mathRenderingLimitsEnabled = mathRenderingLimitsEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder organizationClusterAgentAuthorizationEnabled(final String organizationClusterAgentAuthorizationEnabled) {
        this.organizationClusterAgentAuthorizationEnabled = organizationClusterAgentAuthorizationEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder instanceTokenPrefix(final String instanceTokenPrefix) {
        this.instanceTokenPrefix = instanceTokenPrefix;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder instanceLevelAiBetaFeaturesEnabled(final String instanceLevelAiBetaFeaturesEnabled) {
        this.instanceLevelAiBetaFeaturesEnabled = instanceLevelAiBetaFeaturesEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder markdownUploadLimitMegabytesPerDay(final String markdownUploadLimitMegabytesPerDay) {
        this.markdownUploadLimitMegabytesPerDay = markdownUploadLimitMegabytesPerDay;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder milestoneDestroyLimit(final String milestoneDestroyLimit) {
        this.milestoneDestroyLimit = milestoneDestroyLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder sentryEnabled(final String sentryEnabled) {
        this.sentryEnabled = sentryEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder sentryDsn(final String sentryDsn) {
        this.sentryDsn = sentryDsn;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder sentryClientsideDsn(final String sentryClientsideDsn) {
        this.sentryClientsideDsn = sentryClientsideDsn;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder sentryEnvironment(final String sentryEnvironment) {
        this.sentryEnvironment = sentryEnvironment;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder sentryClientsideTracesSampleRate(final String sentryClientsideTracesSampleRate) {
        this.sentryClientsideTracesSampleRate = sentryClientsideTracesSampleRate;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder invitationFlowEnforcement(final String invitationFlowEnforcement) {
        this.invitationFlowEnforcement = invitationFlowEnforcement;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder deactivationEmailAdditionalText(final String deactivationEmailAdditionalText) {
        this.deactivationEmailAdditionalText = deactivationEmailAdditionalText;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder glqlDbSecondsPerIpLimit(final String glqlDbSecondsPerIpLimit) {
        this.glqlDbSecondsPerIpLimit = glqlDbSecondsPerIpLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder glqlDbSecondsPerQueryLimit(final String glqlDbSecondsPerQueryLimit) {
        this.glqlDbSecondsPerQueryLimit = glqlDbSecondsPerQueryLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder glqlDbSecondsPerUserLimit(final String glqlDbSecondsPerUserLimit) {
        this.glqlDbSecondsPerUserLimit = glqlDbSecondsPerUserLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder glqlDuoDbSecondsPerUserLimit(final String glqlDuoDbSecondsPerUserLimit) {
        this.glqlDuoDbSecondsPerUserLimit = glqlDuoDbSecondsPerUserLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder crossReferenceChecksLimit(final String crossReferenceChecksLimit) {
        this.crossReferenceChecksLimit = crossReferenceChecksLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder trackNamespaceVisitsLimit(final String trackNamespaceVisitsLimit) {
        this.trackNamespaceVisitsLimit = trackNamespaceVisitsLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder ipv6RateLimitPrefixLength(final String ipv6RateLimitPrefixLength) {
        this.ipv6RateLimitPrefixLength = ipv6RateLimitPrefixLength;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder observabilityBackendSslVerificationEnabled(final String observabilityBackendSslVerificationEnabled) {
        this.observabilityBackendSslVerificationEnabled = observabilityBackendSslVerificationEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder reindexingMinimumIndexSize(final String reindexingMinimumIndexSize) {
        this.reindexingMinimumIndexSize = reindexingMinimumIndexSize;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder reindexingMinimumRelativeBloatSize(final String reindexingMinimumRelativeBloatSize) {
        this.reindexingMinimumRelativeBloatSize = reindexingMinimumRelativeBloatSize;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder anonymousSearchesAllowed(final String anonymousSearchesAllowed) {
        this.anonymousSearchesAllowed = anonymousSearchesAllowed;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder delayUserAccountSelfDeletion(final String delayUserAccountSelfDeletion) {
        this.delayUserAccountSelfDeletion = delayUserAccountSelfDeletion;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder backgroundOperationsMaxJobs(final String backgroundOperationsMaxJobs) {
        this.backgroundOperationsMaxJobs = backgroundOperationsMaxJobs;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder granularTokensEnforcedAfter(final String granularTokensEnforcedAfter) {
        this.granularTokensEnforcedAfter = granularTokensEnforcedAfter;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder deactivateDormantUsers(final String deactivateDormantUsers) {
        this.deactivateDormantUsers = deactivateDormantUsers;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder deactivateDormantUsersPeriod(final String deactivateDormantUsersPeriod) {
        this.deactivateDormantUsersPeriod = deactivateDormantUsersPeriod;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder mcpServerEnabled(final String mcpServerEnabled) {
        this.mcpServerEnabled = mcpServerEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder dynamicClientRegistrationEnabled(final String dynamicClientRegistrationEnabled) {
        this.dynamicClientRegistrationEnabled = dynamicClientRegistrationEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder modelPromptCacheEnabled(final String modelPromptCacheEnabled) {
        this.modelPromptCacheEnabled = modelPromptCacheEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder productAnalyticsEnabled(final String productAnalyticsEnabled) {
        this.productAnalyticsEnabled = productAnalyticsEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder productAnalyticsDataCollectorHost(final String productAnalyticsDataCollectorHost) {
        this.productAnalyticsDataCollectorHost = productAnalyticsDataCollectorHost;
        return this;
    }

    public GitLabSettingsUpdateOtherFurtherBuilder productAnalyticsConfiguratorConnectionString(final String productAnalyticsConfiguratorConnectionString) {
        this.productAnalyticsConfiguratorConnectionString = productAnalyticsConfiguratorConnectionString;
        return this;
    }

    public GitLabSettingsUpdateOtherFurther build() {
        return new GitLabSettingsUpdateOtherFurther(packageRegistryCleanupPoliciesWorkerCapacity, packageMetadataPurlTypes, pgAshSampleIntervalSeconds, pgAshSamplingEnabled, projectsApiLimit, projectsApiRateLimitUnauthenticated, protectedCiVariables, protectedPathsRaw, protectedPathsForGetRequestRaw, protectedBranchWriteLimit, rateLimitingResponseText, receiveMaxInputSize, relationExportBatchSize, rememberMeEnabled, searchRateLimit, searchRateLimitAllowlistRaw, searchRateLimitUnauthenticated, sidekiqJobLimiterCompressionThresholdBytes, sidekiqJobLimiterLimitBytes, sidekiqJobLimiterMode, sidekiqTimezoneOverride, signInRestrictions, silentAdminExportsEnabled, silentModeEnabled, snippetSizeLimit, staticObjectsExternalStorageAuthToken, staticObjectsExternalStorageUrl, systemHooksCreateLimit, tagsCreateLimit, terms, timeTrackingLimitToHours, todosListApiLimit, topLevelGroupCreationEnabled, uniqueIpsLimitEnabled, uniqueIpsLimitPerUser, uniqueIpsLimitTimeWindow, updateRunnerVersionsEnabled, useClickhouseForAnalytics, useNatsForAuditStreaming, versionCheckEnabled, webHookEventResendLimit, webHookTestLimit, workItemHierarchyAddChildrenLimit, workItemMoveLimit, workItemUpdateLimit, activeContextPauseIndexing, secretDetectionTokenRevocationEnabled, secretDetectionTokenRevocationUrl, secretDetectionRevocationTokenTypesUrl, secretPushProtectionAvailable, secretDetectionTokenRevocationToken, secretDetectionServiceAuthToken, secretDetectionServiceUrl, fileTemplateProjectId, updatingNameDisabledForUsers, preventMergeRequestsAuthorApproval, preventMergeRequestsCommittersApproval, mavenPackageRequestsForwarding, npmPackageRequestsForwarding, pypiPackageRequestsForwarding, rubygemsPackageRequestsForwarding, virtualRegistriesEndpointsApiLimit, auditEventsApiLimit, insightsQueryLimit, dastConfigurationShowLimit, scannedResourcesArtifactsCountLimit, scannedResourcesArtifactsSizeLimitMegabytes, scannedResourcesCsvDownloadLimit, scannedResourcesPipelinesQueryLimit, previewBillableUserChangeLimit, orbitQueryLimit, orbitIndexingStatusLimit, orbitItemCountsLimit, orbitRateLimitAllowlistRaw, orbitAutoIndexRootNamespace, orbitDapEnabledByDefault, subscriptionUsagePerMinuteLimit, subscriptionUsagePerHourLimit, subscriptionUsagePerDayLimit, budgetCapUpdatePerMinuteLimit, budgetCapUpdatePerHourLimit, budgetCapUpdatePerDayLimit, subscriptionsPaymentFormPerHourLimit, subscriptionsValidatePaymentMethodPerHourLimit, creditsUsagePerMinuteLimit, creditsUsagePerHourLimit, creditsUsagePerDayLimit, trialCreateLimit, handRaiseLeadCreateLimit, billedUsersScanPerMinuteLimit, billedUsersScanPerHourLimit, billedUsersScanPerDayLimit, seatUsageExportLimit, maintenanceMode, maintenanceModeMessage, makeProfilePrivate, serviceAccessTokensExpirationEnforced, receptiveClusterAgentsEnabled, builtInProjectTemplatesEnabled, allowedIntegrations, automaticPurchasedStorageAllocation, checkNamespacePlan, geoNodeAllowedIps, geoStatusTimeout, globallyAllowedIps, scanExecutionPoliciesActionLimit, scanExecutionPoliciesPerConfigurationLimit, scanExecutionPoliciesScheduleLimit, unconfirmedUsersDeleteAfterDays, vulnerabilityManagementPoliciesPerConfigurationLimit, denyAllRequestsExceptAllowed, rootMovedPermanentlyRedirection, errorTrackingEnabled, errorTrackingApiUrl, forcePagesAccessControl, mathRenderingLimitsEnabled, organizationClusterAgentAuthorizationEnabled, instanceTokenPrefix, instanceLevelAiBetaFeaturesEnabled, markdownUploadLimitMegabytesPerDay, milestoneDestroyLimit, sentryEnabled, sentryDsn, sentryClientsideDsn, sentryEnvironment, sentryClientsideTracesSampleRate, invitationFlowEnforcement, deactivationEmailAdditionalText, glqlDbSecondsPerIpLimit, glqlDbSecondsPerQueryLimit, glqlDbSecondsPerUserLimit, glqlDuoDbSecondsPerUserLimit, crossReferenceChecksLimit, trackNamespaceVisitsLimit, ipv6RateLimitPrefixLength, observabilityBackendSslVerificationEnabled, reindexingMinimumIndexSize, reindexingMinimumRelativeBloatSize, anonymousSearchesAllowed, delayUserAccountSelfDeletion, backgroundOperationsMaxJobs, granularTokensEnforcedAfter, deactivateDormantUsers, deactivateDormantUsersPeriod, mcpServerEnabled, dynamicClientRegistrationEnabled, modelPromptCacheEnabled, productAnalyticsEnabled, productAnalyticsDataCollectorHost, productAnalyticsConfiguratorConnectionString);
    }
}
