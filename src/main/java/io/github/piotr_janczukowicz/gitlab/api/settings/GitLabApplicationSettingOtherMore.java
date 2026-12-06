package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabApplicationSettingOtherMore(
        @Nullable String pagesDomainVerifyLimit,
        @Nullable String pagesDeploymentsApiLimit,
        @Nullable String passwordAuthenticationEnabledForWeb,
        @Nullable String passwordAuthenticationEnabledForGit,
        @Nullable String passwordAuthenticationEnabled,
        @Nullable String passwordNumberRequired,
        @Nullable String passwordSymbolRequired,
        @Nullable String passwordUppercaseRequired,
        @Nullable String passwordLowercaseRequired,
        @Nullable String personalAccessTokenPrefix,
        @Nullable String instanceTokenPrefix,
        @Nullable String instanceLevelAiBetaFeaturesEnabled,
        @Nullable String krokiEnabled,
        @Nullable String krokiUrl,

        @Nullable Map<String, Object> krokiFormats,
        @Nullable String krokiDiagramProxyEnabled,
        @Nullable String plantumlEnabled,
        @Nullable String plantumlUrl,
        @Nullable String plantumlDiagramProxyEnabled,
        @Nullable String diagramsnetEnabled,
        @Nullable String diagramsnetUrl,
        @Nullable String pollingIntervalMultiplier,
        @Nullable String prometheusMetricsEnabled,
        @Nullable String recaptchaEnabled,
        @Nullable String recaptchaPrivateKey,
        @Nullable String recaptchaSiteKey,
        @Nullable String loginRecaptchaProtectionEnabled,
        @Nullable String receiveMaxInputSize,
        @Nullable String repositoryChecksEnabled,
        @Nullable String repositorySizeLimit,

        @Nullable Map<String, Object> repositoryStoragesWeighted,
        @Nullable String rememberMeEnabled,
        @Nullable List<String> restrictedVisibilityLevels,
        @Nullable String rsaKeyRestriction,
        @Nullable String sessionExpireDelay,
        @Nullable String sessionExpireFromInit,
        @Nullable String sharedRunnersEnabled,
        @Nullable String sharedRunnersText,
        @Nullable String sharedRunnersMinutes,

        @Nullable Map<String, Object> signInRestrictions,
        @Nullable String signupEnabled,
        @Nullable String silentModeEnabled,
        @Nullable String silentAdminExportsEnabled,
        @Nullable String slackAppEnabled,
        @Nullable String slackAppId,
        @Nullable String slackAppSecret,
        @Nullable String slackAppSigningSecret,
        @Nullable String slackAppVerificationToken,
        @Nullable String sourcegraphEnabled,
        @Nullable String sourcegraphUrl,
        @Nullable String sourcegraphPublicOnly,
        @Nullable String spamCheckEndpointEnabled,
        @Nullable String spamCheckEndpointUrl,
        @Nullable String spamCheckApiKey,
        @Nullable String terminalMaxSessionTime,
        @Nullable String terms,
        @Nullable String terraformStateEncryptionEnabled,
        @Nullable String topLevelGroupCreationEnabled,
        @Nullable String protectedPathsRaw,
        @Nullable String protectedPathsForGetRequestRaw,
        @Nullable String protectedCiVariables,
        @Nullable String protectedBranchWriteLimit,
        @Nullable String timeTrackingLimitToHours,
        @Nullable String twoFactorGracePeriod,
        @Nullable String updateRunnerVersionsEnabled,
        @Nullable String uniqueIpsLimitEnabled,
        @Nullable String uniqueIpsLimitPerUser,
        @Nullable String uniqueIpsLimitTimeWindow,
        @Nullable String usagePingEnabled,
        @Nullable String usagePingGenerationEnabled,
        @Nullable String usagePingFeaturesEnabled,
        @Nullable String useClickhouseForAnalytics,
        @Nullable Boolean useNatsForAuditStreaming,
        @Nullable String versionCheckEnabled,
        @Nullable String diffMaxPatchBytes,
        @Nullable String diffMaxFiles,
        @Nullable String diffMaxLines,
        @Nullable String diffMaxVersions,
        @Nullable String diffMaxCommits,
        @Nullable String commitEmailHostname,
        @Nullable String localMarkdownVersion,
        @Nullable String mailgunSigningKey,
        @Nullable String mailgunEventsEnabled,
        @Nullable String snowplowCollectorHostname,
        @Nullable String snowplowCookieDomain,
        @Nullable String snowplowDatabaseCollectorHostname,
        @Nullable String snowplowEnabled,
        @Nullable String snowplowAppId,
        @Nullable String gitlabProductUsageDataEnabled,
        @Nullable String gitlabDedicatedInstance,
        @Nullable String gitlabEnvironmentToolkitInstance,
        @Nullable String gitlabShellOperationLimit,
        @Nullable String gitlabShellOperationPerActorLimit,
        @Nullable String gitlabProductUsageDataSource,
        @Nullable String pushEventHooksLimit,
        @Nullable String pushEventActivitiesLimit,
        @Nullable String customHttpCloneUrlRoot,
        @Nullable String snippetSizeLimit,
        @Nullable String descriptionAndNoteMaxSize,
        @Nullable String issuesCreateLimit,
        @Nullable String issuesAnalyticsLimit,
        @Nullable String notesCreateLimit,
        @Nullable String notesCreateLimitAllowlistRaw,
        @Nullable String notesUpdateLimit,
        @Nullable String discussionsResolveLimit,
        @Nullable String environmentDeleteRowsLimitPerUser,
        @Nullable String featureFlagUserListWriteBytesLimitPerUser,
        @Nullable String draftNotesCreateLimit,
        @Nullable String markdownUploadLimitMegabytesPerDay,
        @Nullable String membersDeleteLimit,
        @Nullable String milestoneDestroyLimit,
        @Nullable String rawBlobRequestLimit,
        @Nullable String rawBlobRequestLimitUnauthenticated,
        @Nullable String releaseEvidenceCollectionsLimitPerUser,
        @Nullable String releaseWritesLimitPerProject,
        @Nullable String releaseWritesLimitPerUser,
        @Nullable String releaseEvidenceMaxSizeBytes,
        @Nullable String wikiPageMaxContentBytes,
        @Nullable String wikiAsciidocAllowUriIncludes,
        @Nullable String wikiReadRequestLimitUnauthenticated,
        @Nullable String rateLimitingResponseText,
        @Nullable String packageRegistryAllowAnyoneToPullOption,
        @Nullable String packageRegistryCleanupPoliciesWorkerCapacity,
        @Nullable List<Integer> packageMetadataPurlTypes,
        @Nullable String keepLatestArtifact,
        @Nullable String whatsNewVariant,
        @Nullable String resourceAccessTokenNotifyInherited,

        @Nullable Map<String, Object> resourceUsageLimits,
        @Nullable String sentryEnabled,
        @Nullable String sentryDsn,
        @Nullable String sentryClientsideDsn,
        @Nullable String sentryEnvironment,
        @Nullable String sentryClientsideTracesSampleRate,
        @Nullable String sidekiqJobLimiterMode,
        @Nullable String sidekiqJobLimiterCompressionThresholdBytes,
        @Nullable String sidekiqJobLimiterLimitBytes,
        @Nullable String sidekiqTimezoneOverride,
        @Nullable String enableArtifactExternalRedirectWarningPage,
        @Nullable String enableLanguageServerRestrictions,
        @Nullable String enableMemberPromotionManagement,
        @Nullable String searchRateLimit,
        @Nullable String searchRateLimitUnauthenticated,
        @Nullable String searchRateLimitAllowlistRaw,
        @Nullable String invitationFlowEnforcement,
        @Nullable String canCreateGroup,
        @Nullable String canCreateOrganization,
        @Nullable String bulkImportConcurrentPipelineBatchLimit,
        @Nullable String bulkImportEnabled,
        @Nullable String bulkImportMaxDownloadFileSize,
        @Nullable String relationExportBatchSize) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code passwordAuthenticationEnabledForWeb}, {@code passwordAuthenticationEnabledForGit},
     *     {@code passwordNumberRequired}, {@code passwordSymbolRequired}, {@code passwordUppercaseRequired},
     *     {@code passwordLowercaseRequired}, {@code personalAccessTokenPrefix}, {@code instanceTokenPrefix},
     *     {@code recaptchaPrivateKey}, {@code slackAppSecret}, {@code slackAppSigningSecret},
     *     {@code slackAppVerificationToken}, {@code spamCheckApiKey}, {@code mailgunSigningKey},
     *     {@code resourceAccessTokenNotifyInherited} redacted
     */
    @Override
    public String toString() {
        return "GitLabApplicationSettingOtherMore[pagesDomainVerifyLimit=" + pagesDomainVerifyLimit
                + ", pagesDeploymentsApiLimit=" + pagesDeploymentsApiLimit
                + ", passwordAuthenticationEnabledForWeb=<redacted>, passwordAuthenticationEnabledForGit=<redacted>, passwordAuthenticationEnabled="
                + passwordAuthenticationEnabled
                + ", passwordNumberRequired=<redacted>, passwordSymbolRequired=<redacted>, passwordUppercaseRequired=<redacted>, passwordLowercaseRequired=<redacted>, personalAccessTokenPrefix=<redacted>, instanceTokenPrefix=<redacted>, instanceLevelAiBetaFeaturesEnabled="
                + instanceLevelAiBetaFeaturesEnabled + ", krokiEnabled=" + krokiEnabled + ", krokiUrl=" + krokiUrl
                + ", krokiFormats=" + krokiFormats + ", krokiDiagramProxyEnabled=" + krokiDiagramProxyEnabled
                + ", plantumlEnabled=" + plantumlEnabled + ", plantumlUrl=" + plantumlUrl
                + ", plantumlDiagramProxyEnabled=" + plantumlDiagramProxyEnabled + ", diagramsnetEnabled="
                + diagramsnetEnabled + ", diagramsnetUrl=" + diagramsnetUrl + ", pollingIntervalMultiplier="
                + pollingIntervalMultiplier + ", prometheusMetricsEnabled=" + prometheusMetricsEnabled
                + ", recaptchaEnabled=" + recaptchaEnabled + ", recaptchaPrivateKey=<redacted>, recaptchaSiteKey="
                + recaptchaSiteKey + ", loginRecaptchaProtectionEnabled=" + loginRecaptchaProtectionEnabled
                + ", receiveMaxInputSize=" + receiveMaxInputSize + ", repositoryChecksEnabled="
                + repositoryChecksEnabled + ", repositorySizeLimit=" + repositorySizeLimit
                + ", repositoryStoragesWeighted=" + repositoryStoragesWeighted + ", rememberMeEnabled="
                + rememberMeEnabled + ", restrictedVisibilityLevels=" + restrictedVisibilityLevels
                + ", rsaKeyRestriction=" + rsaKeyRestriction + ", sessionExpireDelay=" + sessionExpireDelay
                + ", sessionExpireFromInit=" + sessionExpireFromInit + ", sharedRunnersEnabled=" + sharedRunnersEnabled
                + ", sharedRunnersText=" + sharedRunnersText + ", sharedRunnersMinutes=" + sharedRunnersMinutes
                + ", signInRestrictions=" + signInRestrictions + ", signupEnabled=" + signupEnabled
                + ", silentModeEnabled=" + silentModeEnabled + ", silentAdminExportsEnabled="
                + silentAdminExportsEnabled + ", slackAppEnabled=" + slackAppEnabled + ", slackAppId=" + slackAppId
                + ", slackAppSecret=<redacted>, slackAppSigningSecret=<redacted>, slackAppVerificationToken=<redacted>, sourcegraphEnabled="
                + sourcegraphEnabled + ", sourcegraphUrl=" + sourcegraphUrl + ", sourcegraphPublicOnly="
                + sourcegraphPublicOnly + ", spamCheckEndpointEnabled=" + spamCheckEndpointEnabled
                + ", spamCheckEndpointUrl=" + spamCheckEndpointUrl
                + ", spamCheckApiKey=<redacted>, terminalMaxSessionTime=" + terminalMaxSessionTime + ", terms=" + terms
                + ", terraformStateEncryptionEnabled=" + terraformStateEncryptionEnabled
                + ", topLevelGroupCreationEnabled=" + topLevelGroupCreationEnabled + ", protectedPathsRaw="
                + protectedPathsRaw + ", protectedPathsForGetRequestRaw=" + protectedPathsForGetRequestRaw
                + ", protectedCiVariables=" + protectedCiVariables + ", protectedBranchWriteLimit="
                + protectedBranchWriteLimit + ", timeTrackingLimitToHours=" + timeTrackingLimitToHours
                + ", twoFactorGracePeriod=" + twoFactorGracePeriod + ", updateRunnerVersionsEnabled="
                + updateRunnerVersionsEnabled + ", uniqueIpsLimitEnabled=" + uniqueIpsLimitEnabled
                + ", uniqueIpsLimitPerUser=" + uniqueIpsLimitPerUser + ", uniqueIpsLimitTimeWindow="
                + uniqueIpsLimitTimeWindow + ", usagePingEnabled=" + usagePingEnabled + ", usagePingGenerationEnabled="
                + usagePingGenerationEnabled + ", usagePingFeaturesEnabled=" + usagePingFeaturesEnabled
                + ", useClickhouseForAnalytics=" + useClickhouseForAnalytics + ", useNatsForAuditStreaming="
                + useNatsForAuditStreaming + ", versionCheckEnabled=" + versionCheckEnabled + ", diffMaxPatchBytes="
                + diffMaxPatchBytes + ", diffMaxFiles=" + diffMaxFiles + ", diffMaxLines=" + diffMaxLines
                + ", diffMaxVersions=" + diffMaxVersions + ", diffMaxCommits=" + diffMaxCommits
                + ", commitEmailHostname=" + commitEmailHostname + ", localMarkdownVersion=" + localMarkdownVersion
                + ", mailgunSigningKey=<redacted>, mailgunEventsEnabled=" + mailgunEventsEnabled
                + ", snowplowCollectorHostname=" + snowplowCollectorHostname + ", snowplowCookieDomain="
                + snowplowCookieDomain + ", snowplowDatabaseCollectorHostname=" + snowplowDatabaseCollectorHostname
                + ", snowplowEnabled=" + snowplowEnabled + ", snowplowAppId=" + snowplowAppId
                + ", gitlabProductUsageDataEnabled=" + gitlabProductUsageDataEnabled + ", gitlabDedicatedInstance="
                + gitlabDedicatedInstance + ", gitlabEnvironmentToolkitInstance=" + gitlabEnvironmentToolkitInstance
                + ", gitlabShellOperationLimit=" + gitlabShellOperationLimit + ", gitlabShellOperationPerActorLimit="
                + gitlabShellOperationPerActorLimit + ", gitlabProductUsageDataSource=" + gitlabProductUsageDataSource
                + ", pushEventHooksLimit=" + pushEventHooksLimit + ", pushEventActivitiesLimit="
                + pushEventActivitiesLimit + ", customHttpCloneUrlRoot=" + customHttpCloneUrlRoot
                + ", snippetSizeLimit=" + snippetSizeLimit + ", descriptionAndNoteMaxSize=" + descriptionAndNoteMaxSize
                + ", issuesCreateLimit=" + issuesCreateLimit + ", issuesAnalyticsLimit=" + issuesAnalyticsLimit
                + ", notesCreateLimit=" + notesCreateLimit + ", notesCreateLimitAllowlistRaw="
                + notesCreateLimitAllowlistRaw + ", notesUpdateLimit=" + notesUpdateLimit + ", discussionsResolveLimit="
                + discussionsResolveLimit + ", environmentDeleteRowsLimitPerUser=" + environmentDeleteRowsLimitPerUser
                + ", featureFlagUserListWriteBytesLimitPerUser=" + featureFlagUserListWriteBytesLimitPerUser
                + ", draftNotesCreateLimit=" + draftNotesCreateLimit + ", markdownUploadLimitMegabytesPerDay="
                + markdownUploadLimitMegabytesPerDay + ", membersDeleteLimit=" + membersDeleteLimit
                + ", milestoneDestroyLimit=" + milestoneDestroyLimit + ", rawBlobRequestLimit=" + rawBlobRequestLimit
                + ", rawBlobRequestLimitUnauthenticated=" + rawBlobRequestLimitUnauthenticated
                + ", releaseEvidenceCollectionsLimitPerUser=" + releaseEvidenceCollectionsLimitPerUser
                + ", releaseWritesLimitPerProject=" + releaseWritesLimitPerProject + ", releaseWritesLimitPerUser="
                + releaseWritesLimitPerUser + ", releaseEvidenceMaxSizeBytes=" + releaseEvidenceMaxSizeBytes
                + ", wikiPageMaxContentBytes=" + wikiPageMaxContentBytes + ", wikiAsciidocAllowUriIncludes="
                + wikiAsciidocAllowUriIncludes + ", wikiReadRequestLimitUnauthenticated="
                + wikiReadRequestLimitUnauthenticated + ", rateLimitingResponseText=" + rateLimitingResponseText
                + ", packageRegistryAllowAnyoneToPullOption=" + packageRegistryAllowAnyoneToPullOption
                + ", packageRegistryCleanupPoliciesWorkerCapacity=" + packageRegistryCleanupPoliciesWorkerCapacity
                + ", packageMetadataPurlTypes=" + packageMetadataPurlTypes + ", keepLatestArtifact="
                + keepLatestArtifact + ", whatsNewVariant=" + whatsNewVariant
                + ", resourceAccessTokenNotifyInherited=<redacted>, resourceUsageLimits=" + resourceUsageLimits
                + ", sentryEnabled=" + sentryEnabled + ", sentryDsn=" + sentryDsn + ", sentryClientsideDsn="
                + sentryClientsideDsn + ", sentryEnvironment=" + sentryEnvironment
                + ", sentryClientsideTracesSampleRate=" + sentryClientsideTracesSampleRate + ", sidekiqJobLimiterMode="
                + sidekiqJobLimiterMode + ", sidekiqJobLimiterCompressionThresholdBytes="
                + sidekiqJobLimiterCompressionThresholdBytes + ", sidekiqJobLimiterLimitBytes="
                + sidekiqJobLimiterLimitBytes + ", sidekiqTimezoneOverride=" + sidekiqTimezoneOverride
                + ", enableArtifactExternalRedirectWarningPage=" + enableArtifactExternalRedirectWarningPage
                + ", enableLanguageServerRestrictions=" + enableLanguageServerRestrictions
                + ", enableMemberPromotionManagement=" + enableMemberPromotionManagement + ", searchRateLimit="
                + searchRateLimit + ", searchRateLimitUnauthenticated=" + searchRateLimitUnauthenticated
                + ", searchRateLimitAllowlistRaw=" + searchRateLimitAllowlistRaw + ", invitationFlowEnforcement="
                + invitationFlowEnforcement + ", canCreateGroup=" + canCreateGroup + ", canCreateOrganization="
                + canCreateOrganization + ", bulkImportConcurrentPipelineBatchLimit="
                + bulkImportConcurrentPipelineBatchLimit + ", bulkImportEnabled=" + bulkImportEnabled
                + ", bulkImportMaxDownloadFileSize=" + bulkImportMaxDownloadFileSize + ", relationExportBatchSize="
                + relationExportBatchSize + "]";
    }
}
