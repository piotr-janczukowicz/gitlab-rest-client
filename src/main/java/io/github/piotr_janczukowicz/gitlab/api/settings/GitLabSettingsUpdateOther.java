package io.github.piotr_janczukowicz.gitlab.api.settings;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.json.OptionalNull;
import io.github.piotr_janczukowicz.util.ListUtils;
import io.github.piotr_janczukowicz.util.MapUtils;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSettingsUpdateOther(
        @Nullable Boolean adminMode,
        @Deprecated @Nullable String adminNotificationEmail,
        @Nullable String abuseNotificationEmail,
        @Nullable String afterSignUpText,
        @Nullable String afterSignOutPath,
        @Nullable Boolean akismetEnabled,
        @Nullable String akismetApiKey,
        @Nullable Boolean assetProxyEnabled,
        @Nullable String assetProxyUrl,
        @Nullable String assetProxySecretKey,
        @Deprecated @Nullable List<String> assetProxyWhitelist,
        @Nullable List<String> assetProxyAllowlist,
        @Nullable Boolean authnDataRetentionCleanupEnabled,
        @Nullable Integer containerRegistryTokenExpireDelay,
        @Nullable Boolean containerExpirationPoliciesEnableHistoricEntries,
        @Nullable Long containerRegistryCleanupTagsServiceMaxListSize,
        @Nullable Integer containerRegistryDeleteTagsServiceTimeout,
        @Nullable Boolean containerRegistryExpirationPoliciesCaching,
        @Nullable Integer containerRegistryExpirationPoliciesWorkerCapacity,
        @Nullable OptionalNull<Integer> oauthAccessTokenExpiresIn,
        @Nullable Integer decompressArchiveFileTimeout,
        @Nullable GitLabSettingsUpdateDependencyManagementSettings dependencyManagementSettings,
        @Nullable Integer dependencyFirewallPoliciesPerConfigurationLimit,
        @Nullable Integer dependencyScanningSbomScanApiDownloadLimit,
        @Nullable Integer dependencyScanningSbomScanApiUploadLimit,
        @Nullable Boolean disableAdminOauthScopes,
        @Nullable Boolean disableFeedToken,
        @Nullable Boolean disablePasswordAuthenticationForUsersWithSsoIdentities,
        @Nullable Boolean disablePersonalAccessTokens,
        @Nullable Boolean disableOverridingApproversPerMergeRequest,
        @Nullable Boolean disableInviteMembers,
        @Nullable List<String> disabledOauthSignInSources,
        @Nullable Boolean disabledDirectCodeSuggestions,
        @Nullable Integer discussionsResolveLimit,
        @Nullable Integer draftNotesCreateLimit,
        @Nullable Boolean domainDenylistEnabled,
        @Nullable List<String> domainDenylist,
        @Nullable List<String> domainAllowlist,
        @Nullable String domainDenylistRaw,
        @Nullable String domainAllowlistRaw,
        @Nullable List<String> outboundLocalRequestsWhitelist,
        @Nullable String outboundLocalRequestsAllowlistRaw,
        @Nullable Boolean emailOtpEnabled,
        @Nullable Boolean emailAuthorInBody,
        @Nullable GitLabSettingsUpdateEmailConfirmationSetting emailConfirmationSetting,
        @Nullable String emailRestrictions,
        @Nullable Boolean emailRestrictionsEnabled,
        @Nullable String emailAdditionalText,
        @Nullable Integer environmentDeleteRowsLimitPerUser,
        @Nullable Boolean iframeRenderingEnabled,
        @Nullable List<String> iframeRenderingAllowlist,
        @Nullable String iframeRenderingAllowlistRaw,
        @Nullable Boolean eksIntegrationEnabled,
        @Nullable String eksAccountId,
        @Nullable String eksAccessKeyId,
        @Nullable String eksSecretAccessKey,
        @Nullable GitLabSettingsUpdateEnabledGitAccessProtocol enabledGitAccessProtocol,
        @Nullable String enabledExpandedLogging,
        @Nullable Boolean gitpodEnabled,
        @Nullable String gitpodUrl,
        @Nullable Integer gitalyTimeoutDefault,
        @Nullable Integer gitalyTimeoutFast,
        @Nullable Integer gitalyTimeoutMedium,
        @Nullable Boolean grafanaEnabled,
        @Nullable String grafanaUrl,
        @Nullable Integer graphqlParticipantFieldsRequestLimit,
        @Nullable Boolean gravatarEnabled,
        @Nullable Boolean helpPageHideCommercialContent,
        @Nullable String helpPageSupportUrl,
        @Nullable String helpPageDocumentationBaseUrl,
        @Nullable String helpPageText,
        @Nullable String homePageUrl,
        @Nullable Boolean housekeepingEnabled,
        @Deprecated @Nullable Integer housekeepingFullRepackPeriod,
        @Deprecated @Nullable Integer housekeepingGcPeriod,
        @Deprecated @Nullable Integer housekeepingIncrementalRepackPeriod,
        @Nullable Integer housekeepingOptimizeRepositoryPeriod,
        @Nullable Boolean htmlEmailsEnabled,
        @Nullable List<GitLabSettingsUpdateImportSource> importSources,
        @Nullable Integer importJobsConcurrencyLimit,
        @Nullable Boolean invisibleCaptchaEnabled,
        @Nullable Integer metricsMethodCallThreshold,
        @Nullable Integer notesUpdateLimit,
        @Nullable Integer notesCreateLimit,
        @Nullable String notesCreateLimitAllowlistRaw,
        @Nullable String o11yProvisionerApiKey,
        @Nullable String o11yProvisionerUrl,
        @Nullable Integer pagesDomainCreateLimit,
        @Nullable Integer pagesDomainVerifyLimit,
        @Nullable Integer pagesDeploymentsApiLimit,
        @Nullable Boolean pagesDomainVerificationEnabled,
        @Nullable Boolean pagesUniqueDomainDefaultEnabled,
        @Nullable String pagesExtraDeploymentsDefaultExpirySeconds,
        @Nullable Boolean passwordAuthenticationEnabled,
        @Nullable Boolean passwordAuthenticationEnabledForWeb,
        @Nullable Boolean passwordAuthenticationEnabledForGit,
        @Nullable Boolean passwordLowercaseRequired,
        @Nullable Boolean passwordNumberRequired,
        @Nullable Boolean passwordSymbolRequired,
        @Nullable Boolean passwordUppercaseRequired,
        @Deprecated @Nullable Boolean signinEnabled,
        @Deprecated @Nullable String performanceBarAllowedGroupId,
        @Nullable String performanceBarAllowedGroupPath,
        @Deprecated @Nullable String performanceBarEnabled,
        @Nullable String personalAccessTokenPrefix,
        @Nullable Boolean requirePersonalAccessTokenExpiry,
        @Nullable Boolean requireTwoFactorAuthentication,
        @Nullable Boolean requireAdminApprovalAfterUserSignup,
        @Nullable Boolean requireAdminTwoFactorAuthentication,
        @Nullable Boolean requireEmailVerificationOnAccountLocked,
        @Nullable Boolean requireShaForMerge,
        @Nullable Boolean krokiEnabled,
        @Nullable String krokiUrl,
        @Nullable Boolean krokiDiagramProxyEnabled,

        @Nullable Map<String, Object> krokiFormats,
        @Nullable Boolean plantumlEnabled,
        @Nullable String plantumlUrl,
        @Nullable Boolean plantumlDiagramProxyEnabled,
        @Nullable Boolean diagramsnetEnabled,
        @Nullable String diagramsnetUrl,
        @Nullable Double pollingIntervalMultiplier,
        @Nullable Boolean prometheusMetricsEnabled,
        @Nullable Integer pushEventHooksLimit,
        @Nullable Integer pushEventActivitiesLimit,
        @Nullable Boolean recaptchaEnabled,
        @Nullable String recaptchaSiteKey,
        @Nullable String recaptchaPrivateKey,
        @Nullable Boolean loginRecaptchaProtectionEnabled,
        @Nullable Boolean repositoryChecksEnabled,
        @Nullable Map<String, Integer> repositoryStoragesWeighted,
        @Nullable Integer repositorySizeLimit,
        @Nullable Integer twoFactorGracePeriod,
        @Nullable List<String> restrictedVisibilityLevels,
        @Nullable Integer sessionExpireDelay,
        @Nullable Boolean sessionExpireFromInit,
        @Nullable Boolean sharedRunnersEnabled,
        @Nullable String sharedRunnersText,
        @Nullable Integer sharedRunnersMinutes,
        @Nullable List<String> validRunnerRegistrars,
        @Nullable Boolean signupEnabled,
        @Nullable Boolean sourcegraphEnabled,
        @Nullable Boolean sourcegraphPublicOnly,
        @Nullable String sourcegraphUrl,
        @Nullable Boolean spamCheckEndpointEnabled,
        @Nullable String spamCheckEndpointUrl,
        @Nullable String spamCheckApiKey,
        @Nullable Integer terminalMaxSessionTime,
        @Nullable Boolean usagePingEnabled,
        @Nullable String usagePingGenerationEnabled,
        @Nullable String usagePingFeaturesEnabled) {
    public GitLabSettingsUpdateOther {
        assetProxyWhitelist = ListUtils.copy(assetProxyWhitelist);
        assetProxyAllowlist = ListUtils.copy(assetProxyAllowlist);
        disabledOauthSignInSources = ListUtils.copy(disabledOauthSignInSources);
        domainDenylist = ListUtils.copy(domainDenylist);
        domainAllowlist = ListUtils.copy(domainAllowlist);
        outboundLocalRequestsWhitelist = ListUtils.copy(outboundLocalRequestsWhitelist);
        iframeRenderingAllowlist = ListUtils.copy(iframeRenderingAllowlist);
        importSources = ListUtils.copy(importSources);
        requireMaxLength(o11yProvisionerApiKey, 510, "o11yProvisionerApiKey");
        requireMaxLength(o11yProvisionerUrl, 255, "o11yProvisionerUrl");
        krokiFormats = MapUtils.deepCopy(krokiFormats);
        repositoryStoragesWeighted = MapUtils.copy(repositoryStoragesWeighted);
        restrictedVisibilityLevels = ListUtils.copy(restrictedVisibilityLevels);
        validRunnerRegistrars = ListUtils.copy(validRunnerRegistrars);
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code akismetApiKey}, {@code assetProxySecretKey}, {@code eksSecretAccessKey},
     *     {@code o11yProvisionerApiKey}, {@code personalAccessTokenPrefix}, {@code recaptchaPrivateKey},
     *     {@code spamCheckApiKey} redacted
     */
    @Override
    public String toString() {
        return "GitLabSettingsUpdateOther[adminMode=" + adminMode + ", adminNotificationEmail=" + adminNotificationEmail
                + ", abuseNotificationEmail=" + abuseNotificationEmail + ", afterSignUpText=" + afterSignUpText
                + ", afterSignOutPath=" + afterSignOutPath + ", akismetEnabled=" + akismetEnabled
                + ", akismetApiKey=<redacted>, assetProxyEnabled=" + assetProxyEnabled + ", assetProxyUrl="
                + assetProxyUrl + ", assetProxySecretKey=<redacted>, assetProxyWhitelist=" + assetProxyWhitelist
                + ", assetProxyAllowlist=" + assetProxyAllowlist + ", authnDataRetentionCleanupEnabled="
                + authnDataRetentionCleanupEnabled + ", containerRegistryTokenExpireDelay="
                + containerRegistryTokenExpireDelay + ", containerExpirationPoliciesEnableHistoricEntries="
                + containerExpirationPoliciesEnableHistoricEntries + ", containerRegistryCleanupTagsServiceMaxListSize="
                + containerRegistryCleanupTagsServiceMaxListSize + ", containerRegistryDeleteTagsServiceTimeout="
                + containerRegistryDeleteTagsServiceTimeout + ", containerRegistryExpirationPoliciesCaching="
                + containerRegistryExpirationPoliciesCaching + ", containerRegistryExpirationPoliciesWorkerCapacity="
                + containerRegistryExpirationPoliciesWorkerCapacity + ", oauthAccessTokenExpiresIn="
                + oauthAccessTokenExpiresIn + ", decompressArchiveFileTimeout=" + decompressArchiveFileTimeout
                + ", dependencyManagementSettings=" + dependencyManagementSettings
                + ", dependencyFirewallPoliciesPerConfigurationLimit=" + dependencyFirewallPoliciesPerConfigurationLimit
                + ", dependencyScanningSbomScanApiDownloadLimit=" + dependencyScanningSbomScanApiDownloadLimit
                + ", dependencyScanningSbomScanApiUploadLimit=" + dependencyScanningSbomScanApiUploadLimit
                + ", disableAdminOauthScopes=" + disableAdminOauthScopes + ", disableFeedToken=" + disableFeedToken
                + ", disablePasswordAuthenticationForUsersWithSsoIdentities="
                + disablePasswordAuthenticationForUsersWithSsoIdentities + ", disablePersonalAccessTokens="
                + disablePersonalAccessTokens + ", disableOverridingApproversPerMergeRequest="
                + disableOverridingApproversPerMergeRequest + ", disableInviteMembers=" + disableInviteMembers
                + ", disabledOauthSignInSources=" + disabledOauthSignInSources + ", disabledDirectCodeSuggestions="
                + disabledDirectCodeSuggestions + ", discussionsResolveLimit=" + discussionsResolveLimit
                + ", draftNotesCreateLimit=" + draftNotesCreateLimit + ", domainDenylistEnabled="
                + domainDenylistEnabled + ", domainDenylist=" + domainDenylist + ", domainAllowlist=" + domainAllowlist
                + ", domainDenylistRaw=" + domainDenylistRaw + ", domainAllowlistRaw=" + domainAllowlistRaw
                + ", outboundLocalRequestsWhitelist=" + outboundLocalRequestsWhitelist
                + ", outboundLocalRequestsAllowlistRaw=" + outboundLocalRequestsAllowlistRaw + ", emailOtpEnabled="
                + emailOtpEnabled + ", emailAuthorInBody=" + emailAuthorInBody + ", emailConfirmationSetting="
                + emailConfirmationSetting + ", emailRestrictions=" + emailRestrictions + ", emailRestrictionsEnabled="
                + emailRestrictionsEnabled + ", emailAdditionalText=" + emailAdditionalText
                + ", environmentDeleteRowsLimitPerUser=" + environmentDeleteRowsLimitPerUser
                + ", iframeRenderingEnabled=" + iframeRenderingEnabled + ", iframeRenderingAllowlist="
                + iframeRenderingAllowlist + ", iframeRenderingAllowlistRaw=" + iframeRenderingAllowlistRaw
                + ", eksIntegrationEnabled=" + eksIntegrationEnabled + ", eksAccountId=" + eksAccountId
                + ", eksAccessKeyId=" + eksAccessKeyId + ", eksSecretAccessKey=<redacted>, enabledGitAccessProtocol="
                + enabledGitAccessProtocol + ", enabledExpandedLogging=" + enabledExpandedLogging + ", gitpodEnabled="
                + gitpodEnabled + ", gitpodUrl=" + gitpodUrl + ", gitalyTimeoutDefault=" + gitalyTimeoutDefault
                + ", gitalyTimeoutFast=" + gitalyTimeoutFast + ", gitalyTimeoutMedium=" + gitalyTimeoutMedium
                + ", grafanaEnabled=" + grafanaEnabled + ", grafanaUrl=" + grafanaUrl
                + ", graphqlParticipantFieldsRequestLimit=" + graphqlParticipantFieldsRequestLimit
                + ", gravatarEnabled=" + gravatarEnabled + ", helpPageHideCommercialContent="
                + helpPageHideCommercialContent + ", helpPageSupportUrl=" + helpPageSupportUrl
                + ", helpPageDocumentationBaseUrl=" + helpPageDocumentationBaseUrl + ", helpPageText=" + helpPageText
                + ", homePageUrl=" + homePageUrl + ", housekeepingEnabled=" + housekeepingEnabled
                + ", housekeepingFullRepackPeriod=" + housekeepingFullRepackPeriod + ", housekeepingGcPeriod="
                + housekeepingGcPeriod + ", housekeepingIncrementalRepackPeriod=" + housekeepingIncrementalRepackPeriod
                + ", housekeepingOptimizeRepositoryPeriod=" + housekeepingOptimizeRepositoryPeriod
                + ", htmlEmailsEnabled=" + htmlEmailsEnabled + ", importSources=" + importSources
                + ", importJobsConcurrencyLimit=" + importJobsConcurrencyLimit + ", invisibleCaptchaEnabled="
                + invisibleCaptchaEnabled + ", metricsMethodCallThreshold=" + metricsMethodCallThreshold
                + ", notesUpdateLimit=" + notesUpdateLimit + ", notesCreateLimit=" + notesCreateLimit
                + ", notesCreateLimitAllowlistRaw=" + notesCreateLimitAllowlistRaw
                + ", o11yProvisionerApiKey=<redacted>, o11yProvisionerUrl=" + o11yProvisionerUrl
                + ", pagesDomainCreateLimit=" + pagesDomainCreateLimit + ", pagesDomainVerifyLimit="
                + pagesDomainVerifyLimit + ", pagesDeploymentsApiLimit=" + pagesDeploymentsApiLimit
                + ", pagesDomainVerificationEnabled=" + pagesDomainVerificationEnabled
                + ", pagesUniqueDomainDefaultEnabled=" + pagesUniqueDomainDefaultEnabled
                + ", pagesExtraDeploymentsDefaultExpirySeconds=" + pagesExtraDeploymentsDefaultExpirySeconds
                + ", passwordAuthenticationEnabled=" + passwordAuthenticationEnabled
                + ", passwordAuthenticationEnabledForWeb=" + passwordAuthenticationEnabledForWeb
                + ", passwordAuthenticationEnabledForGit=" + passwordAuthenticationEnabledForGit
                + ", passwordLowercaseRequired=" + passwordLowercaseRequired + ", passwordNumberRequired="
                + passwordNumberRequired + ", passwordSymbolRequired=" + passwordSymbolRequired
                + ", passwordUppercaseRequired=" + passwordUppercaseRequired + ", signinEnabled=" + signinEnabled
                + ", performanceBarAllowedGroupId=" + performanceBarAllowedGroupId + ", performanceBarAllowedGroupPath="
                + performanceBarAllowedGroupPath + ", performanceBarEnabled=" + performanceBarEnabled
                + ", personalAccessTokenPrefix=<redacted>, requirePersonalAccessTokenExpiry="
                + requirePersonalAccessTokenExpiry + ", requireTwoFactorAuthentication="
                + requireTwoFactorAuthentication + ", requireAdminApprovalAfterUserSignup="
                + requireAdminApprovalAfterUserSignup + ", requireAdminTwoFactorAuthentication="
                + requireAdminTwoFactorAuthentication + ", requireEmailVerificationOnAccountLocked="
                + requireEmailVerificationOnAccountLocked + ", requireShaForMerge=" + requireShaForMerge
                + ", krokiEnabled=" + krokiEnabled + ", krokiUrl=" + krokiUrl + ", krokiDiagramProxyEnabled="
                + krokiDiagramProxyEnabled + ", krokiFormats=" + krokiFormats + ", plantumlEnabled=" + plantumlEnabled
                + ", plantumlUrl=" + plantumlUrl + ", plantumlDiagramProxyEnabled=" + plantumlDiagramProxyEnabled
                + ", diagramsnetEnabled=" + diagramsnetEnabled + ", diagramsnetUrl=" + diagramsnetUrl
                + ", pollingIntervalMultiplier=" + pollingIntervalMultiplier + ", prometheusMetricsEnabled="
                + prometheusMetricsEnabled + ", pushEventHooksLimit=" + pushEventHooksLimit
                + ", pushEventActivitiesLimit=" + pushEventActivitiesLimit + ", recaptchaEnabled=" + recaptchaEnabled
                + ", recaptchaSiteKey=" + recaptchaSiteKey
                + ", recaptchaPrivateKey=<redacted>, loginRecaptchaProtectionEnabled=" + loginRecaptchaProtectionEnabled
                + ", repositoryChecksEnabled=" + repositoryChecksEnabled + ", repositoryStoragesWeighted="
                + repositoryStoragesWeighted + ", repositorySizeLimit=" + repositorySizeLimit
                + ", twoFactorGracePeriod=" + twoFactorGracePeriod + ", restrictedVisibilityLevels="
                + restrictedVisibilityLevels + ", sessionExpireDelay=" + sessionExpireDelay + ", sessionExpireFromInit="
                + sessionExpireFromInit + ", sharedRunnersEnabled=" + sharedRunnersEnabled + ", sharedRunnersText="
                + sharedRunnersText + ", sharedRunnersMinutes=" + sharedRunnersMinutes + ", validRunnerRegistrars="
                + validRunnerRegistrars + ", signupEnabled=" + signupEnabled + ", sourcegraphEnabled="
                + sourcegraphEnabled + ", sourcegraphPublicOnly=" + sourcegraphPublicOnly + ", sourcegraphUrl="
                + sourcegraphUrl + ", spamCheckEndpointEnabled=" + spamCheckEndpointEnabled + ", spamCheckEndpointUrl="
                + spamCheckEndpointUrl + ", spamCheckApiKey=<redacted>, terminalMaxSessionTime="
                + terminalMaxSessionTime + ", usagePingEnabled=" + usagePingEnabled + ", usagePingGenerationEnabled="
                + usagePingGenerationEnabled + ", usagePingFeaturesEnabled=" + usagePingFeaturesEnabled + "]";
    }
}
