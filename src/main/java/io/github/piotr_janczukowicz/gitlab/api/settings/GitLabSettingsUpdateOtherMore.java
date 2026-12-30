package io.github.piotr_janczukowicz.gitlab.api.settings;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireAtLeast;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.util.ListUtils;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSettingsUpdateOtherMore(
        @Nullable Integer localMarkdownVersion,
        @Nullable Boolean mailgunEventsEnabled,
        @Nullable String mailgunSigningKey,
        @Nullable Boolean snowplowEnabled,
        @Nullable String snowplowCollectorHostname,
        @Nullable String snowplowCookieDomain,
        @Nullable String snowplowAppId,
        @Nullable String snowplowDatabaseCollectorHostname,
        @Nullable Integer issuesCreateLimit,
        @Nullable Integer issuesAnalyticsLimit,
        @Nullable Integer rawBlobRequestLimit,
        @Nullable Integer rawBlobRequestLimitUnauthenticated,
        @Nullable Integer releaseEvidenceCollectionsLimitPerUser,
        @Nullable Integer releaseWritesLimitPerProject,
        @Nullable Integer releaseWritesLimitPerUser,
        @Nullable Long releaseEvidenceMaxSizeBytes,
        @Nullable Long wikiPageMaxContentBytes,
        @Nullable Boolean wikiAsciidocAllowUriIncludes,
        @Nullable Integer wikiReadRequestLimitUnauthenticated,
        @Nullable Long descriptionAndNoteMaxSize,
        @Nullable GitLabSettingsUpdateWhatsNewVariant whatsNewVariant,
        @Nullable Boolean flocEnabled,
        @Nullable Boolean showMigrateFromJenkinsBanner,
        @Nullable Boolean enableArtifactExternalRedirectWarningPage,
        @Nullable Boolean enableLanguageServerRestrictions,
        @Nullable String enableMemberPromotionManagement,
        @Nullable String jiraConnectApplicationKey,
        @Nullable Boolean jiraConnectPublicKeyStorageEnabled,
        @Nullable String jiraConnectProxyUrl,
        @Nullable List<String> jiraConnectDomainAllowlist,
        @Nullable String jiraConnectDomainAllowlistRaw,
        @Nullable String jiraForgeAppId,
        @Nullable String jiraConnectAdditionalAudienceUrl,
        @Nullable Integer bulkImportConcurrentPipelineBatchLimit,
        @Nullable Boolean bulkImportEnabled,
        @Deprecated @Nullable Integer bulkImportMaxDownloadFile,
        @Nullable Long bulkImportMaxDownloadFileSize,
        @Nullable Integer concurrentRelationBatchExportLimit,
        @Nullable Integer concurrentGithubImportJobsLimit,
        @Nullable Integer concurrentBitbucketImportJobsLimit,
        @Nullable Integer concurrentBitbucketServerImportJobsLimit,
        @Nullable Integer concurrentPullRequestImportJobsLimit,
        @Nullable Integer concurrentRelationExportLimit,
        @Nullable Integer autocompleteUsersLimit,
        @Nullable Integer autocompleteUsersUnauthenticatedLimit,
        @Nullable Integer gitPushPipelineLimit,
        @Nullable Integer gitPushPerProjectLimit,
        @Nullable Integer gitTwoFactorSessionExpiry,
        @Nullable List<String> gitRateLimitUsersAllowlist,
        @Nullable List<Long> gitRateLimitUsersAlertlist,
        @Nullable Boolean securityPolicyGlobalGroupApproversEnabled,
        @Nullable String securityTxtContent,
        @Nullable Integer securityScanStaleAfterDays,
        @Nullable Integer securityApprovalPoliciesLimit,
        @Nullable Integer securityMrReportCacheLifetimeMinutes,
        @Nullable Boolean slackAppEnabled,
        @Nullable String slackAppId,
        @Nullable String slackAppSecret,
        @Nullable String slackAppSigningSecret,
        @Nullable String slackAppVerificationToken,
        @Nullable Integer namespaceAggregationScheduleLeaseDurationInSeconds,
        @Nullable Integer downstreamPipelineTriggerLimitPerProjectUserSha,
        @Nullable Integer jobRetryLimitPerUserProject,
        @Nullable Integer jobPlayLimitPerUserProject,
        @Nullable Integer jobEraseLimitPerUserProject,
        @Nullable Integer jobCancelLimitPerUserProject,
        @Nullable Integer aiActionApiRateLimit,
        @Nullable String aiAuditEventsStreamingEnabled,
        @Nullable Integer codeSuggestionsApiRateLimit,
        @Nullable List<GitLabSettingsUpdateCodeDropdownCustomClient> codeDropdownCustomClients,

        @Nullable Map<String, Object> resourceUsageLimits,
        @Nullable String resourceAccessTokenNotifyInherited,
        @Nullable GitLabSettingsUpdateVscodeExtensionMarketplace vscodeExtensionMarketplace,
        @Nullable String vscodeExtensionMarketplaceEnabled,
        @Nullable String vscodeExtensionMarketplaceExtensionHostDomain,
        @Nullable String vscodeExtensionMarketplaceSingleOriginFallbackEnabled,
        @Nullable String minimumLanguageServerVersion,
        @Nullable Integer minimumPasswordLength,
        @Nullable Boolean terraformStateEncryptionEnabled,
        @Nullable GitLabSettingsUpdateLoggingFieldSchemaVersion loggingFieldSchemaVersion,
        @Nullable OptionalNull<GitLabSettingsUpdateLoggingFieldDualEmitTarget> loggingFieldDualEmitTarget,
        @Nullable GitLabSettingsUpdateRsaKeyRestriction rsaKeyRestriction,
        @Nullable GitLabSettingsUpdateDsaKeyRestriction dsaKeyRestriction,
        @Nullable GitLabSettingsUpdateEcdsaKeyRestriction ecdsaKeyRestriction,
        @Nullable GitLabSettingsUpdateEcdsaSkKeyRestriction ecdsaSkKeyRestriction,
        @Nullable GitLabSettingsUpdateEd25519KeyRestriction ed25519KeyRestriction,
        @Nullable GitLabSettingsUpdateEd25519SkKeyRestriction ed25519SkKeyRestriction,
        @Nullable String archiveBuildsInHumanReadable,
        @Nullable Integer asciidocMaxIncludes,
        @Nullable Boolean authorizedKeysEnabled,
        @Nullable Boolean autoAcceptAwardedAchievements,
        @Nullable String autoDevopsDomain,
        @Nullable Boolean autoDevopsEnabled,
        @Nullable Boolean autoBanUserOnExcessiveProjectsDownload,
        @Nullable Boolean autoDuoCodeReviewEnabled,
        @Nullable String autoDuoCodeReviewOnPushEnabled,
        @Nullable Boolean blockJwtForReclaimedPaths,
        @Nullable Boolean canCreateGroup,
        @Nullable String canCreateOrganization,
        @Nullable String commitEmailHostname,
        @Nullable Integer createOrganizationApiLimit,
        @Nullable String customHttpCloneUrlRoot,
        @Nullable Boolean deleteInactiveProjects,
        @Nullable Boolean deleteUnconfirmedUsers,
        @Nullable String deleteMergedBranchesLimit,
        @Nullable Integer deletionAdjournedPeriod,
        @Nullable Integer diffMaxCommits,
        @Nullable Integer diffMaxFiles,
        @Nullable Integer diffMaxLines,
        @Nullable Long diffMaxPatchBytes,
        @Nullable Integer diffMaxVersions,
        @Nullable Boolean dnsRebindingProtectionEnabled,
        @Nullable Boolean enforceTerms,
        @Nullable Boolean enforceNamespaceStorageLimit,
        @Nullable Boolean enforcePiplCompliance,
        @Nullable String enforceCiInboundJobTokenScopeEnabled,
        @Nullable String enforceEmailSubaddressRestrictions,
        @Nullable String enforceGranularTokens,
        @Nullable Integer failedLoginAttemptsUnlockPeriodInMinutes,
        @Nullable Integer featureFlagUserListWriteBytesLimitPerUser,
        @Nullable Integer firstDayOfWeek,
        @Nullable Integer githubGistsImportLimit,
        @Nullable Boolean gitlabDedicatedInstance,
        @Nullable Boolean gitlabEnvironmentToolkitInstance,
        @Nullable Boolean gitlabProductUsageDataEnabled,
        @Nullable Integer gitlabShellOperationLimit,
        @Nullable Integer gitlabShellOperationPerActorLimit,
        @Nullable Integer groupsApiLimit,
        @Nullable Boolean hashedStorageEnabled,
        @Nullable Integer helmMaxPackagesCount,
        @Nullable Boolean hideThirdPartyOffers,
        @Nullable Integer inactiveProjectsDeleteAfterMonths,
        @Nullable Integer inactiveProjectsMinSizeMb,
        @Nullable Integer inactiveProjectsSendWarningEmailAfterMonths,
        @Nullable Integer inactiveResourceAccessTokensDeleteAfterDays,
        @Nullable Boolean includeOptionalMetricsInServicePing,
        @Nullable Integer issuableCsvImportLimit,
        @Nullable Boolean keepLatestArtifact,
        @Nullable Integer labelDeleteLimit,
        @Nullable Integer membersDeleteLimit,
        @Nullable Boolean mirrorAvailable,
        @Nullable Integer mirrorCapacityThreshold,
        @Nullable Integer mirrorMaxCapacity,
        @Nullable Integer mirrorMaxDelay,
        @Nullable Integer mlExperimentTrackingRunRetentionDays,
        @Nullable Boolean notifyOnUnknownSignIn,
        @Nullable Boolean nugetSkipMetadataUrlValidation,
        @Nullable Boolean offlineTransferExportsEnabled,
        @Nullable Boolean offlineTransferImportsEnabled,
        @Nullable Boolean packageRegistryAllowAnyoneToPullOption) {
    public GitLabSettingsUpdateOtherMore {
        jiraConnectDomainAllowlist = ListUtils.copy(jiraConnectDomainAllowlist);
        gitRateLimitUsersAllowlist =
                ListUtils.copy(requireSizeAtMost(gitRateLimitUsersAllowlist, 100, "gitRateLimitUsersAllowlist"));
        gitRateLimitUsersAlertlist =
                ListUtils.copy(requireSizeAtMost(gitRateLimitUsersAlertlist, 100, "gitRateLimitUsersAlertlist"));
        requireAtLeast(aiActionApiRateLimit, 1, "aiActionApiRateLimit");
        codeDropdownCustomClients = ListUtils.copy(codeDropdownCustomClients);
        resourceUsageLimits = MapUtils.deepCopy(resourceUsageLimits);
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code mailgunSigningKey}, {@code slackAppSecret}, {@code slackAppSigningSecret},
     *     {@code slackAppVerificationToken}, {@code resourceAccessTokenNotifyInherited}, {@code enforceGranularTokens}
     *     redacted
     */
    @Override
    public String toString() {
        return "GitLabSettingsUpdateOtherMore[localMarkdownVersion=" + localMarkdownVersion + ", mailgunEventsEnabled="
                + mailgunEventsEnabled + ", mailgunSigningKey=<redacted>, snowplowEnabled=" + snowplowEnabled
                + ", snowplowCollectorHostname=" + snowplowCollectorHostname + ", snowplowCookieDomain="
                + snowplowCookieDomain + ", snowplowAppId=" + snowplowAppId + ", snowplowDatabaseCollectorHostname="
                + snowplowDatabaseCollectorHostname + ", issuesCreateLimit=" + issuesCreateLimit
                + ", issuesAnalyticsLimit=" + issuesAnalyticsLimit + ", rawBlobRequestLimit=" + rawBlobRequestLimit
                + ", rawBlobRequestLimitUnauthenticated=" + rawBlobRequestLimitUnauthenticated
                + ", releaseEvidenceCollectionsLimitPerUser=" + releaseEvidenceCollectionsLimitPerUser
                + ", releaseWritesLimitPerProject=" + releaseWritesLimitPerProject + ", releaseWritesLimitPerUser="
                + releaseWritesLimitPerUser + ", releaseEvidenceMaxSizeBytes=" + releaseEvidenceMaxSizeBytes
                + ", wikiPageMaxContentBytes=" + wikiPageMaxContentBytes + ", wikiAsciidocAllowUriIncludes="
                + wikiAsciidocAllowUriIncludes + ", wikiReadRequestLimitUnauthenticated="
                + wikiReadRequestLimitUnauthenticated + ", descriptionAndNoteMaxSize=" + descriptionAndNoteMaxSize
                + ", whatsNewVariant=" + whatsNewVariant + ", flocEnabled=" + flocEnabled
                + ", showMigrateFromJenkinsBanner=" + showMigrateFromJenkinsBanner
                + ", enableArtifactExternalRedirectWarningPage=" + enableArtifactExternalRedirectWarningPage
                + ", enableLanguageServerRestrictions=" + enableLanguageServerRestrictions
                + ", enableMemberPromotionManagement=" + enableMemberPromotionManagement
                + ", jiraConnectApplicationKey=" + jiraConnectApplicationKey + ", jiraConnectPublicKeyStorageEnabled="
                + jiraConnectPublicKeyStorageEnabled + ", jiraConnectProxyUrl=" + jiraConnectProxyUrl
                + ", jiraConnectDomainAllowlist=" + jiraConnectDomainAllowlist + ", jiraConnectDomainAllowlistRaw="
                + jiraConnectDomainAllowlistRaw + ", jiraForgeAppId=" + jiraForgeAppId
                + ", jiraConnectAdditionalAudienceUrl=" + jiraConnectAdditionalAudienceUrl
                + ", bulkImportConcurrentPipelineBatchLimit=" + bulkImportConcurrentPipelineBatchLimit
                + ", bulkImportEnabled=" + bulkImportEnabled + ", bulkImportMaxDownloadFile="
                + bulkImportMaxDownloadFile + ", bulkImportMaxDownloadFileSize=" + bulkImportMaxDownloadFileSize
                + ", concurrentRelationBatchExportLimit=" + concurrentRelationBatchExportLimit
                + ", concurrentGithubImportJobsLimit=" + concurrentGithubImportJobsLimit
                + ", concurrentBitbucketImportJobsLimit=" + concurrentBitbucketImportJobsLimit
                + ", concurrentBitbucketServerImportJobsLimit=" + concurrentBitbucketServerImportJobsLimit
                + ", concurrentPullRequestImportJobsLimit=" + concurrentPullRequestImportJobsLimit
                + ", concurrentRelationExportLimit=" + concurrentRelationExportLimit + ", autocompleteUsersLimit="
                + autocompleteUsersLimit + ", autocompleteUsersUnauthenticatedLimit="
                + autocompleteUsersUnauthenticatedLimit + ", gitPushPipelineLimit=" + gitPushPipelineLimit
                + ", gitPushPerProjectLimit=" + gitPushPerProjectLimit + ", gitTwoFactorSessionExpiry="
                + gitTwoFactorSessionExpiry + ", gitRateLimitUsersAllowlist=" + gitRateLimitUsersAllowlist
                + ", gitRateLimitUsersAlertlist=" + gitRateLimitUsersAlertlist
                + ", securityPolicyGlobalGroupApproversEnabled=" + securityPolicyGlobalGroupApproversEnabled
                + ", securityTxtContent=" + securityTxtContent + ", securityScanStaleAfterDays="
                + securityScanStaleAfterDays + ", securityApprovalPoliciesLimit=" + securityApprovalPoliciesLimit
                + ", securityMrReportCacheLifetimeMinutes=" + securityMrReportCacheLifetimeMinutes
                + ", slackAppEnabled=" + slackAppEnabled + ", slackAppId=" + slackAppId
                + ", slackAppSecret=<redacted>, slackAppSigningSecret=<redacted>, slackAppVerificationToken=<redacted>, namespaceAggregationScheduleLeaseDurationInSeconds="
                + namespaceAggregationScheduleLeaseDurationInSeconds
                + ", downstreamPipelineTriggerLimitPerProjectUserSha=" + downstreamPipelineTriggerLimitPerProjectUserSha
                + ", jobRetryLimitPerUserProject=" + jobRetryLimitPerUserProject + ", jobPlayLimitPerUserProject="
                + jobPlayLimitPerUserProject + ", jobEraseLimitPerUserProject=" + jobEraseLimitPerUserProject
                + ", jobCancelLimitPerUserProject=" + jobCancelLimitPerUserProject + ", aiActionApiRateLimit="
                + aiActionApiRateLimit + ", aiAuditEventsStreamingEnabled=" + aiAuditEventsStreamingEnabled
                + ", codeSuggestionsApiRateLimit=" + codeSuggestionsApiRateLimit + ", codeDropdownCustomClients="
                + codeDropdownCustomClients + ", resourceUsageLimits=" + resourceUsageLimits
                + ", resourceAccessTokenNotifyInherited=<redacted>, vscodeExtensionMarketplace="
                + vscodeExtensionMarketplace + ", vscodeExtensionMarketplaceEnabled="
                + vscodeExtensionMarketplaceEnabled + ", vscodeExtensionMarketplaceExtensionHostDomain="
                + vscodeExtensionMarketplaceExtensionHostDomain
                + ", vscodeExtensionMarketplaceSingleOriginFallbackEnabled="
                + vscodeExtensionMarketplaceSingleOriginFallbackEnabled + ", minimumLanguageServerVersion="
                + minimumLanguageServerVersion + ", minimumPasswordLength=" + minimumPasswordLength
                + ", terraformStateEncryptionEnabled=" + terraformStateEncryptionEnabled
                + ", loggingFieldSchemaVersion=" + loggingFieldSchemaVersion + ", loggingFieldDualEmitTarget="
                + loggingFieldDualEmitTarget + ", rsaKeyRestriction=" + rsaKeyRestriction + ", dsaKeyRestriction="
                + dsaKeyRestriction + ", ecdsaKeyRestriction=" + ecdsaKeyRestriction + ", ecdsaSkKeyRestriction="
                + ecdsaSkKeyRestriction + ", ed25519KeyRestriction=" + ed25519KeyRestriction
                + ", ed25519SkKeyRestriction=" + ed25519SkKeyRestriction + ", archiveBuildsInHumanReadable="
                + archiveBuildsInHumanReadable + ", asciidocMaxIncludes=" + asciidocMaxIncludes
                + ", authorizedKeysEnabled=" + authorizedKeysEnabled + ", autoAcceptAwardedAchievements="
                + autoAcceptAwardedAchievements + ", autoDevopsDomain=" + autoDevopsDomain + ", autoDevopsEnabled="
                + autoDevopsEnabled + ", autoBanUserOnExcessiveProjectsDownload="
                + autoBanUserOnExcessiveProjectsDownload + ", autoDuoCodeReviewEnabled=" + autoDuoCodeReviewEnabled
                + ", autoDuoCodeReviewOnPushEnabled=" + autoDuoCodeReviewOnPushEnabled + ", blockJwtForReclaimedPaths="
                + blockJwtForReclaimedPaths + ", canCreateGroup=" + canCreateGroup + ", canCreateOrganization="
                + canCreateOrganization + ", commitEmailHostname=" + commitEmailHostname
                + ", createOrganizationApiLimit=" + createOrganizationApiLimit + ", customHttpCloneUrlRoot="
                + customHttpCloneUrlRoot + ", deleteInactiveProjects=" + deleteInactiveProjects
                + ", deleteUnconfirmedUsers=" + deleteUnconfirmedUsers + ", deleteMergedBranchesLimit="
                + deleteMergedBranchesLimit + ", deletionAdjournedPeriod=" + deletionAdjournedPeriod
                + ", diffMaxCommits=" + diffMaxCommits + ", diffMaxFiles=" + diffMaxFiles + ", diffMaxLines="
                + diffMaxLines + ", diffMaxPatchBytes=" + diffMaxPatchBytes + ", diffMaxVersions=" + diffMaxVersions
                + ", dnsRebindingProtectionEnabled=" + dnsRebindingProtectionEnabled + ", enforceTerms=" + enforceTerms
                + ", enforceNamespaceStorageLimit=" + enforceNamespaceStorageLimit + ", enforcePiplCompliance="
                + enforcePiplCompliance + ", enforceCiInboundJobTokenScopeEnabled="
                + enforceCiInboundJobTokenScopeEnabled + ", enforceEmailSubaddressRestrictions="
                + enforceEmailSubaddressRestrictions
                + ", enforceGranularTokens=<redacted>, failedLoginAttemptsUnlockPeriodInMinutes="
                + failedLoginAttemptsUnlockPeriodInMinutes + ", featureFlagUserListWriteBytesLimitPerUser="
                + featureFlagUserListWriteBytesLimitPerUser + ", firstDayOfWeek=" + firstDayOfWeek
                + ", githubGistsImportLimit=" + githubGistsImportLimit + ", gitlabDedicatedInstance="
                + gitlabDedicatedInstance + ", gitlabEnvironmentToolkitInstance=" + gitlabEnvironmentToolkitInstance
                + ", gitlabProductUsageDataEnabled=" + gitlabProductUsageDataEnabled + ", gitlabShellOperationLimit="
                + gitlabShellOperationLimit + ", gitlabShellOperationPerActorLimit=" + gitlabShellOperationPerActorLimit
                + ", groupsApiLimit=" + groupsApiLimit + ", hashedStorageEnabled=" + hashedStorageEnabled
                + ", helmMaxPackagesCount=" + helmMaxPackagesCount + ", hideThirdPartyOffers=" + hideThirdPartyOffers
                + ", inactiveProjectsDeleteAfterMonths=" + inactiveProjectsDeleteAfterMonths
                + ", inactiveProjectsMinSizeMb=" + inactiveProjectsMinSizeMb
                + ", inactiveProjectsSendWarningEmailAfterMonths=" + inactiveProjectsSendWarningEmailAfterMonths
                + ", inactiveResourceAccessTokensDeleteAfterDays=" + inactiveResourceAccessTokensDeleteAfterDays
                + ", includeOptionalMetricsInServicePing=" + includeOptionalMetricsInServicePing
                + ", issuableCsvImportLimit=" + issuableCsvImportLimit + ", keepLatestArtifact=" + keepLatestArtifact
                + ", labelDeleteLimit=" + labelDeleteLimit + ", membersDeleteLimit=" + membersDeleteLimit
                + ", mirrorAvailable=" + mirrorAvailable + ", mirrorCapacityThreshold=" + mirrorCapacityThreshold
                + ", mirrorMaxCapacity=" + mirrorMaxCapacity + ", mirrorMaxDelay=" + mirrorMaxDelay
                + ", mlExperimentTrackingRunRetentionDays=" + mlExperimentTrackingRunRetentionDays
                + ", notifyOnUnknownSignIn=" + notifyOnUnknownSignIn + ", nugetSkipMetadataUrlValidation="
                + nugetSkipMetadataUrlValidation + ", offlineTransferExportsEnabled=" + offlineTransferExportsEnabled
                + ", offlineTransferImportsEnabled=" + offlineTransferImportsEnabled
                + ", packageRegistryAllowAnyoneToPullOption=" + packageRegistryAllowAnyoneToPullOption + "]";
    }
}
