package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSettingsUpdateOtherFurther(
        @Nullable Integer packageRegistryCleanupPoliciesWorkerCapacity,
        @Nullable List<Integer> packageMetadataPurlTypes,
        @Nullable Integer pgAshSampleIntervalSeconds,
        @Nullable Boolean pgAshSamplingEnabled,
        @Nullable Integer projectsApiLimit,
        @Nullable Integer projectsApiRateLimitUnauthenticated,
        @Nullable Boolean protectedCiVariables,
        @Nullable String protectedPathsRaw,
        @Nullable String protectedPathsForGetRequestRaw,
        @Nullable String protectedBranchWriteLimit,
        @Nullable String rateLimitingResponseText,
        @Nullable Long receiveMaxInputSize,
        @Nullable Long relationExportBatchSize,
        @Nullable Boolean rememberMeEnabled,
        @Nullable Integer searchRateLimit,
        @Nullable String searchRateLimitAllowlistRaw,
        @Nullable Integer searchRateLimitUnauthenticated,
        @Nullable Long sidekiqJobLimiterCompressionThresholdBytes,
        @Nullable Long sidekiqJobLimiterLimitBytes,
        @Nullable GitLabSettingsUpdateSidekiqJobLimiterMode sidekiqJobLimiterMode,
        @Nullable String sidekiqTimezoneOverride,

        @Nullable Map<String, Object> signInRestrictions,
        @Nullable Boolean silentAdminExportsEnabled,
        @Nullable Boolean silentModeEnabled,
        @Nullable Integer snippetSizeLimit,
        @Nullable String staticObjectsExternalStorageAuthToken,
        @Nullable String staticObjectsExternalStorageUrl,
        @Nullable Integer systemHooksCreateLimit,
        @Nullable Integer tagsCreateLimit,
        @Nullable String terms,
        @Nullable Boolean timeTrackingLimitToHours,
        @Nullable Integer todosListApiLimit,
        @Nullable Boolean topLevelGroupCreationEnabled,
        @Nullable Boolean uniqueIpsLimitEnabled,
        @Nullable Integer uniqueIpsLimitPerUser,
        @Nullable Integer uniqueIpsLimitTimeWindow,
        @Nullable Boolean updateRunnerVersionsEnabled,
        @Nullable Boolean useClickhouseForAnalytics,
        @Nullable Boolean useNatsForAuditStreaming,
        @Nullable Boolean versionCheckEnabled,
        @Nullable Integer webHookEventResendLimit,
        @Nullable Integer webHookTestLimit,
        @Nullable Integer workItemHierarchyAddChildrenLimit,
        @Nullable String workItemMoveLimit,
        @Nullable String workItemUpdateLimit,
        @Nullable Boolean activeContextPauseIndexing,
        @Nullable Boolean secretDetectionTokenRevocationEnabled,
        @Nullable String secretDetectionTokenRevocationUrl,
        @Nullable String secretDetectionRevocationTokenTypesUrl,
        @Nullable Boolean secretPushProtectionAvailable,
        @Nullable String secretDetectionTokenRevocationToken,
        @Nullable String secretDetectionServiceAuthToken,
        @Nullable String secretDetectionServiceUrl,
        @Nullable Long fileTemplateProjectId,
        @Nullable Boolean updatingNameDisabledForUsers,
        @Nullable Boolean preventMergeRequestsAuthorApproval,
        @Nullable Boolean preventMergeRequestsCommittersApproval,
        @Nullable Boolean mavenPackageRequestsForwarding,
        @Nullable Boolean npmPackageRequestsForwarding,
        @Nullable Boolean pypiPackageRequestsForwarding,
        @Nullable Boolean rubygemsPackageRequestsForwarding,
        @Nullable Integer virtualRegistriesEndpointsApiLimit,
        @Nullable Integer auditEventsApiLimit,
        @Nullable Integer insightsQueryLimit,
        @Nullable Integer dastConfigurationShowLimit,
        @Nullable Integer scannedResourcesArtifactsCountLimit,
        @Nullable Integer scannedResourcesArtifactsSizeLimitMegabytes,
        @Nullable Integer scannedResourcesCsvDownloadLimit,
        @Nullable Integer scannedResourcesPipelinesQueryLimit,
        @Nullable Integer previewBillableUserChangeLimit,
        @Nullable Integer orbitQueryLimit,
        @Nullable Integer orbitIndexingStatusLimit,
        @Nullable Integer orbitItemCountsLimit,
        @Nullable String orbitRateLimitAllowlistRaw,
        @Nullable String orbitAutoIndexRootNamespace,
        @Nullable String orbitDapEnabledByDefault,
        @Nullable Integer subscriptionUsagePerMinuteLimit,
        @Nullable Integer subscriptionUsagePerHourLimit,
        @Nullable Integer subscriptionUsagePerDayLimit,
        @Nullable Integer budgetCapUpdatePerMinuteLimit,
        @Nullable Integer budgetCapUpdatePerHourLimit,
        @Nullable Integer budgetCapUpdatePerDayLimit,
        @Nullable Integer subscriptionsPaymentFormPerHourLimit,
        @Nullable Integer subscriptionsValidatePaymentMethodPerHourLimit,
        @Nullable Integer creditsUsagePerMinuteLimit,
        @Nullable Integer creditsUsagePerHourLimit,
        @Nullable Integer creditsUsagePerDayLimit,
        @Nullable Integer trialCreateLimit,
        @Nullable Integer handRaiseLeadCreateLimit,
        @Nullable Integer billedUsersScanPerMinuteLimit,
        @Nullable Integer billedUsersScanPerHourLimit,
        @Nullable Integer billedUsersScanPerDayLimit,
        @Nullable Integer seatUsageExportLimit,
        @Nullable Boolean maintenanceMode,
        @Nullable String maintenanceModeMessage,
        @Nullable Boolean makeProfilePrivate,
        @Nullable Boolean serviceAccessTokensExpirationEnforced,
        @Nullable Boolean receptiveClusterAgentsEnabled,
        @Nullable Boolean builtInProjectTemplatesEnabled,
        @Nullable List<String> allowedIntegrations,
        @Nullable Boolean automaticPurchasedStorageAllocation,
        @Nullable Boolean checkNamespacePlan,
        @Nullable String geoNodeAllowedIps,
        @Nullable Integer geoStatusTimeout,
        @Nullable String globallyAllowedIps,
        @Nullable Integer scanExecutionPoliciesActionLimit,
        @Nullable Integer scanExecutionPoliciesPerConfigurationLimit,
        @Nullable Integer scanExecutionPoliciesScheduleLimit,
        @Nullable Integer unconfirmedUsersDeleteAfterDays,
        @Nullable Integer vulnerabilityManagementPoliciesPerConfigurationLimit,
        @Nullable String denyAllRequestsExceptAllowed,
        @Nullable String rootMovedPermanentlyRedirection,
        @Nullable String errorTrackingEnabled,
        @Nullable String errorTrackingApiUrl,
        @Nullable String forcePagesAccessControl,
        @Nullable String mathRenderingLimitsEnabled,
        @Nullable String organizationClusterAgentAuthorizationEnabled,
        @Nullable String instanceTokenPrefix,
        @Nullable String instanceLevelAiBetaFeaturesEnabled,
        @Nullable String markdownUploadLimitMegabytesPerDay,
        @Nullable String milestoneDestroyLimit,
        @Nullable String sentryEnabled,
        @Nullable String sentryDsn,
        @Nullable String sentryClientsideDsn,
        @Nullable String sentryEnvironment,
        @Nullable String sentryClientsideTracesSampleRate,
        @Nullable String invitationFlowEnforcement,
        @Nullable String deactivationEmailAdditionalText,
        @Nullable String glqlDbSecondsPerIpLimit,
        @Nullable String glqlDbSecondsPerQueryLimit,
        @Nullable String glqlDbSecondsPerUserLimit,
        @Nullable String glqlDuoDbSecondsPerUserLimit,
        @Nullable String crossReferenceChecksLimit,
        @Nullable String trackNamespaceVisitsLimit,
        @Nullable String ipv6RateLimitPrefixLength,
        @Nullable String observabilityBackendSslVerificationEnabled,
        @Nullable String reindexingMinimumIndexSize,
        @Nullable String reindexingMinimumRelativeBloatSize,
        @Nullable String anonymousSearchesAllowed,
        @Nullable String delayUserAccountSelfDeletion,
        @Nullable String backgroundOperationsMaxJobs,
        @Nullable String granularTokensEnforcedAfter,
        @Nullable String deactivateDormantUsers,
        @Nullable String deactivateDormantUsersPeriod,
        @Nullable String mcpServerEnabled,
        @Nullable String dynamicClientRegistrationEnabled,
        @Nullable String modelPromptCacheEnabled,
        @Nullable String productAnalyticsEnabled,
        @Nullable String productAnalyticsDataCollectorHost,
        @Nullable String productAnalyticsConfiguratorConnectionString) {
    public GitLabSettingsUpdateOtherFurther {
        packageMetadataPurlTypes = ListUtils.copy(packageMetadataPurlTypes);
        signInRestrictions = MapUtils.deepCopy(signInRestrictions);
        allowedIntegrations = ListUtils.copy(allowedIntegrations);
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code staticObjectsExternalStorageAuthToken}, {@code secretDetectionTokenRevocationToken},
     *     {@code secretDetectionServiceAuthToken}, {@code instanceTokenPrefix}, {@code granularTokensEnforcedAfter}
     *     redacted
     */
    @Override
    public String toString() {
        return "GitLabSettingsUpdateOtherFurther[packageRegistryCleanupPoliciesWorkerCapacity="
                + packageRegistryCleanupPoliciesWorkerCapacity + ", packageMetadataPurlTypes="
                + packageMetadataPurlTypes + ", pgAshSampleIntervalSeconds=" + pgAshSampleIntervalSeconds
                + ", pgAshSamplingEnabled=" + pgAshSamplingEnabled + ", projectsApiLimit=" + projectsApiLimit
                + ", projectsApiRateLimitUnauthenticated=" + projectsApiRateLimitUnauthenticated
                + ", protectedCiVariables=" + protectedCiVariables + ", protectedPathsRaw=" + protectedPathsRaw
                + ", protectedPathsForGetRequestRaw=" + protectedPathsForGetRequestRaw + ", protectedBranchWriteLimit="
                + protectedBranchWriteLimit + ", rateLimitingResponseText=" + rateLimitingResponseText
                + ", receiveMaxInputSize=" + receiveMaxInputSize + ", relationExportBatchSize="
                + relationExportBatchSize + ", rememberMeEnabled=" + rememberMeEnabled + ", searchRateLimit="
                + searchRateLimit + ", searchRateLimitAllowlistRaw=" + searchRateLimitAllowlistRaw
                + ", searchRateLimitUnauthenticated=" + searchRateLimitUnauthenticated
                + ", sidekiqJobLimiterCompressionThresholdBytes=" + sidekiqJobLimiterCompressionThresholdBytes
                + ", sidekiqJobLimiterLimitBytes=" + sidekiqJobLimiterLimitBytes + ", sidekiqJobLimiterMode="
                + sidekiqJobLimiterMode + ", sidekiqTimezoneOverride=" + sidekiqTimezoneOverride
                + ", signInRestrictions=" + signInRestrictions + ", silentAdminExportsEnabled="
                + silentAdminExportsEnabled + ", silentModeEnabled=" + silentModeEnabled + ", snippetSizeLimit="
                + snippetSizeLimit
                + ", staticObjectsExternalStorageAuthToken=<redacted>, staticObjectsExternalStorageUrl="
                + staticObjectsExternalStorageUrl + ", systemHooksCreateLimit=" + systemHooksCreateLimit
                + ", tagsCreateLimit=" + tagsCreateLimit + ", terms=" + terms + ", timeTrackingLimitToHours="
                + timeTrackingLimitToHours + ", todosListApiLimit=" + todosListApiLimit
                + ", topLevelGroupCreationEnabled=" + topLevelGroupCreationEnabled + ", uniqueIpsLimitEnabled="
                + uniqueIpsLimitEnabled + ", uniqueIpsLimitPerUser=" + uniqueIpsLimitPerUser
                + ", uniqueIpsLimitTimeWindow=" + uniqueIpsLimitTimeWindow + ", updateRunnerVersionsEnabled="
                + updateRunnerVersionsEnabled + ", useClickhouseForAnalytics=" + useClickhouseForAnalytics
                + ", useNatsForAuditStreaming=" + useNatsForAuditStreaming + ", versionCheckEnabled="
                + versionCheckEnabled + ", webHookEventResendLimit=" + webHookEventResendLimit + ", webHookTestLimit="
                + webHookTestLimit + ", workItemHierarchyAddChildrenLimit=" + workItemHierarchyAddChildrenLimit
                + ", workItemMoveLimit=" + workItemMoveLimit + ", workItemUpdateLimit=" + workItemUpdateLimit
                + ", activeContextPauseIndexing=" + activeContextPauseIndexing
                + ", secretDetectionTokenRevocationEnabled=" + secretDetectionTokenRevocationEnabled
                + ", secretDetectionTokenRevocationUrl=" + secretDetectionTokenRevocationUrl
                + ", secretDetectionRevocationTokenTypesUrl=" + secretDetectionRevocationTokenTypesUrl
                + ", secretPushProtectionAvailable=" + secretPushProtectionAvailable
                + ", secretDetectionTokenRevocationToken=<redacted>, secretDetectionServiceAuthToken=<redacted>, secretDetectionServiceUrl="
                + secretDetectionServiceUrl + ", fileTemplateProjectId=" + fileTemplateProjectId
                + ", updatingNameDisabledForUsers=" + updatingNameDisabledForUsers
                + ", preventMergeRequestsAuthorApproval=" + preventMergeRequestsAuthorApproval
                + ", preventMergeRequestsCommittersApproval=" + preventMergeRequestsCommittersApproval
                + ", mavenPackageRequestsForwarding=" + mavenPackageRequestsForwarding
                + ", npmPackageRequestsForwarding=" + npmPackageRequestsForwarding + ", pypiPackageRequestsForwarding="
                + pypiPackageRequestsForwarding + ", rubygemsPackageRequestsForwarding="
                + rubygemsPackageRequestsForwarding + ", virtualRegistriesEndpointsApiLimit="
                + virtualRegistriesEndpointsApiLimit + ", auditEventsApiLimit=" + auditEventsApiLimit
                + ", insightsQueryLimit=" + insightsQueryLimit + ", dastConfigurationShowLimit="
                + dastConfigurationShowLimit + ", scannedResourcesArtifactsCountLimit="
                + scannedResourcesArtifactsCountLimit + ", scannedResourcesArtifactsSizeLimitMegabytes="
                + scannedResourcesArtifactsSizeLimitMegabytes + ", scannedResourcesCsvDownloadLimit="
                + scannedResourcesCsvDownloadLimit + ", scannedResourcesPipelinesQueryLimit="
                + scannedResourcesPipelinesQueryLimit + ", previewBillableUserChangeLimit="
                + previewBillableUserChangeLimit + ", orbitQueryLimit=" + orbitQueryLimit
                + ", orbitIndexingStatusLimit=" + orbitIndexingStatusLimit + ", orbitItemCountsLimit="
                + orbitItemCountsLimit + ", orbitRateLimitAllowlistRaw=" + orbitRateLimitAllowlistRaw
                + ", orbitAutoIndexRootNamespace=" + orbitAutoIndexRootNamespace + ", orbitDapEnabledByDefault="
                + orbitDapEnabledByDefault + ", subscriptionUsagePerMinuteLimit=" + subscriptionUsagePerMinuteLimit
                + ", subscriptionUsagePerHourLimit=" + subscriptionUsagePerHourLimit + ", subscriptionUsagePerDayLimit="
                + subscriptionUsagePerDayLimit + ", budgetCapUpdatePerMinuteLimit=" + budgetCapUpdatePerMinuteLimit
                + ", budgetCapUpdatePerHourLimit=" + budgetCapUpdatePerHourLimit + ", budgetCapUpdatePerDayLimit="
                + budgetCapUpdatePerDayLimit + ", subscriptionsPaymentFormPerHourLimit="
                + subscriptionsPaymentFormPerHourLimit + ", subscriptionsValidatePaymentMethodPerHourLimit="
                + subscriptionsValidatePaymentMethodPerHourLimit + ", creditsUsagePerMinuteLimit="
                + creditsUsagePerMinuteLimit + ", creditsUsagePerHourLimit=" + creditsUsagePerHourLimit
                + ", creditsUsagePerDayLimit=" + creditsUsagePerDayLimit + ", trialCreateLimit=" + trialCreateLimit
                + ", handRaiseLeadCreateLimit=" + handRaiseLeadCreateLimit + ", billedUsersScanPerMinuteLimit="
                + billedUsersScanPerMinuteLimit + ", billedUsersScanPerHourLimit=" + billedUsersScanPerHourLimit
                + ", billedUsersScanPerDayLimit=" + billedUsersScanPerDayLimit + ", seatUsageExportLimit="
                + seatUsageExportLimit + ", maintenanceMode=" + maintenanceMode + ", maintenanceModeMessage="
                + maintenanceModeMessage + ", makeProfilePrivate=" + makeProfilePrivate
                + ", serviceAccessTokensExpirationEnforced=" + serviceAccessTokensExpirationEnforced
                + ", receptiveClusterAgentsEnabled=" + receptiveClusterAgentsEnabled
                + ", builtInProjectTemplatesEnabled=" + builtInProjectTemplatesEnabled + ", allowedIntegrations="
                + allowedIntegrations + ", automaticPurchasedStorageAllocation=" + automaticPurchasedStorageAllocation
                + ", checkNamespacePlan=" + checkNamespacePlan + ", geoNodeAllowedIps=" + geoNodeAllowedIps
                + ", geoStatusTimeout=" + geoStatusTimeout + ", globallyAllowedIps=" + globallyAllowedIps
                + ", scanExecutionPoliciesActionLimit=" + scanExecutionPoliciesActionLimit
                + ", scanExecutionPoliciesPerConfigurationLimit=" + scanExecutionPoliciesPerConfigurationLimit
                + ", scanExecutionPoliciesScheduleLimit=" + scanExecutionPoliciesScheduleLimit
                + ", unconfirmedUsersDeleteAfterDays=" + unconfirmedUsersDeleteAfterDays
                + ", vulnerabilityManagementPoliciesPerConfigurationLimit="
                + vulnerabilityManagementPoliciesPerConfigurationLimit + ", denyAllRequestsExceptAllowed="
                + denyAllRequestsExceptAllowed + ", rootMovedPermanentlyRedirection=" + rootMovedPermanentlyRedirection
                + ", errorTrackingEnabled=" + errorTrackingEnabled + ", errorTrackingApiUrl=" + errorTrackingApiUrl
                + ", forcePagesAccessControl=" + forcePagesAccessControl + ", mathRenderingLimitsEnabled="
                + mathRenderingLimitsEnabled + ", organizationClusterAgentAuthorizationEnabled="
                + organizationClusterAgentAuthorizationEnabled
                + ", instanceTokenPrefix=<redacted>, instanceLevelAiBetaFeaturesEnabled="
                + instanceLevelAiBetaFeaturesEnabled + ", markdownUploadLimitMegabytesPerDay="
                + markdownUploadLimitMegabytesPerDay + ", milestoneDestroyLimit=" + milestoneDestroyLimit
                + ", sentryEnabled=" + sentryEnabled + ", sentryDsn=" + sentryDsn + ", sentryClientsideDsn="
                + sentryClientsideDsn + ", sentryEnvironment=" + sentryEnvironment
                + ", sentryClientsideTracesSampleRate=" + sentryClientsideTracesSampleRate
                + ", invitationFlowEnforcement=" + invitationFlowEnforcement + ", deactivationEmailAdditionalText="
                + deactivationEmailAdditionalText + ", glqlDbSecondsPerIpLimit=" + glqlDbSecondsPerIpLimit
                + ", glqlDbSecondsPerQueryLimit=" + glqlDbSecondsPerQueryLimit + ", glqlDbSecondsPerUserLimit="
                + glqlDbSecondsPerUserLimit + ", glqlDuoDbSecondsPerUserLimit=" + glqlDuoDbSecondsPerUserLimit
                + ", crossReferenceChecksLimit=" + crossReferenceChecksLimit + ", trackNamespaceVisitsLimit="
                + trackNamespaceVisitsLimit + ", ipv6RateLimitPrefixLength=" + ipv6RateLimitPrefixLength
                + ", observabilityBackendSslVerificationEnabled=" + observabilityBackendSslVerificationEnabled
                + ", reindexingMinimumIndexSize=" + reindexingMinimumIndexSize + ", reindexingMinimumRelativeBloatSize="
                + reindexingMinimumRelativeBloatSize + ", anonymousSearchesAllowed=" + anonymousSearchesAllowed
                + ", delayUserAccountSelfDeletion=" + delayUserAccountSelfDeletion + ", backgroundOperationsMaxJobs="
                + backgroundOperationsMaxJobs + ", granularTokensEnforcedAfter=<redacted>, deactivateDormantUsers="
                + deactivateDormantUsers + ", deactivateDormantUsersPeriod=" + deactivateDormantUsersPeriod
                + ", mcpServerEnabled=" + mcpServerEnabled + ", dynamicClientRegistrationEnabled="
                + dynamicClientRegistrationEnabled + ", modelPromptCacheEnabled=" + modelPromptCacheEnabled
                + ", productAnalyticsEnabled=" + productAnalyticsEnabled + ", productAnalyticsDataCollectorHost="
                + productAnalyticsDataCollectorHost + ", productAnalyticsConfiguratorConnectionString="
                + productAnalyticsConfiguratorConnectionString + "]";
    }
}
