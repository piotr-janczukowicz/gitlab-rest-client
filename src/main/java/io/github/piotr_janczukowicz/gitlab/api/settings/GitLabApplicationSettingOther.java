package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabApplicationSettingOther(
        @Nullable String id,
        @Nullable String performanceBarAllowedGroupId,
        @Nullable String abuseNotificationEmail,
        @Nullable String adminMode,
        @Nullable String afterSignOutPath,
        @Nullable String afterSignUpText,
        @Nullable String akismetApiKey,
        @Nullable String akismetEnabled,
        @Nullable String dnsRebindingProtectionEnabled,
        @Nullable String archiveBuildsInHumanReadable,
        @Nullable String assetProxyEnabled,
        @Nullable String assetProxyUrl,
        @Nullable List<String> assetProxyAllowlist,
        @Nullable List<String> assetProxyWhitelist,
        @Nullable String staticObjectsExternalStorageAuthToken,
        @Nullable String staticObjectsExternalStorageUrl,
        @Nullable String authnDataRetentionCleanupEnabled,
        @Nullable String authorizedKeysEnabled,
        @Nullable String autoDevopsEnabled,
        @Nullable String autoDevopsDomain,
        @Nullable String autoAcceptAwardedAchievements,
        @Nullable String autoBanUserOnExcessiveProjectsDownload,
        @Nullable String autoDuoCodeReviewEnabled,
        @Nullable String autocompleteUsersLimit,
        @Nullable String autocompleteUsersUnauthenticatedLimit,

        @Nullable List<Map<String, Object>> codeDropdownCustomClients,
        @Nullable String codeSuggestionsApiRateLimit,
        @Nullable String concurrentGithubImportJobsLimit,
        @Nullable String concurrentBitbucketImportJobsLimit,
        @Nullable String concurrentBitbucketServerImportJobsLimit,
        @Nullable String concurrentPullRequestImportJobsLimit,
        @Nullable String concurrentRelationBatchExportLimit,
        @Nullable String concurrentRelationExportLimit,
        @Nullable String importJobsConcurrencyLimit,
        @Nullable List<String> importSources,
        @Nullable String oauthAccessTokenExpiresIn,
        @Nullable String decompressArchiveFileTimeout,
        @Nullable String deleteInactiveProjects,
        @Nullable String deleteMergedBranchesLimit,
        @Nullable String deleteUnconfirmedUsers,
        @Nullable String deletionAdjournedPeriod,
        @Nullable String denyAllRequestsExceptAllowed,

        @Nullable Map<String, Object> dependencyManagementSettings,
        @Nullable String dependencyFirewallPoliciesPerConfigurationLimit,
        @Nullable String dependencyScanningSbomScanApiUploadLimit,
        @Nullable String dependencyScanningSbomScanApiDownloadLimit,
        @Nullable String disableAdminOauthScopes,
        @Nullable String disableFeedToken,
        @Nullable String disablePasswordAuthenticationForUsersWithSsoIdentities,
        @Nullable String disableOverridingApproversPerMergeRequest,
        @Nullable String disablePersonalAccessTokens,
        @Nullable String blockJwtForReclaimedPaths,
        @Nullable String rootMovedPermanentlyRedirection,
        @Nullable List<String> disabledOauthSignInSources,
        @Nullable String disabledDirectCodeSuggestions,
        @Nullable List<String> domainDenylist,
        @Nullable String domainDenylistEnabled,
        @Nullable String domainDenylistRaw,
        @Nullable List<String> domainAllowlist,
        @Nullable String domainAllowlistRaw,
        @Nullable String outboundLocalRequestsAllowlistRaw,
        @Nullable List<String> outboundLocalRequestsWhitelist,
        @Nullable String dsaKeyRestriction,
        @Nullable String ecdsaKeyRestriction,
        @Nullable String ecdsaSkKeyRestriction,
        @Nullable String ed25519KeyRestriction,
        @Nullable String ed25519SkKeyRestriction,
        @Nullable String eksIntegrationEnabled,
        @Nullable String eksAccountId,
        @Nullable String eksAccessKeyId,
        @Nullable String emailAuthorInBody,
        @Nullable String emailConfirmationSetting,
        @Nullable String emailOtpEnabled,
        @Nullable String emailRestrictionsEnabled,
        @Nullable String emailRestrictions,
        @Nullable String emailAdditionalText,
        @Nullable String enabledGitAccessProtocol,
        @Nullable String enabledExpandedLogging,
        @Nullable String enforceCiInboundJobTokenScopeEnabled,
        @Nullable String enforceEmailSubaddressRestrictions,
        @Nullable String enforceTerms,
        @Nullable String enforceGranularTokens,
        @Nullable String enforceNamespaceStorageLimit,
        @Nullable String enforcePiplCompliance,
        @Nullable String requireEmailVerificationOnAccountLocked,
        @Nullable String requireShaForMerge,
        @Nullable String requireAdminApprovalAfterUserSignup,
        @Nullable String requireAdminTwoFactorAuthentication,
        @Nullable String requireTwoFactorAuthentication,
        @Nullable String requirePersonalAccessTokenExpiry,
        @Nullable String errorTrackingEnabled,
        @Nullable String errorTrackingApiUrl,
        @Nullable String failedLoginAttemptsUnlockPeriodInMinutes,
        @Nullable String firstDayOfWeek,
        @Nullable String flocEnabled,
        @Nullable String forcePagesAccessControl,
        @Nullable String gitalyTimeoutDefault,
        @Nullable String gitalyTimeoutMedium,
        @Nullable String gitalyTimeoutFast,
        @Nullable String gitpodEnabled,
        @Nullable String gitpodUrl,
        @Nullable String grafanaEnabled,
        @Nullable String grafanaUrl,
        @Nullable String gravatarEnabled,
        @Nullable String hashedStorageEnabled,
        @Nullable String helpPageHideCommercialContent,
        @Nullable String helpPageSupportUrl,
        @Nullable String helpPageDocumentationBaseUrl,
        @Nullable String helpPageText,
        @Nullable String hideThirdPartyOffers,
        @Nullable String homePageUrl,
        @Nullable String housekeepingEnabled,
        @Nullable String housekeepingFullRepackPeriod,
        @Nullable String housekeepingGcPeriod,
        @Nullable String housekeepingIncrementalRepackPeriod,
        @Nullable String housekeepingOptimizeRepositoryPeriod,
        @Deprecated @Nullable Boolean housekeepingBitmapsEnabled,
        @Nullable String htmlEmailsEnabled,
        @Nullable String iframeRenderingEnabled,
        @Nullable List<String> iframeRenderingAllowlist,
        @Nullable String iframeRenderingAllowlistRaw,
        @Nullable String inactiveResourceAccessTokensDeleteAfterDays,
        @Nullable String inactiveProjectsDeleteAfterMonths,
        @Nullable String inactiveProjectsMinSizeMb,
        @Nullable String inactiveProjectsSendWarningEmailAfterMonths,
        @Nullable String includeOptionalMetricsInServicePing,
        @Nullable String invisibleCaptchaEnabled,
        @Nullable String jiraConnectApplicationKey,
        @Nullable String jiraConnectPublicKeyStorageEnabled,
        @Nullable String jiraConnectProxyUrl,
        @Nullable String jiraConnectAdditionalAudienceUrl,
        @Nullable List<String> jiraConnectDomainAllowlist,
        @Nullable String jiraConnectDomainAllowlistRaw,
        @Nullable String jiraForgeAppId,
        @Nullable String mathRenderingLimitsEnabled,
        @Nullable String metricsMethodCallThreshold,
        @Nullable String minimumPasswordLength,
        @Nullable String minimumLanguageServerVersion,
        @Nullable String mirrorAvailable,
        @Nullable String mirrorMaxCapacity,
        @Nullable String mirrorMaxDelay,
        @Nullable String mirrorCapacityThreshold,
        @Nullable String mlExperimentTrackingRunRetentionDays,
        @Nullable String notifyOnUnknownSignIn,
        @Nullable String o11yProvisionerUrl,
        @Nullable String organizationClusterAgentAuthorizationEnabled,
        @Nullable String pagesDomainVerificationEnabled,
        @Nullable String pagesUniqueDomainDefaultEnabled,
        @Nullable String pagesExtraDeploymentsDefaultExpirySeconds,
        @Nullable String pagesDomainCreateLimit) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code akismetApiKey}, {@code staticObjectsExternalStorageAuthToken},
     *     {@code oauthAccessTokenExpiresIn}, {@code disableFeedToken},
     *     {@code disablePasswordAuthenticationForUsersWithSsoIdentities}, {@code disablePersonalAccessTokens},
     *     {@code enforceGranularTokens}, {@code requirePersonalAccessTokenExpiry},
     *     {@code inactiveResourceAccessTokensDeleteAfterDays}, {@code minimumPasswordLength} redacted
     */
    @Override
    public String toString() {
        return "GitLabApplicationSettingOther[id=" + id + ", performanceBarAllowedGroupId="
                + performanceBarAllowedGroupId + ", abuseNotificationEmail=" + abuseNotificationEmail + ", adminMode="
                + adminMode + ", afterSignOutPath=" + afterSignOutPath + ", afterSignUpText=" + afterSignUpText
                + ", akismetApiKey=<redacted>, akismetEnabled=" + akismetEnabled + ", dnsRebindingProtectionEnabled="
                + dnsRebindingProtectionEnabled + ", archiveBuildsInHumanReadable=" + archiveBuildsInHumanReadable
                + ", assetProxyEnabled=" + assetProxyEnabled + ", assetProxyUrl=" + assetProxyUrl
                + ", assetProxyAllowlist=" + assetProxyAllowlist + ", assetProxyWhitelist=" + assetProxyWhitelist
                + ", staticObjectsExternalStorageAuthToken=<redacted>, staticObjectsExternalStorageUrl="
                + staticObjectsExternalStorageUrl + ", authnDataRetentionCleanupEnabled="
                + authnDataRetentionCleanupEnabled + ", authorizedKeysEnabled=" + authorizedKeysEnabled
                + ", autoDevopsEnabled=" + autoDevopsEnabled + ", autoDevopsDomain=" + autoDevopsDomain
                + ", autoAcceptAwardedAchievements=" + autoAcceptAwardedAchievements
                + ", autoBanUserOnExcessiveProjectsDownload=" + autoBanUserOnExcessiveProjectsDownload
                + ", autoDuoCodeReviewEnabled=" + autoDuoCodeReviewEnabled + ", autocompleteUsersLimit="
                + autocompleteUsersLimit + ", autocompleteUsersUnauthenticatedLimit="
                + autocompleteUsersUnauthenticatedLimit + ", codeDropdownCustomClients=" + codeDropdownCustomClients
                + ", codeSuggestionsApiRateLimit=" + codeSuggestionsApiRateLimit + ", concurrentGithubImportJobsLimit="
                + concurrentGithubImportJobsLimit + ", concurrentBitbucketImportJobsLimit="
                + concurrentBitbucketImportJobsLimit + ", concurrentBitbucketServerImportJobsLimit="
                + concurrentBitbucketServerImportJobsLimit + ", concurrentPullRequestImportJobsLimit="
                + concurrentPullRequestImportJobsLimit + ", concurrentRelationBatchExportLimit="
                + concurrentRelationBatchExportLimit + ", concurrentRelationExportLimit="
                + concurrentRelationExportLimit + ", importJobsConcurrencyLimit=" + importJobsConcurrencyLimit
                + ", importSources=" + importSources
                + ", oauthAccessTokenExpiresIn=<redacted>, decompressArchiveFileTimeout=" + decompressArchiveFileTimeout
                + ", deleteInactiveProjects=" + deleteInactiveProjects + ", deleteMergedBranchesLimit="
                + deleteMergedBranchesLimit + ", deleteUnconfirmedUsers=" + deleteUnconfirmedUsers
                + ", deletionAdjournedPeriod=" + deletionAdjournedPeriod + ", denyAllRequestsExceptAllowed="
                + denyAllRequestsExceptAllowed + ", dependencyManagementSettings=" + dependencyManagementSettings
                + ", dependencyFirewallPoliciesPerConfigurationLimit=" + dependencyFirewallPoliciesPerConfigurationLimit
                + ", dependencyScanningSbomScanApiUploadLimit=" + dependencyScanningSbomScanApiUploadLimit
                + ", dependencyScanningSbomScanApiDownloadLimit=" + dependencyScanningSbomScanApiDownloadLimit
                + ", disableAdminOauthScopes=" + disableAdminOauthScopes
                + ", disableFeedToken=<redacted>, disablePasswordAuthenticationForUsersWithSsoIdentities=<redacted>, disableOverridingApproversPerMergeRequest="
                + disableOverridingApproversPerMergeRequest
                + ", disablePersonalAccessTokens=<redacted>, blockJwtForReclaimedPaths=" + blockJwtForReclaimedPaths
                + ", rootMovedPermanentlyRedirection=" + rootMovedPermanentlyRedirection
                + ", disabledOauthSignInSources=" + disabledOauthSignInSources + ", disabledDirectCodeSuggestions="
                + disabledDirectCodeSuggestions + ", domainDenylist=" + domainDenylist + ", domainDenylistEnabled="
                + domainDenylistEnabled + ", domainDenylistRaw=" + domainDenylistRaw + ", domainAllowlist="
                + domainAllowlist + ", domainAllowlistRaw=" + domainAllowlistRaw
                + ", outboundLocalRequestsAllowlistRaw=" + outboundLocalRequestsAllowlistRaw
                + ", outboundLocalRequestsWhitelist=" + outboundLocalRequestsWhitelist + ", dsaKeyRestriction="
                + dsaKeyRestriction + ", ecdsaKeyRestriction=" + ecdsaKeyRestriction + ", ecdsaSkKeyRestriction="
                + ecdsaSkKeyRestriction + ", ed25519KeyRestriction=" + ed25519KeyRestriction
                + ", ed25519SkKeyRestriction=" + ed25519SkKeyRestriction + ", eksIntegrationEnabled="
                + eksIntegrationEnabled + ", eksAccountId=" + eksAccountId + ", eksAccessKeyId=" + eksAccessKeyId
                + ", emailAuthorInBody=" + emailAuthorInBody + ", emailConfirmationSetting=" + emailConfirmationSetting
                + ", emailOtpEnabled=" + emailOtpEnabled + ", emailRestrictionsEnabled=" + emailRestrictionsEnabled
                + ", emailRestrictions=" + emailRestrictions + ", emailAdditionalText=" + emailAdditionalText
                + ", enabledGitAccessProtocol=" + enabledGitAccessProtocol + ", enabledExpandedLogging="
                + enabledExpandedLogging + ", enforceCiInboundJobTokenScopeEnabled="
                + enforceCiInboundJobTokenScopeEnabled + ", enforceEmailSubaddressRestrictions="
                + enforceEmailSubaddressRestrictions + ", enforceTerms=" + enforceTerms
                + ", enforceGranularTokens=<redacted>, enforceNamespaceStorageLimit=" + enforceNamespaceStorageLimit
                + ", enforcePiplCompliance=" + enforcePiplCompliance + ", requireEmailVerificationOnAccountLocked="
                + requireEmailVerificationOnAccountLocked + ", requireShaForMerge=" + requireShaForMerge
                + ", requireAdminApprovalAfterUserSignup=" + requireAdminApprovalAfterUserSignup
                + ", requireAdminTwoFactorAuthentication=" + requireAdminTwoFactorAuthentication
                + ", requireTwoFactorAuthentication=" + requireTwoFactorAuthentication
                + ", requirePersonalAccessTokenExpiry=<redacted>, errorTrackingEnabled=" + errorTrackingEnabled
                + ", errorTrackingApiUrl=" + errorTrackingApiUrl + ", failedLoginAttemptsUnlockPeriodInMinutes="
                + failedLoginAttemptsUnlockPeriodInMinutes + ", firstDayOfWeek=" + firstDayOfWeek + ", flocEnabled="
                + flocEnabled + ", forcePagesAccessControl=" + forcePagesAccessControl + ", gitalyTimeoutDefault="
                + gitalyTimeoutDefault + ", gitalyTimeoutMedium=" + gitalyTimeoutMedium + ", gitalyTimeoutFast="
                + gitalyTimeoutFast + ", gitpodEnabled=" + gitpodEnabled + ", gitpodUrl=" + gitpodUrl
                + ", grafanaEnabled=" + grafanaEnabled + ", grafanaUrl=" + grafanaUrl + ", gravatarEnabled="
                + gravatarEnabled + ", hashedStorageEnabled=" + hashedStorageEnabled
                + ", helpPageHideCommercialContent=" + helpPageHideCommercialContent + ", helpPageSupportUrl="
                + helpPageSupportUrl + ", helpPageDocumentationBaseUrl=" + helpPageDocumentationBaseUrl
                + ", helpPageText=" + helpPageText + ", hideThirdPartyOffers=" + hideThirdPartyOffers + ", homePageUrl="
                + homePageUrl + ", housekeepingEnabled=" + housekeepingEnabled + ", housekeepingFullRepackPeriod="
                + housekeepingFullRepackPeriod + ", housekeepingGcPeriod=" + housekeepingGcPeriod
                + ", housekeepingIncrementalRepackPeriod=" + housekeepingIncrementalRepackPeriod
                + ", housekeepingOptimizeRepositoryPeriod=" + housekeepingOptimizeRepositoryPeriod
                + ", housekeepingBitmapsEnabled=" + housekeepingBitmapsEnabled + ", htmlEmailsEnabled="
                + htmlEmailsEnabled + ", iframeRenderingEnabled=" + iframeRenderingEnabled
                + ", iframeRenderingAllowlist=" + iframeRenderingAllowlist + ", iframeRenderingAllowlistRaw="
                + iframeRenderingAllowlistRaw
                + ", inactiveResourceAccessTokensDeleteAfterDays=<redacted>, inactiveProjectsDeleteAfterMonths="
                + inactiveProjectsDeleteAfterMonths + ", inactiveProjectsMinSizeMb=" + inactiveProjectsMinSizeMb
                + ", inactiveProjectsSendWarningEmailAfterMonths=" + inactiveProjectsSendWarningEmailAfterMonths
                + ", includeOptionalMetricsInServicePing=" + includeOptionalMetricsInServicePing
                + ", invisibleCaptchaEnabled=" + invisibleCaptchaEnabled + ", jiraConnectApplicationKey="
                + jiraConnectApplicationKey + ", jiraConnectPublicKeyStorageEnabled="
                + jiraConnectPublicKeyStorageEnabled + ", jiraConnectProxyUrl=" + jiraConnectProxyUrl
                + ", jiraConnectAdditionalAudienceUrl=" + jiraConnectAdditionalAudienceUrl
                + ", jiraConnectDomainAllowlist=" + jiraConnectDomainAllowlist + ", jiraConnectDomainAllowlistRaw="
                + jiraConnectDomainAllowlistRaw + ", jiraForgeAppId=" + jiraForgeAppId + ", mathRenderingLimitsEnabled="
                + mathRenderingLimitsEnabled + ", metricsMethodCallThreshold=" + metricsMethodCallThreshold
                + ", minimumPasswordLength=<redacted>, minimumLanguageServerVersion=" + minimumLanguageServerVersion
                + ", mirrorAvailable=" + mirrorAvailable + ", mirrorMaxCapacity=" + mirrorMaxCapacity
                + ", mirrorMaxDelay=" + mirrorMaxDelay + ", mirrorCapacityThreshold=" + mirrorCapacityThreshold
                + ", mlExperimentTrackingRunRetentionDays=" + mlExperimentTrackingRunRetentionDays
                + ", notifyOnUnknownSignIn=" + notifyOnUnknownSignIn + ", o11yProvisionerUrl=" + o11yProvisionerUrl
                + ", organizationClusterAgentAuthorizationEnabled=" + organizationClusterAgentAuthorizationEnabled
                + ", pagesDomainVerificationEnabled=" + pagesDomainVerificationEnabled
                + ", pagesUniqueDomainDefaultEnabled=" + pagesUniqueDomainDefaultEnabled
                + ", pagesExtraDeploymentsDefaultExpirySeconds=" + pagesExtraDeploymentsDefaultExpirySeconds
                + ", pagesDomainCreateLimit=" + pagesDomainCreateLimit + "]";
    }
}
