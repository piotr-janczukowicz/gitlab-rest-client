package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabApplicationSettingOtherFurther(
        @Nullable String offlineTransferExportsEnabled,
        @Nullable String offlineTransferImportsEnabled,
        @Nullable List<String> validRunnerRegistrars,
        @Nullable String deactivationEmailAdditionalText,
        @Nullable String projectsApiRateLimitUnauthenticated,
        @Nullable String projectsApiLimit,
        @Nullable String glqlDbSecondsPerIpLimit,
        @Nullable String glqlDbSecondsPerQueryLimit,
        @Nullable String glqlDbSecondsPerUserLimit,
        @Nullable String glqlDuoDbSecondsPerUserLimit,
        @Nullable String groupsApiLimit,
        @Nullable String issuableCsvImportLimit,
        @Nullable String labelDeleteLimit,
        @Nullable String createOrganizationApiLimit,
        @Nullable String crossReferenceChecksLimit,
        @Nullable String tagsCreateLimit,
        @Nullable String todosListApiLimit,
        @Nullable String systemHooksCreateLimit,
        @Nullable String webHookEventResendLimit,
        @Nullable String webHookTestLimit,
        @Nullable String graphqlParticipantFieldsRequestLimit,
        @Nullable String workItemHierarchyAddChildrenLimit,
        @Nullable String workItemMoveLimit,
        @Nullable String workItemUpdateLimit,
        @Nullable String trackNamespaceVisitsLimit,
        @Nullable String githubGistsImportLimit,
        @Nullable String ipv6RateLimitPrefixLength,
        @Nullable String gitPushPerProjectLimit,
        @Nullable String gitPushPipelineLimit,
        @Nullable String gitTwoFactorSessionExpiry,
        @Nullable List<String> gitRateLimitUsersAllowlist,
        @Nullable List<Integer> gitRateLimitUsersAlertlist,
        @Nullable String namespaceAggregationScheduleLeaseDurationInSeconds,
        @Nullable String securityTxtContent,
        @Nullable String securityPolicyGlobalGroupApproversEnabled,
        @Nullable String securityApprovalPoliciesLimit,
        @Nullable String securityMrReportCacheLifetimeMinutes,
        @Nullable String securityScanStaleAfterDays,
        @Nullable String downstreamPipelineTriggerLimitPerProjectUserSha,
        @Nullable String jobRetryLimitPerUserProject,
        @Nullable String jobPlayLimitPerUserProject,
        @Nullable String jobEraseLimitPerUserProject,
        @Nullable String jobCancelLimitPerUserProject,
        @Nullable String asciidocMaxIncludes,
        @Nullable String aiActionApiRateLimit,
        @Nullable Boolean aiAuditEventsStreamingEnabled,
        @Nullable String observabilityBackendSslVerificationEnabled,
        @Nullable String showMigrateFromJenkinsBanner,

        @Nullable Map<String, Object> vscodeExtensionMarketplace,
        @Nullable String vscodeExtensionMarketplaceEnabled,
        @Nullable String vscodeExtensionMarketplaceExtensionHostDomain,
        @Nullable String vscodeExtensionMarketplaceSingleOriginFallbackEnabled,
        @Nullable String reindexingMinimumIndexSize,
        @Nullable String reindexingMinimumRelativeBloatSize,
        @Nullable String anonymousSearchesAllowed,
        @Nullable String delayUserAccountSelfDeletion,
        @Nullable String backgroundOperationsMaxJobs,
        @Nullable String pgAshSamplingEnabled,
        @Nullable String pgAshSampleIntervalSeconds,
        @Nullable String granularTokensEnforcedAfter,
        @Nullable Integer loggingFieldSchemaVersion,
        @Nullable Integer loggingFieldDualEmitTarget,
        @Nullable String deactivateDormantUsers,
        @Nullable String deactivateDormantUsersPeriod,
        @Nullable String nugetSkipMetadataUrlValidation,
        @Nullable String helmMaxPackagesCount,
        @Nullable String mcpServerEnabled,
        @Nullable String dynamicClientRegistrationEnabled,
        @Nullable String activeContextPauseIndexing,
        @Nullable List<String> allowedIntegrations,
        @Nullable String automaticPurchasedStorageAllocation,
        @Nullable String checkNamespacePlan,
        @Nullable String geoNodeAllowedIps,
        @Nullable String geoStatusTimeout,
        @Nullable String modelPromptCacheEnabled,
        @Nullable String receptiveClusterAgentsEnabled,
        @Nullable String secretDetectionTokenRevocationEnabled,
        @Nullable String secretDetectionTokenRevocationUrl,
        @Nullable String secretDetectionTokenRevocationToken,
        @Nullable String secretDetectionRevocationTokenTypesUrl,
        @Nullable String secretDetectionServiceAuthToken,
        @Nullable String secretDetectionServiceUrl,
        @Nullable String secretPushProtectionAvailable,
        @Nullable String productAnalyticsEnabled,
        @Nullable String productAnalyticsDataCollectorHost,
        @Nullable String productAnalyticsConfiguratorConnectionString,
        @Nullable String cubeApiBaseUrl,
        @Nullable String cubeApiKey,
        @Nullable String toolApprovalForSessionEnabled,
        @Nullable String toolApprovalForSessionAvailability,
        @Nullable String foundationalAgentsDefaultEnabled,

        @Nullable List<Map<String, Object>> foundationalAgentsStatuses,
        @Nullable String orbitAutoIndexRootNamespace,
        @Nullable String orbitDapEnabledByDefault,
        @Nullable String orbitQueryLimit,
        @Nullable String orbitIndexingStatusLimit,
        @Nullable String orbitItemCountsLimit,
        @Nullable String orbitRateLimitAllowlistRaw,
        @Nullable String epicMoveListLimit,
        @Nullable String previewBillableUserChangeLimit,
        @Nullable String insightsQueryLimit,
        @Nullable String dastConfigurationShowLimit,
        @Nullable String scannedResourcesArtifactsCountLimit,
        @Nullable String scannedResourcesArtifactsSizeLimitMegabytes,
        @Nullable String scannedResourcesCsvDownloadLimit,
        @Nullable String scannedResourcesPipelinesQueryLimit,
        @Nullable String subscriptionUsagePerMinuteLimit,
        @Nullable String subscriptionUsagePerHourLimit,
        @Nullable String subscriptionUsagePerDayLimit,
        @Nullable String budgetCapUpdatePerMinuteLimit,
        @Nullable String budgetCapUpdatePerHourLimit,
        @Nullable String budgetCapUpdatePerDayLimit,
        @Nullable String subscriptionsPaymentFormPerHourLimit,
        @Nullable String subscriptionsValidatePaymentMethodPerHourLimit,
        @Nullable String creditsUsagePerMinuteLimit,
        @Nullable String creditsUsagePerHourLimit,
        @Nullable String creditsUsagePerDayLimit,
        @Nullable String trialCreateLimit,
        @Nullable String handRaiseLeadCreateLimit,
        @Nullable String billedUsersScanPerMinuteLimit,
        @Nullable String billedUsersScanPerHourLimit,
        @Nullable String billedUsersScanPerDayLimit,
        @Nullable String seatUsageExportLimit,
        @Nullable String scanExecutionPoliciesActionLimit,
        @Nullable String scanExecutionPoliciesScheduleLimit,
        @Nullable String scanExecutionPoliciesPerConfigurationLimit,
        @Nullable String vulnerabilityManagementPoliciesPerConfigurationLimit,
        @Nullable String policyStoreExperimentEnabled,
        @Nullable String fetchObservabilityAlertsFromCloud,
        @Nullable String elasticMigrationWorkerEnabled,
        @Nullable String displayGitlabCreditsUserData,
        @Nullable String vacProjectIdsRaw,
        @Nullable String signinEnabled,
        @Nullable String preventMergeRequestsAuthorApproval,
        @Nullable String preventMergeRequestsCommittersApproval,
        @Nullable String fileTemplateProjectId,
        @Nullable String updatingNameDisabledForUsers,
        @Nullable String mavenPackageRequestsForwarding,
        @Nullable String npmPackageRequestsForwarding,
        @Nullable String virtualRegistriesEndpointsApiLimit,
        @Nullable String auditEventsApiLimit,
        @Nullable String preReceiveSecretDetectionEnabled,
        @Nullable String pypiPackageRequestsForwarding,
        @Nullable String rubygemsPackageRequestsForwarding,
        @Nullable String maintenanceMode,
        @Nullable String maintenanceModeMessage,
        @Nullable String serviceAccessTokensExpirationEnforced,
        @Nullable String unconfirmedUsersDeleteAfterDays,
        @Nullable String makeProfilePrivate,
        @Nullable Boolean builtInProjectTemplatesEnabled) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code granularTokensEnforcedAfter}, {@code secretDetectionTokenRevocationToken},
     *     {@code secretDetectionServiceAuthToken}, {@code secretPushProtectionAvailable}, {@code cubeApiKey},
     *     {@code serviceAccessTokensExpirationEnforced} redacted
     */
    @Override
    public String toString() {
        return "GitLabApplicationSettingOtherFurther[offlineTransferExportsEnabled=" + offlineTransferExportsEnabled
                + ", offlineTransferImportsEnabled=" + offlineTransferImportsEnabled + ", validRunnerRegistrars="
                + validRunnerRegistrars + ", deactivationEmailAdditionalText=" + deactivationEmailAdditionalText
                + ", projectsApiRateLimitUnauthenticated=" + projectsApiRateLimitUnauthenticated + ", projectsApiLimit="
                + projectsApiLimit + ", glqlDbSecondsPerIpLimit=" + glqlDbSecondsPerIpLimit
                + ", glqlDbSecondsPerQueryLimit=" + glqlDbSecondsPerQueryLimit + ", glqlDbSecondsPerUserLimit="
                + glqlDbSecondsPerUserLimit + ", glqlDuoDbSecondsPerUserLimit=" + glqlDuoDbSecondsPerUserLimit
                + ", groupsApiLimit=" + groupsApiLimit + ", issuableCsvImportLimit=" + issuableCsvImportLimit
                + ", labelDeleteLimit=" + labelDeleteLimit + ", createOrganizationApiLimit="
                + createOrganizationApiLimit + ", crossReferenceChecksLimit=" + crossReferenceChecksLimit
                + ", tagsCreateLimit=" + tagsCreateLimit + ", todosListApiLimit=" + todosListApiLimit
                + ", systemHooksCreateLimit=" + systemHooksCreateLimit + ", webHookEventResendLimit="
                + webHookEventResendLimit + ", webHookTestLimit=" + webHookTestLimit
                + ", graphqlParticipantFieldsRequestLimit=" + graphqlParticipantFieldsRequestLimit
                + ", workItemHierarchyAddChildrenLimit=" + workItemHierarchyAddChildrenLimit + ", workItemMoveLimit="
                + workItemMoveLimit + ", workItemUpdateLimit=" + workItemUpdateLimit + ", trackNamespaceVisitsLimit="
                + trackNamespaceVisitsLimit + ", githubGistsImportLimit=" + githubGistsImportLimit
                + ", ipv6RateLimitPrefixLength=" + ipv6RateLimitPrefixLength + ", gitPushPerProjectLimit="
                + gitPushPerProjectLimit + ", gitPushPipelineLimit=" + gitPushPipelineLimit
                + ", gitTwoFactorSessionExpiry=" + gitTwoFactorSessionExpiry + ", gitRateLimitUsersAllowlist="
                + gitRateLimitUsersAllowlist + ", gitRateLimitUsersAlertlist=" + gitRateLimitUsersAlertlist
                + ", namespaceAggregationScheduleLeaseDurationInSeconds="
                + namespaceAggregationScheduleLeaseDurationInSeconds + ", securityTxtContent=" + securityTxtContent
                + ", securityPolicyGlobalGroupApproversEnabled=" + securityPolicyGlobalGroupApproversEnabled
                + ", securityApprovalPoliciesLimit=" + securityApprovalPoliciesLimit
                + ", securityMrReportCacheLifetimeMinutes=" + securityMrReportCacheLifetimeMinutes
                + ", securityScanStaleAfterDays=" + securityScanStaleAfterDays
                + ", downstreamPipelineTriggerLimitPerProjectUserSha=" + downstreamPipelineTriggerLimitPerProjectUserSha
                + ", jobRetryLimitPerUserProject=" + jobRetryLimitPerUserProject + ", jobPlayLimitPerUserProject="
                + jobPlayLimitPerUserProject + ", jobEraseLimitPerUserProject=" + jobEraseLimitPerUserProject
                + ", jobCancelLimitPerUserProject=" + jobCancelLimitPerUserProject + ", asciidocMaxIncludes="
                + asciidocMaxIncludes + ", aiActionApiRateLimit=" + aiActionApiRateLimit
                + ", aiAuditEventsStreamingEnabled=" + aiAuditEventsStreamingEnabled
                + ", observabilityBackendSslVerificationEnabled=" + observabilityBackendSslVerificationEnabled
                + ", showMigrateFromJenkinsBanner=" + showMigrateFromJenkinsBanner + ", vscodeExtensionMarketplace="
                + vscodeExtensionMarketplace + ", vscodeExtensionMarketplaceEnabled="
                + vscodeExtensionMarketplaceEnabled + ", vscodeExtensionMarketplaceExtensionHostDomain="
                + vscodeExtensionMarketplaceExtensionHostDomain
                + ", vscodeExtensionMarketplaceSingleOriginFallbackEnabled="
                + vscodeExtensionMarketplaceSingleOriginFallbackEnabled + ", reindexingMinimumIndexSize="
                + reindexingMinimumIndexSize + ", reindexingMinimumRelativeBloatSize="
                + reindexingMinimumRelativeBloatSize + ", anonymousSearchesAllowed=" + anonymousSearchesAllowed
                + ", delayUserAccountSelfDeletion=" + delayUserAccountSelfDeletion + ", backgroundOperationsMaxJobs="
                + backgroundOperationsMaxJobs + ", pgAshSamplingEnabled=" + pgAshSamplingEnabled
                + ", pgAshSampleIntervalSeconds=" + pgAshSampleIntervalSeconds
                + ", granularTokensEnforcedAfter=<redacted>, loggingFieldSchemaVersion=" + loggingFieldSchemaVersion
                + ", loggingFieldDualEmitTarget=" + loggingFieldDualEmitTarget + ", deactivateDormantUsers="
                + deactivateDormantUsers + ", deactivateDormantUsersPeriod=" + deactivateDormantUsersPeriod
                + ", nugetSkipMetadataUrlValidation=" + nugetSkipMetadataUrlValidation + ", helmMaxPackagesCount="
                + helmMaxPackagesCount + ", mcpServerEnabled=" + mcpServerEnabled
                + ", dynamicClientRegistrationEnabled=" + dynamicClientRegistrationEnabled
                + ", activeContextPauseIndexing=" + activeContextPauseIndexing + ", allowedIntegrations="
                + allowedIntegrations + ", automaticPurchasedStorageAllocation=" + automaticPurchasedStorageAllocation
                + ", checkNamespacePlan=" + checkNamespacePlan + ", geoNodeAllowedIps=" + geoNodeAllowedIps
                + ", geoStatusTimeout=" + geoStatusTimeout + ", modelPromptCacheEnabled=" + modelPromptCacheEnabled
                + ", receptiveClusterAgentsEnabled=" + receptiveClusterAgentsEnabled
                + ", secretDetectionTokenRevocationEnabled=" + secretDetectionTokenRevocationEnabled
                + ", secretDetectionTokenRevocationUrl=" + secretDetectionTokenRevocationUrl
                + ", secretDetectionTokenRevocationToken=<redacted>, secretDetectionRevocationTokenTypesUrl="
                + secretDetectionRevocationTokenTypesUrl
                + ", secretDetectionServiceAuthToken=<redacted>, secretDetectionServiceUrl=" + secretDetectionServiceUrl
                + ", secretPushProtectionAvailable=<redacted>, productAnalyticsEnabled=" + productAnalyticsEnabled
                + ", productAnalyticsDataCollectorHost=" + productAnalyticsDataCollectorHost
                + ", productAnalyticsConfiguratorConnectionString=" + productAnalyticsConfiguratorConnectionString
                + ", cubeApiBaseUrl=" + cubeApiBaseUrl + ", cubeApiKey=<redacted>, toolApprovalForSessionEnabled="
                + toolApprovalForSessionEnabled + ", toolApprovalForSessionAvailability="
                + toolApprovalForSessionAvailability + ", foundationalAgentsDefaultEnabled="
                + foundationalAgentsDefaultEnabled + ", foundationalAgentsStatuses=" + foundationalAgentsStatuses
                + ", orbitAutoIndexRootNamespace=" + orbitAutoIndexRootNamespace + ", orbitDapEnabledByDefault="
                + orbitDapEnabledByDefault + ", orbitQueryLimit=" + orbitQueryLimit + ", orbitIndexingStatusLimit="
                + orbitIndexingStatusLimit + ", orbitItemCountsLimit=" + orbitItemCountsLimit
                + ", orbitRateLimitAllowlistRaw=" + orbitRateLimitAllowlistRaw + ", epicMoveListLimit="
                + epicMoveListLimit + ", previewBillableUserChangeLimit=" + previewBillableUserChangeLimit
                + ", insightsQueryLimit=" + insightsQueryLimit + ", dastConfigurationShowLimit="
                + dastConfigurationShowLimit + ", scannedResourcesArtifactsCountLimit="
                + scannedResourcesArtifactsCountLimit + ", scannedResourcesArtifactsSizeLimitMegabytes="
                + scannedResourcesArtifactsSizeLimitMegabytes + ", scannedResourcesCsvDownloadLimit="
                + scannedResourcesCsvDownloadLimit + ", scannedResourcesPipelinesQueryLimit="
                + scannedResourcesPipelinesQueryLimit + ", subscriptionUsagePerMinuteLimit="
                + subscriptionUsagePerMinuteLimit + ", subscriptionUsagePerHourLimit=" + subscriptionUsagePerHourLimit
                + ", subscriptionUsagePerDayLimit=" + subscriptionUsagePerDayLimit + ", budgetCapUpdatePerMinuteLimit="
                + budgetCapUpdatePerMinuteLimit + ", budgetCapUpdatePerHourLimit=" + budgetCapUpdatePerHourLimit
                + ", budgetCapUpdatePerDayLimit=" + budgetCapUpdatePerDayLimit
                + ", subscriptionsPaymentFormPerHourLimit=" + subscriptionsPaymentFormPerHourLimit
                + ", subscriptionsValidatePaymentMethodPerHourLimit=" + subscriptionsValidatePaymentMethodPerHourLimit
                + ", creditsUsagePerMinuteLimit=" + creditsUsagePerMinuteLimit + ", creditsUsagePerHourLimit="
                + creditsUsagePerHourLimit + ", creditsUsagePerDayLimit=" + creditsUsagePerDayLimit
                + ", trialCreateLimit=" + trialCreateLimit + ", handRaiseLeadCreateLimit=" + handRaiseLeadCreateLimit
                + ", billedUsersScanPerMinuteLimit=" + billedUsersScanPerMinuteLimit + ", billedUsersScanPerHourLimit="
                + billedUsersScanPerHourLimit + ", billedUsersScanPerDayLimit=" + billedUsersScanPerDayLimit
                + ", seatUsageExportLimit=" + seatUsageExportLimit + ", scanExecutionPoliciesActionLimit="
                + scanExecutionPoliciesActionLimit + ", scanExecutionPoliciesScheduleLimit="
                + scanExecutionPoliciesScheduleLimit + ", scanExecutionPoliciesPerConfigurationLimit="
                + scanExecutionPoliciesPerConfigurationLimit + ", vulnerabilityManagementPoliciesPerConfigurationLimit="
                + vulnerabilityManagementPoliciesPerConfigurationLimit + ", policyStoreExperimentEnabled="
                + policyStoreExperimentEnabled + ", fetchObservabilityAlertsFromCloud="
                + fetchObservabilityAlertsFromCloud + ", elasticMigrationWorkerEnabled=" + elasticMigrationWorkerEnabled
                + ", displayGitlabCreditsUserData=" + displayGitlabCreditsUserData + ", vacProjectIdsRaw="
                + vacProjectIdsRaw + ", signinEnabled=" + signinEnabled + ", preventMergeRequestsAuthorApproval="
                + preventMergeRequestsAuthorApproval + ", preventMergeRequestsCommittersApproval="
                + preventMergeRequestsCommittersApproval + ", fileTemplateProjectId=" + fileTemplateProjectId
                + ", updatingNameDisabledForUsers=" + updatingNameDisabledForUsers + ", mavenPackageRequestsForwarding="
                + mavenPackageRequestsForwarding + ", npmPackageRequestsForwarding=" + npmPackageRequestsForwarding
                + ", virtualRegistriesEndpointsApiLimit=" + virtualRegistriesEndpointsApiLimit
                + ", auditEventsApiLimit=" + auditEventsApiLimit + ", preReceiveSecretDetectionEnabled="
                + preReceiveSecretDetectionEnabled + ", pypiPackageRequestsForwarding=" + pypiPackageRequestsForwarding
                + ", rubygemsPackageRequestsForwarding=" + rubygemsPackageRequestsForwarding + ", maintenanceMode="
                + maintenanceMode + ", maintenanceModeMessage=" + maintenanceModeMessage
                + ", serviceAccessTokensExpirationEnforced=<redacted>, unconfirmedUsersDeleteAfterDays="
                + unconfirmedUsersDeleteAfterDays + ", makeProfilePrivate=" + makeProfilePrivate
                + ", builtInProjectTemplatesEnabled=" + builtInProjectTemplatesEnabled + "]";
    }
}
