package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabApplicationSettingOtherBuilder {

    private String id;
    private String performanceBarAllowedGroupId;
    private String abuseNotificationEmail;
    private String adminMode;
    private String afterSignOutPath;
    private String afterSignUpText;
    private String akismetApiKey;
    private String akismetEnabled;
    private String dnsRebindingProtectionEnabled;
    private String archiveBuildsInHumanReadable;
    private String assetProxyEnabled;
    private String assetProxyUrl;
    private List<String> assetProxyAllowlist;
    private List<String> assetProxyWhitelist;
    private String staticObjectsExternalStorageAuthToken;
    private String staticObjectsExternalStorageUrl;
    private String authnDataRetentionCleanupEnabled;
    private String authorizedKeysEnabled;
    private String autoDevopsEnabled;
    private String autoDevopsDomain;
    private String autoAcceptAwardedAchievements;
    private String autoBanUserOnExcessiveProjectsDownload;
    private String autoDuoCodeReviewEnabled;
    private String autocompleteUsersLimit;
    private String autocompleteUsersUnauthenticatedLimit;
    private List<Map<String, Object>> codeDropdownCustomClients;
    private String codeSuggestionsApiRateLimit;
    private String concurrentGithubImportJobsLimit;
    private String concurrentBitbucketImportJobsLimit;
    private String concurrentBitbucketServerImportJobsLimit;
    private String concurrentPullRequestImportJobsLimit;
    private String concurrentRelationBatchExportLimit;
    private String concurrentRelationExportLimit;
    private String importJobsConcurrencyLimit;
    private List<String> importSources;
    private String oauthAccessTokenExpiresIn;
    private String decompressArchiveFileTimeout;
    private String deleteInactiveProjects;
    private String deleteMergedBranchesLimit;
    private String deleteUnconfirmedUsers;
    private String deletionAdjournedPeriod;
    private String denyAllRequestsExceptAllowed;
    private Map<String, Object> dependencyManagementSettings;
    private String dependencyFirewallPoliciesPerConfigurationLimit;
    private String dependencyScanningSbomScanApiUploadLimit;
    private String dependencyScanningSbomScanApiDownloadLimit;
    private String disableAdminOauthScopes;
    private String disableFeedToken;
    private String disablePasswordAuthenticationForUsersWithSsoIdentities;
    private String disableOverridingApproversPerMergeRequest;
    private String disablePersonalAccessTokens;
    private String blockJwtForReclaimedPaths;
    private String rootMovedPermanentlyRedirection;
    private List<String> disabledOauthSignInSources;
    private String disabledDirectCodeSuggestions;
    private List<String> domainDenylist;
    private String domainDenylistEnabled;
    private String domainDenylistRaw;
    private List<String> domainAllowlist;
    private String domainAllowlistRaw;
    private String outboundLocalRequestsAllowlistRaw;
    private List<String> outboundLocalRequestsWhitelist;
    private String dsaKeyRestriction;
    private String ecdsaKeyRestriction;
    private String ecdsaSkKeyRestriction;
    private String ed25519KeyRestriction;
    private String ed25519SkKeyRestriction;
    private String eksIntegrationEnabled;
    private String eksAccountId;
    private String eksAccessKeyId;
    private String emailAuthorInBody;
    private String emailConfirmationSetting;
    private String emailOtpEnabled;
    private String emailRestrictionsEnabled;
    private String emailRestrictions;
    private String emailAdditionalText;
    private String enabledGitAccessProtocol;
    private String enabledExpandedLogging;
    private String enforceCiInboundJobTokenScopeEnabled;
    private String enforceEmailSubaddressRestrictions;
    private String enforceTerms;
    private String enforceGranularTokens;
    private String enforceNamespaceStorageLimit;
    private String enforcePiplCompliance;
    private String requireEmailVerificationOnAccountLocked;
    private String requireShaForMerge;
    private String requireAdminApprovalAfterUserSignup;
    private String requireAdminTwoFactorAuthentication;
    private String requireTwoFactorAuthentication;
    private String requirePersonalAccessTokenExpiry;
    private String errorTrackingEnabled;
    private String errorTrackingApiUrl;
    private String failedLoginAttemptsUnlockPeriodInMinutes;
    private String firstDayOfWeek;
    private String flocEnabled;
    private String forcePagesAccessControl;
    private String gitalyTimeoutDefault;
    private String gitalyTimeoutMedium;
    private String gitalyTimeoutFast;
    private String gitpodEnabled;
    private String gitpodUrl;
    private String grafanaEnabled;
    private String grafanaUrl;
    private String gravatarEnabled;
    private String hashedStorageEnabled;
    private String helpPageHideCommercialContent;
    private String helpPageSupportUrl;
    private String helpPageDocumentationBaseUrl;
    private String helpPageText;
    private String hideThirdPartyOffers;
    private String homePageUrl;
    private String housekeepingEnabled;
    private String housekeepingFullRepackPeriod;
    private String housekeepingGcPeriod;
    private String housekeepingIncrementalRepackPeriod;
    private String housekeepingOptimizeRepositoryPeriod;
    private Boolean housekeepingBitmapsEnabled;
    private String htmlEmailsEnabled;
    private String iframeRenderingEnabled;
    private List<String> iframeRenderingAllowlist;
    private String iframeRenderingAllowlistRaw;
    private String inactiveResourceAccessTokensDeleteAfterDays;
    private String inactiveProjectsDeleteAfterMonths;
    private String inactiveProjectsMinSizeMb;
    private String inactiveProjectsSendWarningEmailAfterMonths;
    private String includeOptionalMetricsInServicePing;
    private String invisibleCaptchaEnabled;
    private String jiraConnectApplicationKey;
    private String jiraConnectPublicKeyStorageEnabled;
    private String jiraConnectProxyUrl;
    private String jiraConnectAdditionalAudienceUrl;
    private List<String> jiraConnectDomainAllowlist;
    private String jiraConnectDomainAllowlistRaw;
    private String jiraForgeAppId;
    private String mathRenderingLimitsEnabled;
    private String metricsMethodCallThreshold;
    private String minimumPasswordLength;
    private String minimumLanguageServerVersion;
    private String mirrorAvailable;
    private String mirrorMaxCapacity;
    private String mirrorMaxDelay;
    private String mirrorCapacityThreshold;
    private String mlExperimentTrackingRunRetentionDays;
    private String notifyOnUnknownSignIn;
    private String o11yProvisionerUrl;
    private String organizationClusterAgentAuthorizationEnabled;
    private String pagesDomainVerificationEnabled;
    private String pagesUniqueDomainDefaultEnabled;
    private String pagesExtraDeploymentsDefaultExpirySeconds;
    private String pagesDomainCreateLimit;

    private GitLabApplicationSettingOtherBuilder() {}

    public static GitLabApplicationSettingOtherBuilder builder() {
        return new GitLabApplicationSettingOtherBuilder();
    }

    public static GitLabApplicationSettingOtherBuilder builder(final GitLabApplicationSettingOther from) {
        return new GitLabApplicationSettingOtherBuilder()
                .id(from.id())
                .performanceBarAllowedGroupId(from.performanceBarAllowedGroupId())
                .abuseNotificationEmail(from.abuseNotificationEmail())
                .adminMode(from.adminMode())
                .afterSignOutPath(from.afterSignOutPath())
                .afterSignUpText(from.afterSignUpText())
                .akismetApiKey(from.akismetApiKey())
                .akismetEnabled(from.akismetEnabled())
                .dnsRebindingProtectionEnabled(from.dnsRebindingProtectionEnabled())
                .archiveBuildsInHumanReadable(from.archiveBuildsInHumanReadable())
                .assetProxyEnabled(from.assetProxyEnabled())
                .assetProxyUrl(from.assetProxyUrl())
                .assetProxyAllowlist(from.assetProxyAllowlist())
                .assetProxyWhitelist(from.assetProxyWhitelist())
                .staticObjectsExternalStorageAuthToken(from.staticObjectsExternalStorageAuthToken())
                .staticObjectsExternalStorageUrl(from.staticObjectsExternalStorageUrl())
                .authnDataRetentionCleanupEnabled(from.authnDataRetentionCleanupEnabled())
                .authorizedKeysEnabled(from.authorizedKeysEnabled())
                .autoDevopsEnabled(from.autoDevopsEnabled())
                .autoDevopsDomain(from.autoDevopsDomain())
                .autoAcceptAwardedAchievements(from.autoAcceptAwardedAchievements())
                .autoBanUserOnExcessiveProjectsDownload(from.autoBanUserOnExcessiveProjectsDownload())
                .autoDuoCodeReviewEnabled(from.autoDuoCodeReviewEnabled())
                .autocompleteUsersLimit(from.autocompleteUsersLimit())
                .autocompleteUsersUnauthenticatedLimit(from.autocompleteUsersUnauthenticatedLimit())
                .codeDropdownCustomClients(from.codeDropdownCustomClients())
                .codeSuggestionsApiRateLimit(from.codeSuggestionsApiRateLimit())
                .concurrentGithubImportJobsLimit(from.concurrentGithubImportJobsLimit())
                .concurrentBitbucketImportJobsLimit(from.concurrentBitbucketImportJobsLimit())
                .concurrentBitbucketServerImportJobsLimit(from.concurrentBitbucketServerImportJobsLimit())
                .concurrentPullRequestImportJobsLimit(from.concurrentPullRequestImportJobsLimit())
                .concurrentRelationBatchExportLimit(from.concurrentRelationBatchExportLimit())
                .concurrentRelationExportLimit(from.concurrentRelationExportLimit())
                .importJobsConcurrencyLimit(from.importJobsConcurrencyLimit())
                .importSources(from.importSources())
                .oauthAccessTokenExpiresIn(from.oauthAccessTokenExpiresIn())
                .decompressArchiveFileTimeout(from.decompressArchiveFileTimeout())
                .deleteInactiveProjects(from.deleteInactiveProjects())
                .deleteMergedBranchesLimit(from.deleteMergedBranchesLimit())
                .deleteUnconfirmedUsers(from.deleteUnconfirmedUsers())
                .deletionAdjournedPeriod(from.deletionAdjournedPeriod())
                .denyAllRequestsExceptAllowed(from.denyAllRequestsExceptAllowed())
                .dependencyManagementSettings(from.dependencyManagementSettings())
                .dependencyFirewallPoliciesPerConfigurationLimit(from.dependencyFirewallPoliciesPerConfigurationLimit())
                .dependencyScanningSbomScanApiUploadLimit(from.dependencyScanningSbomScanApiUploadLimit())
                .dependencyScanningSbomScanApiDownloadLimit(from.dependencyScanningSbomScanApiDownloadLimit())
                .disableAdminOauthScopes(from.disableAdminOauthScopes())
                .disableFeedToken(from.disableFeedToken())
                .disablePasswordAuthenticationForUsersWithSsoIdentities(from.disablePasswordAuthenticationForUsersWithSsoIdentities())
                .disableOverridingApproversPerMergeRequest(from.disableOverridingApproversPerMergeRequest())
                .disablePersonalAccessTokens(from.disablePersonalAccessTokens())
                .blockJwtForReclaimedPaths(from.blockJwtForReclaimedPaths())
                .rootMovedPermanentlyRedirection(from.rootMovedPermanentlyRedirection())
                .disabledOauthSignInSources(from.disabledOauthSignInSources())
                .disabledDirectCodeSuggestions(from.disabledDirectCodeSuggestions())
                .domainDenylist(from.domainDenylist())
                .domainDenylistEnabled(from.domainDenylistEnabled())
                .domainDenylistRaw(from.domainDenylistRaw())
                .domainAllowlist(from.domainAllowlist())
                .domainAllowlistRaw(from.domainAllowlistRaw())
                .outboundLocalRequestsAllowlistRaw(from.outboundLocalRequestsAllowlistRaw())
                .outboundLocalRequestsWhitelist(from.outboundLocalRequestsWhitelist())
                .dsaKeyRestriction(from.dsaKeyRestriction())
                .ecdsaKeyRestriction(from.ecdsaKeyRestriction())
                .ecdsaSkKeyRestriction(from.ecdsaSkKeyRestriction())
                .ed25519KeyRestriction(from.ed25519KeyRestriction())
                .ed25519SkKeyRestriction(from.ed25519SkKeyRestriction())
                .eksIntegrationEnabled(from.eksIntegrationEnabled())
                .eksAccountId(from.eksAccountId())
                .eksAccessKeyId(from.eksAccessKeyId())
                .emailAuthorInBody(from.emailAuthorInBody())
                .emailConfirmationSetting(from.emailConfirmationSetting())
                .emailOtpEnabled(from.emailOtpEnabled())
                .emailRestrictionsEnabled(from.emailRestrictionsEnabled())
                .emailRestrictions(from.emailRestrictions())
                .emailAdditionalText(from.emailAdditionalText())
                .enabledGitAccessProtocol(from.enabledGitAccessProtocol())
                .enabledExpandedLogging(from.enabledExpandedLogging())
                .enforceCiInboundJobTokenScopeEnabled(from.enforceCiInboundJobTokenScopeEnabled())
                .enforceEmailSubaddressRestrictions(from.enforceEmailSubaddressRestrictions())
                .enforceTerms(from.enforceTerms())
                .enforceGranularTokens(from.enforceGranularTokens())
                .enforceNamespaceStorageLimit(from.enforceNamespaceStorageLimit())
                .enforcePiplCompliance(from.enforcePiplCompliance())
                .requireEmailVerificationOnAccountLocked(from.requireEmailVerificationOnAccountLocked())
                .requireShaForMerge(from.requireShaForMerge())
                .requireAdminApprovalAfterUserSignup(from.requireAdminApprovalAfterUserSignup())
                .requireAdminTwoFactorAuthentication(from.requireAdminTwoFactorAuthentication())
                .requireTwoFactorAuthentication(from.requireTwoFactorAuthentication())
                .requirePersonalAccessTokenExpiry(from.requirePersonalAccessTokenExpiry())
                .errorTrackingEnabled(from.errorTrackingEnabled())
                .errorTrackingApiUrl(from.errorTrackingApiUrl())
                .failedLoginAttemptsUnlockPeriodInMinutes(from.failedLoginAttemptsUnlockPeriodInMinutes())
                .firstDayOfWeek(from.firstDayOfWeek())
                .flocEnabled(from.flocEnabled())
                .forcePagesAccessControl(from.forcePagesAccessControl())
                .gitalyTimeoutDefault(from.gitalyTimeoutDefault())
                .gitalyTimeoutMedium(from.gitalyTimeoutMedium())
                .gitalyTimeoutFast(from.gitalyTimeoutFast())
                .gitpodEnabled(from.gitpodEnabled())
                .gitpodUrl(from.gitpodUrl())
                .grafanaEnabled(from.grafanaEnabled())
                .grafanaUrl(from.grafanaUrl())
                .gravatarEnabled(from.gravatarEnabled())
                .hashedStorageEnabled(from.hashedStorageEnabled())
                .helpPageHideCommercialContent(from.helpPageHideCommercialContent())
                .helpPageSupportUrl(from.helpPageSupportUrl())
                .helpPageDocumentationBaseUrl(from.helpPageDocumentationBaseUrl())
                .helpPageText(from.helpPageText())
                .hideThirdPartyOffers(from.hideThirdPartyOffers())
                .homePageUrl(from.homePageUrl())
                .housekeepingEnabled(from.housekeepingEnabled())
                .housekeepingFullRepackPeriod(from.housekeepingFullRepackPeriod())
                .housekeepingGcPeriod(from.housekeepingGcPeriod())
                .housekeepingIncrementalRepackPeriod(from.housekeepingIncrementalRepackPeriod())
                .housekeepingOptimizeRepositoryPeriod(from.housekeepingOptimizeRepositoryPeriod())
                .housekeepingBitmapsEnabled(from.housekeepingBitmapsEnabled())
                .htmlEmailsEnabled(from.htmlEmailsEnabled())
                .iframeRenderingEnabled(from.iframeRenderingEnabled())
                .iframeRenderingAllowlist(from.iframeRenderingAllowlist())
                .iframeRenderingAllowlistRaw(from.iframeRenderingAllowlistRaw())
                .inactiveResourceAccessTokensDeleteAfterDays(from.inactiveResourceAccessTokensDeleteAfterDays())
                .inactiveProjectsDeleteAfterMonths(from.inactiveProjectsDeleteAfterMonths())
                .inactiveProjectsMinSizeMb(from.inactiveProjectsMinSizeMb())
                .inactiveProjectsSendWarningEmailAfterMonths(from.inactiveProjectsSendWarningEmailAfterMonths())
                .includeOptionalMetricsInServicePing(from.includeOptionalMetricsInServicePing())
                .invisibleCaptchaEnabled(from.invisibleCaptchaEnabled())
                .jiraConnectApplicationKey(from.jiraConnectApplicationKey())
                .jiraConnectPublicKeyStorageEnabled(from.jiraConnectPublicKeyStorageEnabled())
                .jiraConnectProxyUrl(from.jiraConnectProxyUrl())
                .jiraConnectAdditionalAudienceUrl(from.jiraConnectAdditionalAudienceUrl())
                .jiraConnectDomainAllowlist(from.jiraConnectDomainAllowlist())
                .jiraConnectDomainAllowlistRaw(from.jiraConnectDomainAllowlistRaw())
                .jiraForgeAppId(from.jiraForgeAppId())
                .mathRenderingLimitsEnabled(from.mathRenderingLimitsEnabled())
                .metricsMethodCallThreshold(from.metricsMethodCallThreshold())
                .minimumPasswordLength(from.minimumPasswordLength())
                .minimumLanguageServerVersion(from.minimumLanguageServerVersion())
                .mirrorAvailable(from.mirrorAvailable())
                .mirrorMaxCapacity(from.mirrorMaxCapacity())
                .mirrorMaxDelay(from.mirrorMaxDelay())
                .mirrorCapacityThreshold(from.mirrorCapacityThreshold())
                .mlExperimentTrackingRunRetentionDays(from.mlExperimentTrackingRunRetentionDays())
                .notifyOnUnknownSignIn(from.notifyOnUnknownSignIn())
                .o11yProvisionerUrl(from.o11yProvisionerUrl())
                .organizationClusterAgentAuthorizationEnabled(from.organizationClusterAgentAuthorizationEnabled())
                .pagesDomainVerificationEnabled(from.pagesDomainVerificationEnabled())
                .pagesUniqueDomainDefaultEnabled(from.pagesUniqueDomainDefaultEnabled())
                .pagesExtraDeploymentsDefaultExpirySeconds(from.pagesExtraDeploymentsDefaultExpirySeconds())
                .pagesDomainCreateLimit(from.pagesDomainCreateLimit());
    }

    public GitLabApplicationSettingOtherBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder performanceBarAllowedGroupId(final String performanceBarAllowedGroupId) {
        this.performanceBarAllowedGroupId = performanceBarAllowedGroupId;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder abuseNotificationEmail(final String abuseNotificationEmail) {
        this.abuseNotificationEmail = abuseNotificationEmail;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder adminMode(final String adminMode) {
        this.adminMode = adminMode;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder afterSignOutPath(final String afterSignOutPath) {
        this.afterSignOutPath = afterSignOutPath;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder afterSignUpText(final String afterSignUpText) {
        this.afterSignUpText = afterSignUpText;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder akismetApiKey(final String akismetApiKey) {
        this.akismetApiKey = akismetApiKey;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder akismetEnabled(final String akismetEnabled) {
        this.akismetEnabled = akismetEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder dnsRebindingProtectionEnabled(final String dnsRebindingProtectionEnabled) {
        this.dnsRebindingProtectionEnabled = dnsRebindingProtectionEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder archiveBuildsInHumanReadable(final String archiveBuildsInHumanReadable) {
        this.archiveBuildsInHumanReadable = archiveBuildsInHumanReadable;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder assetProxyEnabled(final String assetProxyEnabled) {
        this.assetProxyEnabled = assetProxyEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder assetProxyUrl(final String assetProxyUrl) {
        this.assetProxyUrl = assetProxyUrl;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder assetProxyAllowlist(final List<String> assetProxyAllowlist) {
        this.assetProxyAllowlist = assetProxyAllowlist;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder assetProxyWhitelist(final List<String> assetProxyWhitelist) {
        this.assetProxyWhitelist = assetProxyWhitelist;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder staticObjectsExternalStorageAuthToken(final String staticObjectsExternalStorageAuthToken) {
        this.staticObjectsExternalStorageAuthToken = staticObjectsExternalStorageAuthToken;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder staticObjectsExternalStorageUrl(final String staticObjectsExternalStorageUrl) {
        this.staticObjectsExternalStorageUrl = staticObjectsExternalStorageUrl;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder authnDataRetentionCleanupEnabled(final String authnDataRetentionCleanupEnabled) {
        this.authnDataRetentionCleanupEnabled = authnDataRetentionCleanupEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder authorizedKeysEnabled(final String authorizedKeysEnabled) {
        this.authorizedKeysEnabled = authorizedKeysEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder autoDevopsEnabled(final String autoDevopsEnabled) {
        this.autoDevopsEnabled = autoDevopsEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder autoDevopsDomain(final String autoDevopsDomain) {
        this.autoDevopsDomain = autoDevopsDomain;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder autoAcceptAwardedAchievements(final String autoAcceptAwardedAchievements) {
        this.autoAcceptAwardedAchievements = autoAcceptAwardedAchievements;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder autoBanUserOnExcessiveProjectsDownload(final String autoBanUserOnExcessiveProjectsDownload) {
        this.autoBanUserOnExcessiveProjectsDownload = autoBanUserOnExcessiveProjectsDownload;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder autoDuoCodeReviewEnabled(final String autoDuoCodeReviewEnabled) {
        this.autoDuoCodeReviewEnabled = autoDuoCodeReviewEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder autocompleteUsersLimit(final String autocompleteUsersLimit) {
        this.autocompleteUsersLimit = autocompleteUsersLimit;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder autocompleteUsersUnauthenticatedLimit(final String autocompleteUsersUnauthenticatedLimit) {
        this.autocompleteUsersUnauthenticatedLimit = autocompleteUsersUnauthenticatedLimit;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder codeDropdownCustomClients(final List<Map<String, Object>> codeDropdownCustomClients) {
        this.codeDropdownCustomClients = codeDropdownCustomClients;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder codeSuggestionsApiRateLimit(final String codeSuggestionsApiRateLimit) {
        this.codeSuggestionsApiRateLimit = codeSuggestionsApiRateLimit;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder concurrentGithubImportJobsLimit(final String concurrentGithubImportJobsLimit) {
        this.concurrentGithubImportJobsLimit = concurrentGithubImportJobsLimit;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder concurrentBitbucketImportJobsLimit(final String concurrentBitbucketImportJobsLimit) {
        this.concurrentBitbucketImportJobsLimit = concurrentBitbucketImportJobsLimit;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder concurrentBitbucketServerImportJobsLimit(final String concurrentBitbucketServerImportJobsLimit) {
        this.concurrentBitbucketServerImportJobsLimit = concurrentBitbucketServerImportJobsLimit;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder concurrentPullRequestImportJobsLimit(final String concurrentPullRequestImportJobsLimit) {
        this.concurrentPullRequestImportJobsLimit = concurrentPullRequestImportJobsLimit;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder concurrentRelationBatchExportLimit(final String concurrentRelationBatchExportLimit) {
        this.concurrentRelationBatchExportLimit = concurrentRelationBatchExportLimit;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder concurrentRelationExportLimit(final String concurrentRelationExportLimit) {
        this.concurrentRelationExportLimit = concurrentRelationExportLimit;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder importJobsConcurrencyLimit(final String importJobsConcurrencyLimit) {
        this.importJobsConcurrencyLimit = importJobsConcurrencyLimit;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder importSources(final List<String> importSources) {
        this.importSources = importSources;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder oauthAccessTokenExpiresIn(final String oauthAccessTokenExpiresIn) {
        this.oauthAccessTokenExpiresIn = oauthAccessTokenExpiresIn;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder decompressArchiveFileTimeout(final String decompressArchiveFileTimeout) {
        this.decompressArchiveFileTimeout = decompressArchiveFileTimeout;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder deleteInactiveProjects(final String deleteInactiveProjects) {
        this.deleteInactiveProjects = deleteInactiveProjects;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder deleteMergedBranchesLimit(final String deleteMergedBranchesLimit) {
        this.deleteMergedBranchesLimit = deleteMergedBranchesLimit;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder deleteUnconfirmedUsers(final String deleteUnconfirmedUsers) {
        this.deleteUnconfirmedUsers = deleteUnconfirmedUsers;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder deletionAdjournedPeriod(final String deletionAdjournedPeriod) {
        this.deletionAdjournedPeriod = deletionAdjournedPeriod;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder denyAllRequestsExceptAllowed(final String denyAllRequestsExceptAllowed) {
        this.denyAllRequestsExceptAllowed = denyAllRequestsExceptAllowed;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder dependencyManagementSettings(final Map<String, Object> dependencyManagementSettings) {
        this.dependencyManagementSettings = dependencyManagementSettings;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder dependencyFirewallPoliciesPerConfigurationLimit(final String dependencyFirewallPoliciesPerConfigurationLimit) {
        this.dependencyFirewallPoliciesPerConfigurationLimit = dependencyFirewallPoliciesPerConfigurationLimit;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder dependencyScanningSbomScanApiUploadLimit(final String dependencyScanningSbomScanApiUploadLimit) {
        this.dependencyScanningSbomScanApiUploadLimit = dependencyScanningSbomScanApiUploadLimit;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder dependencyScanningSbomScanApiDownloadLimit(final String dependencyScanningSbomScanApiDownloadLimit) {
        this.dependencyScanningSbomScanApiDownloadLimit = dependencyScanningSbomScanApiDownloadLimit;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder disableAdminOauthScopes(final String disableAdminOauthScopes) {
        this.disableAdminOauthScopes = disableAdminOauthScopes;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder disableFeedToken(final String disableFeedToken) {
        this.disableFeedToken = disableFeedToken;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder disablePasswordAuthenticationForUsersWithSsoIdentities(final String disablePasswordAuthenticationForUsersWithSsoIdentities) {
        this.disablePasswordAuthenticationForUsersWithSsoIdentities = disablePasswordAuthenticationForUsersWithSsoIdentities;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder disableOverridingApproversPerMergeRequest(final String disableOverridingApproversPerMergeRequest) {
        this.disableOverridingApproversPerMergeRequest = disableOverridingApproversPerMergeRequest;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder disablePersonalAccessTokens(final String disablePersonalAccessTokens) {
        this.disablePersonalAccessTokens = disablePersonalAccessTokens;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder blockJwtForReclaimedPaths(final String blockJwtForReclaimedPaths) {
        this.blockJwtForReclaimedPaths = blockJwtForReclaimedPaths;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder rootMovedPermanentlyRedirection(final String rootMovedPermanentlyRedirection) {
        this.rootMovedPermanentlyRedirection = rootMovedPermanentlyRedirection;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder disabledOauthSignInSources(final List<String> disabledOauthSignInSources) {
        this.disabledOauthSignInSources = disabledOauthSignInSources;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder disabledDirectCodeSuggestions(final String disabledDirectCodeSuggestions) {
        this.disabledDirectCodeSuggestions = disabledDirectCodeSuggestions;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder domainDenylist(final List<String> domainDenylist) {
        this.domainDenylist = domainDenylist;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder domainDenylistEnabled(final String domainDenylistEnabled) {
        this.domainDenylistEnabled = domainDenylistEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder domainDenylistRaw(final String domainDenylistRaw) {
        this.domainDenylistRaw = domainDenylistRaw;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder domainAllowlist(final List<String> domainAllowlist) {
        this.domainAllowlist = domainAllowlist;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder domainAllowlistRaw(final String domainAllowlistRaw) {
        this.domainAllowlistRaw = domainAllowlistRaw;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder outboundLocalRequestsAllowlistRaw(final String outboundLocalRequestsAllowlistRaw) {
        this.outboundLocalRequestsAllowlistRaw = outboundLocalRequestsAllowlistRaw;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder outboundLocalRequestsWhitelist(final List<String> outboundLocalRequestsWhitelist) {
        this.outboundLocalRequestsWhitelist = outboundLocalRequestsWhitelist;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder dsaKeyRestriction(final String dsaKeyRestriction) {
        this.dsaKeyRestriction = dsaKeyRestriction;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder ecdsaKeyRestriction(final String ecdsaKeyRestriction) {
        this.ecdsaKeyRestriction = ecdsaKeyRestriction;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder ecdsaSkKeyRestriction(final String ecdsaSkKeyRestriction) {
        this.ecdsaSkKeyRestriction = ecdsaSkKeyRestriction;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder ed25519KeyRestriction(final String ed25519KeyRestriction) {
        this.ed25519KeyRestriction = ed25519KeyRestriction;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder ed25519SkKeyRestriction(final String ed25519SkKeyRestriction) {
        this.ed25519SkKeyRestriction = ed25519SkKeyRestriction;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder eksIntegrationEnabled(final String eksIntegrationEnabled) {
        this.eksIntegrationEnabled = eksIntegrationEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder eksAccountId(final String eksAccountId) {
        this.eksAccountId = eksAccountId;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder eksAccessKeyId(final String eksAccessKeyId) {
        this.eksAccessKeyId = eksAccessKeyId;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder emailAuthorInBody(final String emailAuthorInBody) {
        this.emailAuthorInBody = emailAuthorInBody;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder emailConfirmationSetting(final String emailConfirmationSetting) {
        this.emailConfirmationSetting = emailConfirmationSetting;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder emailOtpEnabled(final String emailOtpEnabled) {
        this.emailOtpEnabled = emailOtpEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder emailRestrictionsEnabled(final String emailRestrictionsEnabled) {
        this.emailRestrictionsEnabled = emailRestrictionsEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder emailRestrictions(final String emailRestrictions) {
        this.emailRestrictions = emailRestrictions;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder emailAdditionalText(final String emailAdditionalText) {
        this.emailAdditionalText = emailAdditionalText;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder enabledGitAccessProtocol(final String enabledGitAccessProtocol) {
        this.enabledGitAccessProtocol = enabledGitAccessProtocol;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder enabledExpandedLogging(final String enabledExpandedLogging) {
        this.enabledExpandedLogging = enabledExpandedLogging;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder enforceCiInboundJobTokenScopeEnabled(final String enforceCiInboundJobTokenScopeEnabled) {
        this.enforceCiInboundJobTokenScopeEnabled = enforceCiInboundJobTokenScopeEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder enforceEmailSubaddressRestrictions(final String enforceEmailSubaddressRestrictions) {
        this.enforceEmailSubaddressRestrictions = enforceEmailSubaddressRestrictions;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder enforceTerms(final String enforceTerms) {
        this.enforceTerms = enforceTerms;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder enforceGranularTokens(final String enforceGranularTokens) {
        this.enforceGranularTokens = enforceGranularTokens;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder enforceNamespaceStorageLimit(final String enforceNamespaceStorageLimit) {
        this.enforceNamespaceStorageLimit = enforceNamespaceStorageLimit;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder enforcePiplCompliance(final String enforcePiplCompliance) {
        this.enforcePiplCompliance = enforcePiplCompliance;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder requireEmailVerificationOnAccountLocked(final String requireEmailVerificationOnAccountLocked) {
        this.requireEmailVerificationOnAccountLocked = requireEmailVerificationOnAccountLocked;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder requireShaForMerge(final String requireShaForMerge) {
        this.requireShaForMerge = requireShaForMerge;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder requireAdminApprovalAfterUserSignup(final String requireAdminApprovalAfterUserSignup) {
        this.requireAdminApprovalAfterUserSignup = requireAdminApprovalAfterUserSignup;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder requireAdminTwoFactorAuthentication(final String requireAdminTwoFactorAuthentication) {
        this.requireAdminTwoFactorAuthentication = requireAdminTwoFactorAuthentication;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder requireTwoFactorAuthentication(final String requireTwoFactorAuthentication) {
        this.requireTwoFactorAuthentication = requireTwoFactorAuthentication;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder requirePersonalAccessTokenExpiry(final String requirePersonalAccessTokenExpiry) {
        this.requirePersonalAccessTokenExpiry = requirePersonalAccessTokenExpiry;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder errorTrackingEnabled(final String errorTrackingEnabled) {
        this.errorTrackingEnabled = errorTrackingEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder errorTrackingApiUrl(final String errorTrackingApiUrl) {
        this.errorTrackingApiUrl = errorTrackingApiUrl;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder failedLoginAttemptsUnlockPeriodInMinutes(final String failedLoginAttemptsUnlockPeriodInMinutes) {
        this.failedLoginAttemptsUnlockPeriodInMinutes = failedLoginAttemptsUnlockPeriodInMinutes;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder firstDayOfWeek(final String firstDayOfWeek) {
        this.firstDayOfWeek = firstDayOfWeek;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder flocEnabled(final String flocEnabled) {
        this.flocEnabled = flocEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder forcePagesAccessControl(final String forcePagesAccessControl) {
        this.forcePagesAccessControl = forcePagesAccessControl;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder gitalyTimeoutDefault(final String gitalyTimeoutDefault) {
        this.gitalyTimeoutDefault = gitalyTimeoutDefault;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder gitalyTimeoutMedium(final String gitalyTimeoutMedium) {
        this.gitalyTimeoutMedium = gitalyTimeoutMedium;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder gitalyTimeoutFast(final String gitalyTimeoutFast) {
        this.gitalyTimeoutFast = gitalyTimeoutFast;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder gitpodEnabled(final String gitpodEnabled) {
        this.gitpodEnabled = gitpodEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder gitpodUrl(final String gitpodUrl) {
        this.gitpodUrl = gitpodUrl;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder grafanaEnabled(final String grafanaEnabled) {
        this.grafanaEnabled = grafanaEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder grafanaUrl(final String grafanaUrl) {
        this.grafanaUrl = grafanaUrl;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder gravatarEnabled(final String gravatarEnabled) {
        this.gravatarEnabled = gravatarEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder hashedStorageEnabled(final String hashedStorageEnabled) {
        this.hashedStorageEnabled = hashedStorageEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder helpPageHideCommercialContent(final String helpPageHideCommercialContent) {
        this.helpPageHideCommercialContent = helpPageHideCommercialContent;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder helpPageSupportUrl(final String helpPageSupportUrl) {
        this.helpPageSupportUrl = helpPageSupportUrl;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder helpPageDocumentationBaseUrl(final String helpPageDocumentationBaseUrl) {
        this.helpPageDocumentationBaseUrl = helpPageDocumentationBaseUrl;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder helpPageText(final String helpPageText) {
        this.helpPageText = helpPageText;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder hideThirdPartyOffers(final String hideThirdPartyOffers) {
        this.hideThirdPartyOffers = hideThirdPartyOffers;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder homePageUrl(final String homePageUrl) {
        this.homePageUrl = homePageUrl;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder housekeepingEnabled(final String housekeepingEnabled) {
        this.housekeepingEnabled = housekeepingEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder housekeepingFullRepackPeriod(final String housekeepingFullRepackPeriod) {
        this.housekeepingFullRepackPeriod = housekeepingFullRepackPeriod;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder housekeepingGcPeriod(final String housekeepingGcPeriod) {
        this.housekeepingGcPeriod = housekeepingGcPeriod;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder housekeepingIncrementalRepackPeriod(final String housekeepingIncrementalRepackPeriod) {
        this.housekeepingIncrementalRepackPeriod = housekeepingIncrementalRepackPeriod;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder housekeepingOptimizeRepositoryPeriod(final String housekeepingOptimizeRepositoryPeriod) {
        this.housekeepingOptimizeRepositoryPeriod = housekeepingOptimizeRepositoryPeriod;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder housekeepingBitmapsEnabled(final Boolean housekeepingBitmapsEnabled) {
        this.housekeepingBitmapsEnabled = housekeepingBitmapsEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder htmlEmailsEnabled(final String htmlEmailsEnabled) {
        this.htmlEmailsEnabled = htmlEmailsEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder iframeRenderingEnabled(final String iframeRenderingEnabled) {
        this.iframeRenderingEnabled = iframeRenderingEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder iframeRenderingAllowlist(final List<String> iframeRenderingAllowlist) {
        this.iframeRenderingAllowlist = iframeRenderingAllowlist;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder iframeRenderingAllowlistRaw(final String iframeRenderingAllowlistRaw) {
        this.iframeRenderingAllowlistRaw = iframeRenderingAllowlistRaw;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder inactiveResourceAccessTokensDeleteAfterDays(final String inactiveResourceAccessTokensDeleteAfterDays) {
        this.inactiveResourceAccessTokensDeleteAfterDays = inactiveResourceAccessTokensDeleteAfterDays;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder inactiveProjectsDeleteAfterMonths(final String inactiveProjectsDeleteAfterMonths) {
        this.inactiveProjectsDeleteAfterMonths = inactiveProjectsDeleteAfterMonths;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder inactiveProjectsMinSizeMb(final String inactiveProjectsMinSizeMb) {
        this.inactiveProjectsMinSizeMb = inactiveProjectsMinSizeMb;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder inactiveProjectsSendWarningEmailAfterMonths(final String inactiveProjectsSendWarningEmailAfterMonths) {
        this.inactiveProjectsSendWarningEmailAfterMonths = inactiveProjectsSendWarningEmailAfterMonths;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder includeOptionalMetricsInServicePing(final String includeOptionalMetricsInServicePing) {
        this.includeOptionalMetricsInServicePing = includeOptionalMetricsInServicePing;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder invisibleCaptchaEnabled(final String invisibleCaptchaEnabled) {
        this.invisibleCaptchaEnabled = invisibleCaptchaEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder jiraConnectApplicationKey(final String jiraConnectApplicationKey) {
        this.jiraConnectApplicationKey = jiraConnectApplicationKey;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder jiraConnectPublicKeyStorageEnabled(final String jiraConnectPublicKeyStorageEnabled) {
        this.jiraConnectPublicKeyStorageEnabled = jiraConnectPublicKeyStorageEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder jiraConnectProxyUrl(final String jiraConnectProxyUrl) {
        this.jiraConnectProxyUrl = jiraConnectProxyUrl;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder jiraConnectAdditionalAudienceUrl(final String jiraConnectAdditionalAudienceUrl) {
        this.jiraConnectAdditionalAudienceUrl = jiraConnectAdditionalAudienceUrl;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder jiraConnectDomainAllowlist(final List<String> jiraConnectDomainAllowlist) {
        this.jiraConnectDomainAllowlist = jiraConnectDomainAllowlist;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder jiraConnectDomainAllowlistRaw(final String jiraConnectDomainAllowlistRaw) {
        this.jiraConnectDomainAllowlistRaw = jiraConnectDomainAllowlistRaw;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder jiraForgeAppId(final String jiraForgeAppId) {
        this.jiraForgeAppId = jiraForgeAppId;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder mathRenderingLimitsEnabled(final String mathRenderingLimitsEnabled) {
        this.mathRenderingLimitsEnabled = mathRenderingLimitsEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder metricsMethodCallThreshold(final String metricsMethodCallThreshold) {
        this.metricsMethodCallThreshold = metricsMethodCallThreshold;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder minimumPasswordLength(final String minimumPasswordLength) {
        this.minimumPasswordLength = minimumPasswordLength;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder minimumLanguageServerVersion(final String minimumLanguageServerVersion) {
        this.minimumLanguageServerVersion = minimumLanguageServerVersion;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder mirrorAvailable(final String mirrorAvailable) {
        this.mirrorAvailable = mirrorAvailable;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder mirrorMaxCapacity(final String mirrorMaxCapacity) {
        this.mirrorMaxCapacity = mirrorMaxCapacity;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder mirrorMaxDelay(final String mirrorMaxDelay) {
        this.mirrorMaxDelay = mirrorMaxDelay;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder mirrorCapacityThreshold(final String mirrorCapacityThreshold) {
        this.mirrorCapacityThreshold = mirrorCapacityThreshold;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder mlExperimentTrackingRunRetentionDays(final String mlExperimentTrackingRunRetentionDays) {
        this.mlExperimentTrackingRunRetentionDays = mlExperimentTrackingRunRetentionDays;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder notifyOnUnknownSignIn(final String notifyOnUnknownSignIn) {
        this.notifyOnUnknownSignIn = notifyOnUnknownSignIn;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder o11yProvisionerUrl(final String o11yProvisionerUrl) {
        this.o11yProvisionerUrl = o11yProvisionerUrl;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder organizationClusterAgentAuthorizationEnabled(final String organizationClusterAgentAuthorizationEnabled) {
        this.organizationClusterAgentAuthorizationEnabled = organizationClusterAgentAuthorizationEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder pagesDomainVerificationEnabled(final String pagesDomainVerificationEnabled) {
        this.pagesDomainVerificationEnabled = pagesDomainVerificationEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder pagesUniqueDomainDefaultEnabled(final String pagesUniqueDomainDefaultEnabled) {
        this.pagesUniqueDomainDefaultEnabled = pagesUniqueDomainDefaultEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder pagesExtraDeploymentsDefaultExpirySeconds(final String pagesExtraDeploymentsDefaultExpirySeconds) {
        this.pagesExtraDeploymentsDefaultExpirySeconds = pagesExtraDeploymentsDefaultExpirySeconds;
        return this;
    }

    public GitLabApplicationSettingOtherBuilder pagesDomainCreateLimit(final String pagesDomainCreateLimit) {
        this.pagesDomainCreateLimit = pagesDomainCreateLimit;
        return this;
    }

    public GitLabApplicationSettingOther build() {
        return new GitLabApplicationSettingOther(id, performanceBarAllowedGroupId, abuseNotificationEmail, adminMode, afterSignOutPath, afterSignUpText, akismetApiKey, akismetEnabled, dnsRebindingProtectionEnabled, archiveBuildsInHumanReadable, assetProxyEnabled, assetProxyUrl, assetProxyAllowlist, assetProxyWhitelist, staticObjectsExternalStorageAuthToken, staticObjectsExternalStorageUrl, authnDataRetentionCleanupEnabled, authorizedKeysEnabled, autoDevopsEnabled, autoDevopsDomain, autoAcceptAwardedAchievements, autoBanUserOnExcessiveProjectsDownload, autoDuoCodeReviewEnabled, autocompleteUsersLimit, autocompleteUsersUnauthenticatedLimit, codeDropdownCustomClients, codeSuggestionsApiRateLimit, concurrentGithubImportJobsLimit, concurrentBitbucketImportJobsLimit, concurrentBitbucketServerImportJobsLimit, concurrentPullRequestImportJobsLimit, concurrentRelationBatchExportLimit, concurrentRelationExportLimit, importJobsConcurrencyLimit, importSources, oauthAccessTokenExpiresIn, decompressArchiveFileTimeout, deleteInactiveProjects, deleteMergedBranchesLimit, deleteUnconfirmedUsers, deletionAdjournedPeriod, denyAllRequestsExceptAllowed, dependencyManagementSettings, dependencyFirewallPoliciesPerConfigurationLimit, dependencyScanningSbomScanApiUploadLimit, dependencyScanningSbomScanApiDownloadLimit, disableAdminOauthScopes, disableFeedToken, disablePasswordAuthenticationForUsersWithSsoIdentities, disableOverridingApproversPerMergeRequest, disablePersonalAccessTokens, blockJwtForReclaimedPaths, rootMovedPermanentlyRedirection, disabledOauthSignInSources, disabledDirectCodeSuggestions, domainDenylist, domainDenylistEnabled, domainDenylistRaw, domainAllowlist, domainAllowlistRaw, outboundLocalRequestsAllowlistRaw, outboundLocalRequestsWhitelist, dsaKeyRestriction, ecdsaKeyRestriction, ecdsaSkKeyRestriction, ed25519KeyRestriction, ed25519SkKeyRestriction, eksIntegrationEnabled, eksAccountId, eksAccessKeyId, emailAuthorInBody, emailConfirmationSetting, emailOtpEnabled, emailRestrictionsEnabled, emailRestrictions, emailAdditionalText, enabledGitAccessProtocol, enabledExpandedLogging, enforceCiInboundJobTokenScopeEnabled, enforceEmailSubaddressRestrictions, enforceTerms, enforceGranularTokens, enforceNamespaceStorageLimit, enforcePiplCompliance, requireEmailVerificationOnAccountLocked, requireShaForMerge, requireAdminApprovalAfterUserSignup, requireAdminTwoFactorAuthentication, requireTwoFactorAuthentication, requirePersonalAccessTokenExpiry, errorTrackingEnabled, errorTrackingApiUrl, failedLoginAttemptsUnlockPeriodInMinutes, firstDayOfWeek, flocEnabled, forcePagesAccessControl, gitalyTimeoutDefault, gitalyTimeoutMedium, gitalyTimeoutFast, gitpodEnabled, gitpodUrl, grafanaEnabled, grafanaUrl, gravatarEnabled, hashedStorageEnabled, helpPageHideCommercialContent, helpPageSupportUrl, helpPageDocumentationBaseUrl, helpPageText, hideThirdPartyOffers, homePageUrl, housekeepingEnabled, housekeepingFullRepackPeriod, housekeepingGcPeriod, housekeepingIncrementalRepackPeriod, housekeepingOptimizeRepositoryPeriod, housekeepingBitmapsEnabled, htmlEmailsEnabled, iframeRenderingEnabled, iframeRenderingAllowlist, iframeRenderingAllowlistRaw, inactiveResourceAccessTokensDeleteAfterDays, inactiveProjectsDeleteAfterMonths, inactiveProjectsMinSizeMb, inactiveProjectsSendWarningEmailAfterMonths, includeOptionalMetricsInServicePing, invisibleCaptchaEnabled, jiraConnectApplicationKey, jiraConnectPublicKeyStorageEnabled, jiraConnectProxyUrl, jiraConnectAdditionalAudienceUrl, jiraConnectDomainAllowlist, jiraConnectDomainAllowlistRaw, jiraForgeAppId, mathRenderingLimitsEnabled, metricsMethodCallThreshold, minimumPasswordLength, minimumLanguageServerVersion, mirrorAvailable, mirrorMaxCapacity, mirrorMaxDelay, mirrorCapacityThreshold, mlExperimentTrackingRunRetentionDays, notifyOnUnknownSignIn, o11yProvisionerUrl, organizationClusterAgentAuthorizationEnabled, pagesDomainVerificationEnabled, pagesUniqueDomainDefaultEnabled, pagesExtraDeploymentsDefaultExpirySeconds, pagesDomainCreateLimit);
    }
}
