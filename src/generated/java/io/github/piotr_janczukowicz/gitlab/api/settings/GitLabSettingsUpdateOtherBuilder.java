package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabSettingsUpdateOtherBuilder {

    private Boolean adminMode;
    private String adminNotificationEmail;
    private String abuseNotificationEmail;
    private String afterSignUpText;
    private String afterSignOutPath;
    private Boolean akismetEnabled;
    private String akismetApiKey;
    private Boolean assetProxyEnabled;
    private String assetProxyUrl;
    private String assetProxySecretKey;
    private List<String> assetProxyWhitelist;
    private List<String> assetProxyAllowlist;
    private Boolean authnDataRetentionCleanupEnabled;
    private Integer containerRegistryTokenExpireDelay;
    private Boolean containerExpirationPoliciesEnableHistoricEntries;
    private Long containerRegistryCleanupTagsServiceMaxListSize;
    private Integer containerRegistryDeleteTagsServiceTimeout;
    private Boolean containerRegistryExpirationPoliciesCaching;
    private Integer containerRegistryExpirationPoliciesWorkerCapacity;
    private OptionalNull<Integer> oauthAccessTokenExpiresIn;
    private Integer decompressArchiveFileTimeout;
    private GitLabSettingsUpdateDependencyManagementSettings dependencyManagementSettings;
    private Integer dependencyFirewallPoliciesPerConfigurationLimit;
    private Integer dependencyScanningSbomScanApiDownloadLimit;
    private Integer dependencyScanningSbomScanApiUploadLimit;
    private Boolean disableAdminOauthScopes;
    private Boolean disableFeedToken;
    private Boolean disablePasswordAuthenticationForUsersWithSsoIdentities;
    private Boolean disablePersonalAccessTokens;
    private Boolean disableOverridingApproversPerMergeRequest;
    private Boolean disableInviteMembers;
    private List<String> disabledOauthSignInSources;
    private Boolean disabledDirectCodeSuggestions;
    private Integer discussionsResolveLimit;
    private Integer draftNotesCreateLimit;
    private Boolean domainDenylistEnabled;
    private List<String> domainDenylist;
    private List<String> domainAllowlist;
    private String domainDenylistRaw;
    private String domainAllowlistRaw;
    private List<String> outboundLocalRequestsWhitelist;
    private String outboundLocalRequestsAllowlistRaw;
    private Boolean emailOtpEnabled;
    private Boolean emailAuthorInBody;
    private GitLabSettingsUpdateEmailConfirmationSetting emailConfirmationSetting;
    private String emailRestrictions;
    private Boolean emailRestrictionsEnabled;
    private String emailAdditionalText;
    private Integer environmentDeleteRowsLimitPerUser;
    private Boolean iframeRenderingEnabled;
    private List<String> iframeRenderingAllowlist;
    private String iframeRenderingAllowlistRaw;
    private Boolean eksIntegrationEnabled;
    private String eksAccountId;
    private String eksAccessKeyId;
    private String eksSecretAccessKey;
    private GitLabSettingsUpdateEnabledGitAccessProtocol enabledGitAccessProtocol;
    private String enabledExpandedLogging;
    private Boolean gitpodEnabled;
    private String gitpodUrl;
    private Integer gitalyTimeoutDefault;
    private Integer gitalyTimeoutFast;
    private Integer gitalyTimeoutMedium;
    private Boolean grafanaEnabled;
    private String grafanaUrl;
    private Integer graphqlParticipantFieldsRequestLimit;
    private Boolean gravatarEnabled;
    private Boolean helpPageHideCommercialContent;
    private String helpPageSupportUrl;
    private String helpPageDocumentationBaseUrl;
    private String helpPageText;
    private String homePageUrl;
    private Boolean housekeepingEnabled;
    private Integer housekeepingFullRepackPeriod;
    private Integer housekeepingGcPeriod;
    private Integer housekeepingIncrementalRepackPeriod;
    private Integer housekeepingOptimizeRepositoryPeriod;
    private Boolean htmlEmailsEnabled;
    private List<GitLabSettingsUpdateImportSource> importSources;
    private Integer importJobsConcurrencyLimit;
    private Boolean invisibleCaptchaEnabled;
    private Integer metricsMethodCallThreshold;
    private Integer notesUpdateLimit;
    private Integer notesCreateLimit;
    private String notesCreateLimitAllowlistRaw;
    private String o11yProvisionerApiKey;
    private String o11yProvisionerUrl;
    private Integer pagesDomainCreateLimit;
    private Integer pagesDomainVerifyLimit;
    private Integer pagesDeploymentsApiLimit;
    private Boolean pagesDomainVerificationEnabled;
    private Boolean pagesUniqueDomainDefaultEnabled;
    private String pagesExtraDeploymentsDefaultExpirySeconds;
    private Boolean passwordAuthenticationEnabled;
    private Boolean passwordAuthenticationEnabledForWeb;
    private Boolean passwordAuthenticationEnabledForGit;
    private Boolean passwordLowercaseRequired;
    private Boolean passwordNumberRequired;
    private Boolean passwordSymbolRequired;
    private Boolean passwordUppercaseRequired;
    private Boolean signinEnabled;
    private String performanceBarAllowedGroupId;
    private String performanceBarAllowedGroupPath;
    private String performanceBarEnabled;
    private String personalAccessTokenPrefix;
    private Boolean requirePersonalAccessTokenExpiry;
    private Boolean requireTwoFactorAuthentication;
    private Boolean requireAdminApprovalAfterUserSignup;
    private Boolean requireAdminTwoFactorAuthentication;
    private Boolean requireEmailVerificationOnAccountLocked;
    private Boolean requireShaForMerge;
    private Boolean krokiEnabled;
    private String krokiUrl;
    private Boolean krokiDiagramProxyEnabled;
    private Map<String, Object> krokiFormats;
    private Boolean plantumlEnabled;
    private String plantumlUrl;
    private Boolean plantumlDiagramProxyEnabled;
    private Boolean diagramsnetEnabled;
    private String diagramsnetUrl;
    private Double pollingIntervalMultiplier;
    private Boolean prometheusMetricsEnabled;
    private Integer pushEventHooksLimit;
    private Integer pushEventActivitiesLimit;
    private Boolean recaptchaEnabled;
    private String recaptchaSiteKey;
    private String recaptchaPrivateKey;
    private Boolean loginRecaptchaProtectionEnabled;
    private Boolean repositoryChecksEnabled;
    private Map<String, Integer> repositoryStoragesWeighted;
    private Integer repositorySizeLimit;
    private Integer twoFactorGracePeriod;
    private List<String> restrictedVisibilityLevels;
    private Integer sessionExpireDelay;
    private Boolean sessionExpireFromInit;
    private Boolean sharedRunnersEnabled;
    private String sharedRunnersText;
    private Integer sharedRunnersMinutes;
    private List<String> validRunnerRegistrars;
    private Boolean signupEnabled;
    private Boolean sourcegraphEnabled;
    private Boolean sourcegraphPublicOnly;
    private String sourcegraphUrl;
    private Boolean spamCheckEndpointEnabled;
    private String spamCheckEndpointUrl;
    private String spamCheckApiKey;
    private Integer terminalMaxSessionTime;
    private Boolean usagePingEnabled;
    private String usagePingGenerationEnabled;
    private String usagePingFeaturesEnabled;

    private GitLabSettingsUpdateOtherBuilder() {}

    public static GitLabSettingsUpdateOtherBuilder builder() {
        return new GitLabSettingsUpdateOtherBuilder();
    }

    public static GitLabSettingsUpdateOtherBuilder builder(final GitLabSettingsUpdateOther from) {
        return new GitLabSettingsUpdateOtherBuilder()
                .adminMode(from.adminMode())
                .adminNotificationEmail(from.adminNotificationEmail())
                .abuseNotificationEmail(from.abuseNotificationEmail())
                .afterSignUpText(from.afterSignUpText())
                .afterSignOutPath(from.afterSignOutPath())
                .akismetEnabled(from.akismetEnabled())
                .akismetApiKey(from.akismetApiKey())
                .assetProxyEnabled(from.assetProxyEnabled())
                .assetProxyUrl(from.assetProxyUrl())
                .assetProxySecretKey(from.assetProxySecretKey())
                .assetProxyWhitelist(from.assetProxyWhitelist())
                .assetProxyAllowlist(from.assetProxyAllowlist())
                .authnDataRetentionCleanupEnabled(from.authnDataRetentionCleanupEnabled())
                .containerRegistryTokenExpireDelay(from.containerRegistryTokenExpireDelay())
                .containerExpirationPoliciesEnableHistoricEntries(from.containerExpirationPoliciesEnableHistoricEntries())
                .containerRegistryCleanupTagsServiceMaxListSize(from.containerRegistryCleanupTagsServiceMaxListSize())
                .containerRegistryDeleteTagsServiceTimeout(from.containerRegistryDeleteTagsServiceTimeout())
                .containerRegistryExpirationPoliciesCaching(from.containerRegistryExpirationPoliciesCaching())
                .containerRegistryExpirationPoliciesWorkerCapacity(from.containerRegistryExpirationPoliciesWorkerCapacity())
                .oauthAccessTokenExpiresIn(from.oauthAccessTokenExpiresIn())
                .decompressArchiveFileTimeout(from.decompressArchiveFileTimeout())
                .dependencyManagementSettings(from.dependencyManagementSettings())
                .dependencyFirewallPoliciesPerConfigurationLimit(from.dependencyFirewallPoliciesPerConfigurationLimit())
                .dependencyScanningSbomScanApiDownloadLimit(from.dependencyScanningSbomScanApiDownloadLimit())
                .dependencyScanningSbomScanApiUploadLimit(from.dependencyScanningSbomScanApiUploadLimit())
                .disableAdminOauthScopes(from.disableAdminOauthScopes())
                .disableFeedToken(from.disableFeedToken())
                .disablePasswordAuthenticationForUsersWithSsoIdentities(from.disablePasswordAuthenticationForUsersWithSsoIdentities())
                .disablePersonalAccessTokens(from.disablePersonalAccessTokens())
                .disableOverridingApproversPerMergeRequest(from.disableOverridingApproversPerMergeRequest())
                .disableInviteMembers(from.disableInviteMembers())
                .disabledOauthSignInSources(from.disabledOauthSignInSources())
                .disabledDirectCodeSuggestions(from.disabledDirectCodeSuggestions())
                .discussionsResolveLimit(from.discussionsResolveLimit())
                .draftNotesCreateLimit(from.draftNotesCreateLimit())
                .domainDenylistEnabled(from.domainDenylistEnabled())
                .domainDenylist(from.domainDenylist())
                .domainAllowlist(from.domainAllowlist())
                .domainDenylistRaw(from.domainDenylistRaw())
                .domainAllowlistRaw(from.domainAllowlistRaw())
                .outboundLocalRequestsWhitelist(from.outboundLocalRequestsWhitelist())
                .outboundLocalRequestsAllowlistRaw(from.outboundLocalRequestsAllowlistRaw())
                .emailOtpEnabled(from.emailOtpEnabled())
                .emailAuthorInBody(from.emailAuthorInBody())
                .emailConfirmationSetting(from.emailConfirmationSetting())
                .emailRestrictions(from.emailRestrictions())
                .emailRestrictionsEnabled(from.emailRestrictionsEnabled())
                .emailAdditionalText(from.emailAdditionalText())
                .environmentDeleteRowsLimitPerUser(from.environmentDeleteRowsLimitPerUser())
                .iframeRenderingEnabled(from.iframeRenderingEnabled())
                .iframeRenderingAllowlist(from.iframeRenderingAllowlist())
                .iframeRenderingAllowlistRaw(from.iframeRenderingAllowlistRaw())
                .eksIntegrationEnabled(from.eksIntegrationEnabled())
                .eksAccountId(from.eksAccountId())
                .eksAccessKeyId(from.eksAccessKeyId())
                .eksSecretAccessKey(from.eksSecretAccessKey())
                .enabledGitAccessProtocol(from.enabledGitAccessProtocol())
                .enabledExpandedLogging(from.enabledExpandedLogging())
                .gitpodEnabled(from.gitpodEnabled())
                .gitpodUrl(from.gitpodUrl())
                .gitalyTimeoutDefault(from.gitalyTimeoutDefault())
                .gitalyTimeoutFast(from.gitalyTimeoutFast())
                .gitalyTimeoutMedium(from.gitalyTimeoutMedium())
                .grafanaEnabled(from.grafanaEnabled())
                .grafanaUrl(from.grafanaUrl())
                .graphqlParticipantFieldsRequestLimit(from.graphqlParticipantFieldsRequestLimit())
                .gravatarEnabled(from.gravatarEnabled())
                .helpPageHideCommercialContent(from.helpPageHideCommercialContent())
                .helpPageSupportUrl(from.helpPageSupportUrl())
                .helpPageDocumentationBaseUrl(from.helpPageDocumentationBaseUrl())
                .helpPageText(from.helpPageText())
                .homePageUrl(from.homePageUrl())
                .housekeepingEnabled(from.housekeepingEnabled())
                .housekeepingFullRepackPeriod(from.housekeepingFullRepackPeriod())
                .housekeepingGcPeriod(from.housekeepingGcPeriod())
                .housekeepingIncrementalRepackPeriod(from.housekeepingIncrementalRepackPeriod())
                .housekeepingOptimizeRepositoryPeriod(from.housekeepingOptimizeRepositoryPeriod())
                .htmlEmailsEnabled(from.htmlEmailsEnabled())
                .importSources(from.importSources())
                .importJobsConcurrencyLimit(from.importJobsConcurrencyLimit())
                .invisibleCaptchaEnabled(from.invisibleCaptchaEnabled())
                .metricsMethodCallThreshold(from.metricsMethodCallThreshold())
                .notesUpdateLimit(from.notesUpdateLimit())
                .notesCreateLimit(from.notesCreateLimit())
                .notesCreateLimitAllowlistRaw(from.notesCreateLimitAllowlistRaw())
                .o11yProvisionerApiKey(from.o11yProvisionerApiKey())
                .o11yProvisionerUrl(from.o11yProvisionerUrl())
                .pagesDomainCreateLimit(from.pagesDomainCreateLimit())
                .pagesDomainVerifyLimit(from.pagesDomainVerifyLimit())
                .pagesDeploymentsApiLimit(from.pagesDeploymentsApiLimit())
                .pagesDomainVerificationEnabled(from.pagesDomainVerificationEnabled())
                .pagesUniqueDomainDefaultEnabled(from.pagesUniqueDomainDefaultEnabled())
                .pagesExtraDeploymentsDefaultExpirySeconds(from.pagesExtraDeploymentsDefaultExpirySeconds())
                .passwordAuthenticationEnabled(from.passwordAuthenticationEnabled())
                .passwordAuthenticationEnabledForWeb(from.passwordAuthenticationEnabledForWeb())
                .passwordAuthenticationEnabledForGit(from.passwordAuthenticationEnabledForGit())
                .passwordLowercaseRequired(from.passwordLowercaseRequired())
                .passwordNumberRequired(from.passwordNumberRequired())
                .passwordSymbolRequired(from.passwordSymbolRequired())
                .passwordUppercaseRequired(from.passwordUppercaseRequired())
                .signinEnabled(from.signinEnabled())
                .performanceBarAllowedGroupId(from.performanceBarAllowedGroupId())
                .performanceBarAllowedGroupPath(from.performanceBarAllowedGroupPath())
                .performanceBarEnabled(from.performanceBarEnabled())
                .personalAccessTokenPrefix(from.personalAccessTokenPrefix())
                .requirePersonalAccessTokenExpiry(from.requirePersonalAccessTokenExpiry())
                .requireTwoFactorAuthentication(from.requireTwoFactorAuthentication())
                .requireAdminApprovalAfterUserSignup(from.requireAdminApprovalAfterUserSignup())
                .requireAdminTwoFactorAuthentication(from.requireAdminTwoFactorAuthentication())
                .requireEmailVerificationOnAccountLocked(from.requireEmailVerificationOnAccountLocked())
                .requireShaForMerge(from.requireShaForMerge())
                .krokiEnabled(from.krokiEnabled())
                .krokiUrl(from.krokiUrl())
                .krokiDiagramProxyEnabled(from.krokiDiagramProxyEnabled())
                .krokiFormats(from.krokiFormats())
                .plantumlEnabled(from.plantumlEnabled())
                .plantumlUrl(from.plantumlUrl())
                .plantumlDiagramProxyEnabled(from.plantumlDiagramProxyEnabled())
                .diagramsnetEnabled(from.diagramsnetEnabled())
                .diagramsnetUrl(from.diagramsnetUrl())
                .pollingIntervalMultiplier(from.pollingIntervalMultiplier())
                .prometheusMetricsEnabled(from.prometheusMetricsEnabled())
                .pushEventHooksLimit(from.pushEventHooksLimit())
                .pushEventActivitiesLimit(from.pushEventActivitiesLimit())
                .recaptchaEnabled(from.recaptchaEnabled())
                .recaptchaSiteKey(from.recaptchaSiteKey())
                .recaptchaPrivateKey(from.recaptchaPrivateKey())
                .loginRecaptchaProtectionEnabled(from.loginRecaptchaProtectionEnabled())
                .repositoryChecksEnabled(from.repositoryChecksEnabled())
                .repositoryStoragesWeighted(from.repositoryStoragesWeighted())
                .repositorySizeLimit(from.repositorySizeLimit())
                .twoFactorGracePeriod(from.twoFactorGracePeriod())
                .restrictedVisibilityLevels(from.restrictedVisibilityLevels())
                .sessionExpireDelay(from.sessionExpireDelay())
                .sessionExpireFromInit(from.sessionExpireFromInit())
                .sharedRunnersEnabled(from.sharedRunnersEnabled())
                .sharedRunnersText(from.sharedRunnersText())
                .sharedRunnersMinutes(from.sharedRunnersMinutes())
                .validRunnerRegistrars(from.validRunnerRegistrars())
                .signupEnabled(from.signupEnabled())
                .sourcegraphEnabled(from.sourcegraphEnabled())
                .sourcegraphPublicOnly(from.sourcegraphPublicOnly())
                .sourcegraphUrl(from.sourcegraphUrl())
                .spamCheckEndpointEnabled(from.spamCheckEndpointEnabled())
                .spamCheckEndpointUrl(from.spamCheckEndpointUrl())
                .spamCheckApiKey(from.spamCheckApiKey())
                .terminalMaxSessionTime(from.terminalMaxSessionTime())
                .usagePingEnabled(from.usagePingEnabled())
                .usagePingGenerationEnabled(from.usagePingGenerationEnabled())
                .usagePingFeaturesEnabled(from.usagePingFeaturesEnabled());
    }

    public GitLabSettingsUpdateOtherBuilder adminMode(final Boolean adminMode) {
        this.adminMode = adminMode;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder adminNotificationEmail(final String adminNotificationEmail) {
        this.adminNotificationEmail = adminNotificationEmail;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder abuseNotificationEmail(final String abuseNotificationEmail) {
        this.abuseNotificationEmail = abuseNotificationEmail;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder afterSignUpText(final String afterSignUpText) {
        this.afterSignUpText = afterSignUpText;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder afterSignOutPath(final String afterSignOutPath) {
        this.afterSignOutPath = afterSignOutPath;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder akismetEnabled(final Boolean akismetEnabled) {
        this.akismetEnabled = akismetEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder akismetApiKey(final String akismetApiKey) {
        this.akismetApiKey = akismetApiKey;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder assetProxyEnabled(final Boolean assetProxyEnabled) {
        this.assetProxyEnabled = assetProxyEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder assetProxyUrl(final String assetProxyUrl) {
        this.assetProxyUrl = assetProxyUrl;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder assetProxySecretKey(final String assetProxySecretKey) {
        this.assetProxySecretKey = assetProxySecretKey;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder assetProxyWhitelist(final List<String> assetProxyWhitelist) {
        this.assetProxyWhitelist = assetProxyWhitelist;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder assetProxyAllowlist(final List<String> assetProxyAllowlist) {
        this.assetProxyAllowlist = assetProxyAllowlist;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder authnDataRetentionCleanupEnabled(final Boolean authnDataRetentionCleanupEnabled) {
        this.authnDataRetentionCleanupEnabled = authnDataRetentionCleanupEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder containerRegistryTokenExpireDelay(final Integer containerRegistryTokenExpireDelay) {
        this.containerRegistryTokenExpireDelay = containerRegistryTokenExpireDelay;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder containerExpirationPoliciesEnableHistoricEntries(final Boolean containerExpirationPoliciesEnableHistoricEntries) {
        this.containerExpirationPoliciesEnableHistoricEntries = containerExpirationPoliciesEnableHistoricEntries;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder containerRegistryCleanupTagsServiceMaxListSize(final Long containerRegistryCleanupTagsServiceMaxListSize) {
        this.containerRegistryCleanupTagsServiceMaxListSize = containerRegistryCleanupTagsServiceMaxListSize;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder containerRegistryDeleteTagsServiceTimeout(final Integer containerRegistryDeleteTagsServiceTimeout) {
        this.containerRegistryDeleteTagsServiceTimeout = containerRegistryDeleteTagsServiceTimeout;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder containerRegistryExpirationPoliciesCaching(final Boolean containerRegistryExpirationPoliciesCaching) {
        this.containerRegistryExpirationPoliciesCaching = containerRegistryExpirationPoliciesCaching;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder containerRegistryExpirationPoliciesWorkerCapacity(final Integer containerRegistryExpirationPoliciesWorkerCapacity) {
        this.containerRegistryExpirationPoliciesWorkerCapacity = containerRegistryExpirationPoliciesWorkerCapacity;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder oauthAccessTokenExpiresIn(final OptionalNull<Integer> oauthAccessTokenExpiresIn) {
        this.oauthAccessTokenExpiresIn = oauthAccessTokenExpiresIn;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder decompressArchiveFileTimeout(final Integer decompressArchiveFileTimeout) {
        this.decompressArchiveFileTimeout = decompressArchiveFileTimeout;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder dependencyManagementSettings(final GitLabSettingsUpdateDependencyManagementSettings dependencyManagementSettings) {
        this.dependencyManagementSettings = dependencyManagementSettings;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder dependencyFirewallPoliciesPerConfigurationLimit(final Integer dependencyFirewallPoliciesPerConfigurationLimit) {
        this.dependencyFirewallPoliciesPerConfigurationLimit = dependencyFirewallPoliciesPerConfigurationLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder dependencyScanningSbomScanApiDownloadLimit(final Integer dependencyScanningSbomScanApiDownloadLimit) {
        this.dependencyScanningSbomScanApiDownloadLimit = dependencyScanningSbomScanApiDownloadLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder dependencyScanningSbomScanApiUploadLimit(final Integer dependencyScanningSbomScanApiUploadLimit) {
        this.dependencyScanningSbomScanApiUploadLimit = dependencyScanningSbomScanApiUploadLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder disableAdminOauthScopes(final Boolean disableAdminOauthScopes) {
        this.disableAdminOauthScopes = disableAdminOauthScopes;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder disableFeedToken(final Boolean disableFeedToken) {
        this.disableFeedToken = disableFeedToken;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder disablePasswordAuthenticationForUsersWithSsoIdentities(final Boolean disablePasswordAuthenticationForUsersWithSsoIdentities) {
        this.disablePasswordAuthenticationForUsersWithSsoIdentities = disablePasswordAuthenticationForUsersWithSsoIdentities;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder disablePersonalAccessTokens(final Boolean disablePersonalAccessTokens) {
        this.disablePersonalAccessTokens = disablePersonalAccessTokens;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder disableOverridingApproversPerMergeRequest(final Boolean disableOverridingApproversPerMergeRequest) {
        this.disableOverridingApproversPerMergeRequest = disableOverridingApproversPerMergeRequest;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder disableInviteMembers(final Boolean disableInviteMembers) {
        this.disableInviteMembers = disableInviteMembers;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder disabledOauthSignInSources(final List<String> disabledOauthSignInSources) {
        this.disabledOauthSignInSources = disabledOauthSignInSources;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder disabledDirectCodeSuggestions(final Boolean disabledDirectCodeSuggestions) {
        this.disabledDirectCodeSuggestions = disabledDirectCodeSuggestions;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder discussionsResolveLimit(final Integer discussionsResolveLimit) {
        this.discussionsResolveLimit = discussionsResolveLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder draftNotesCreateLimit(final Integer draftNotesCreateLimit) {
        this.draftNotesCreateLimit = draftNotesCreateLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder domainDenylistEnabled(final Boolean domainDenylistEnabled) {
        this.domainDenylistEnabled = domainDenylistEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder domainDenylist(final List<String> domainDenylist) {
        this.domainDenylist = domainDenylist;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder domainAllowlist(final List<String> domainAllowlist) {
        this.domainAllowlist = domainAllowlist;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder domainDenylistRaw(final String domainDenylistRaw) {
        this.domainDenylistRaw = domainDenylistRaw;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder domainAllowlistRaw(final String domainAllowlistRaw) {
        this.domainAllowlistRaw = domainAllowlistRaw;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder outboundLocalRequestsWhitelist(final List<String> outboundLocalRequestsWhitelist) {
        this.outboundLocalRequestsWhitelist = outboundLocalRequestsWhitelist;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder outboundLocalRequestsAllowlistRaw(final String outboundLocalRequestsAllowlistRaw) {
        this.outboundLocalRequestsAllowlistRaw = outboundLocalRequestsAllowlistRaw;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder emailOtpEnabled(final Boolean emailOtpEnabled) {
        this.emailOtpEnabled = emailOtpEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder emailAuthorInBody(final Boolean emailAuthorInBody) {
        this.emailAuthorInBody = emailAuthorInBody;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder emailConfirmationSetting(final GitLabSettingsUpdateEmailConfirmationSetting emailConfirmationSetting) {
        this.emailConfirmationSetting = emailConfirmationSetting;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder emailRestrictions(final String emailRestrictions) {
        this.emailRestrictions = emailRestrictions;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder emailRestrictionsEnabled(final Boolean emailRestrictionsEnabled) {
        this.emailRestrictionsEnabled = emailRestrictionsEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder emailAdditionalText(final String emailAdditionalText) {
        this.emailAdditionalText = emailAdditionalText;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder environmentDeleteRowsLimitPerUser(final Integer environmentDeleteRowsLimitPerUser) {
        this.environmentDeleteRowsLimitPerUser = environmentDeleteRowsLimitPerUser;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder iframeRenderingEnabled(final Boolean iframeRenderingEnabled) {
        this.iframeRenderingEnabled = iframeRenderingEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder iframeRenderingAllowlist(final List<String> iframeRenderingAllowlist) {
        this.iframeRenderingAllowlist = iframeRenderingAllowlist;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder iframeRenderingAllowlistRaw(final String iframeRenderingAllowlistRaw) {
        this.iframeRenderingAllowlistRaw = iframeRenderingAllowlistRaw;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder eksIntegrationEnabled(final Boolean eksIntegrationEnabled) {
        this.eksIntegrationEnabled = eksIntegrationEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder eksAccountId(final String eksAccountId) {
        this.eksAccountId = eksAccountId;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder eksAccessKeyId(final String eksAccessKeyId) {
        this.eksAccessKeyId = eksAccessKeyId;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder eksSecretAccessKey(final String eksSecretAccessKey) {
        this.eksSecretAccessKey = eksSecretAccessKey;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder enabledGitAccessProtocol(final GitLabSettingsUpdateEnabledGitAccessProtocol enabledGitAccessProtocol) {
        this.enabledGitAccessProtocol = enabledGitAccessProtocol;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder enabledExpandedLogging(final String enabledExpandedLogging) {
        this.enabledExpandedLogging = enabledExpandedLogging;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder gitpodEnabled(final Boolean gitpodEnabled) {
        this.gitpodEnabled = gitpodEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder gitpodUrl(final String gitpodUrl) {
        this.gitpodUrl = gitpodUrl;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder gitalyTimeoutDefault(final Integer gitalyTimeoutDefault) {
        this.gitalyTimeoutDefault = gitalyTimeoutDefault;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder gitalyTimeoutFast(final Integer gitalyTimeoutFast) {
        this.gitalyTimeoutFast = gitalyTimeoutFast;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder gitalyTimeoutMedium(final Integer gitalyTimeoutMedium) {
        this.gitalyTimeoutMedium = gitalyTimeoutMedium;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder grafanaEnabled(final Boolean grafanaEnabled) {
        this.grafanaEnabled = grafanaEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder grafanaUrl(final String grafanaUrl) {
        this.grafanaUrl = grafanaUrl;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder graphqlParticipantFieldsRequestLimit(final Integer graphqlParticipantFieldsRequestLimit) {
        this.graphqlParticipantFieldsRequestLimit = graphqlParticipantFieldsRequestLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder gravatarEnabled(final Boolean gravatarEnabled) {
        this.gravatarEnabled = gravatarEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder helpPageHideCommercialContent(final Boolean helpPageHideCommercialContent) {
        this.helpPageHideCommercialContent = helpPageHideCommercialContent;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder helpPageSupportUrl(final String helpPageSupportUrl) {
        this.helpPageSupportUrl = helpPageSupportUrl;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder helpPageDocumentationBaseUrl(final String helpPageDocumentationBaseUrl) {
        this.helpPageDocumentationBaseUrl = helpPageDocumentationBaseUrl;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder helpPageText(final String helpPageText) {
        this.helpPageText = helpPageText;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder homePageUrl(final String homePageUrl) {
        this.homePageUrl = homePageUrl;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder housekeepingEnabled(final Boolean housekeepingEnabled) {
        this.housekeepingEnabled = housekeepingEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder housekeepingFullRepackPeriod(final Integer housekeepingFullRepackPeriod) {
        this.housekeepingFullRepackPeriod = housekeepingFullRepackPeriod;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder housekeepingGcPeriod(final Integer housekeepingGcPeriod) {
        this.housekeepingGcPeriod = housekeepingGcPeriod;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder housekeepingIncrementalRepackPeriod(final Integer housekeepingIncrementalRepackPeriod) {
        this.housekeepingIncrementalRepackPeriod = housekeepingIncrementalRepackPeriod;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder housekeepingOptimizeRepositoryPeriod(final Integer housekeepingOptimizeRepositoryPeriod) {
        this.housekeepingOptimizeRepositoryPeriod = housekeepingOptimizeRepositoryPeriod;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder htmlEmailsEnabled(final Boolean htmlEmailsEnabled) {
        this.htmlEmailsEnabled = htmlEmailsEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder importSources(final List<GitLabSettingsUpdateImportSource> importSources) {
        this.importSources = importSources;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder importJobsConcurrencyLimit(final Integer importJobsConcurrencyLimit) {
        this.importJobsConcurrencyLimit = importJobsConcurrencyLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder invisibleCaptchaEnabled(final Boolean invisibleCaptchaEnabled) {
        this.invisibleCaptchaEnabled = invisibleCaptchaEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder metricsMethodCallThreshold(final Integer metricsMethodCallThreshold) {
        this.metricsMethodCallThreshold = metricsMethodCallThreshold;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder notesUpdateLimit(final Integer notesUpdateLimit) {
        this.notesUpdateLimit = notesUpdateLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder notesCreateLimit(final Integer notesCreateLimit) {
        this.notesCreateLimit = notesCreateLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder notesCreateLimitAllowlistRaw(final String notesCreateLimitAllowlistRaw) {
        this.notesCreateLimitAllowlistRaw = notesCreateLimitAllowlistRaw;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder o11yProvisionerApiKey(final String o11yProvisionerApiKey) {
        this.o11yProvisionerApiKey = o11yProvisionerApiKey;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder o11yProvisionerUrl(final String o11yProvisionerUrl) {
        this.o11yProvisionerUrl = o11yProvisionerUrl;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder pagesDomainCreateLimit(final Integer pagesDomainCreateLimit) {
        this.pagesDomainCreateLimit = pagesDomainCreateLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder pagesDomainVerifyLimit(final Integer pagesDomainVerifyLimit) {
        this.pagesDomainVerifyLimit = pagesDomainVerifyLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder pagesDeploymentsApiLimit(final Integer pagesDeploymentsApiLimit) {
        this.pagesDeploymentsApiLimit = pagesDeploymentsApiLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder pagesDomainVerificationEnabled(final Boolean pagesDomainVerificationEnabled) {
        this.pagesDomainVerificationEnabled = pagesDomainVerificationEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder pagesUniqueDomainDefaultEnabled(final Boolean pagesUniqueDomainDefaultEnabled) {
        this.pagesUniqueDomainDefaultEnabled = pagesUniqueDomainDefaultEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder pagesExtraDeploymentsDefaultExpirySeconds(final String pagesExtraDeploymentsDefaultExpirySeconds) {
        this.pagesExtraDeploymentsDefaultExpirySeconds = pagesExtraDeploymentsDefaultExpirySeconds;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder passwordAuthenticationEnabled(final Boolean passwordAuthenticationEnabled) {
        this.passwordAuthenticationEnabled = passwordAuthenticationEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder passwordAuthenticationEnabledForWeb(final Boolean passwordAuthenticationEnabledForWeb) {
        this.passwordAuthenticationEnabledForWeb = passwordAuthenticationEnabledForWeb;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder passwordAuthenticationEnabledForGit(final Boolean passwordAuthenticationEnabledForGit) {
        this.passwordAuthenticationEnabledForGit = passwordAuthenticationEnabledForGit;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder passwordLowercaseRequired(final Boolean passwordLowercaseRequired) {
        this.passwordLowercaseRequired = passwordLowercaseRequired;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder passwordNumberRequired(final Boolean passwordNumberRequired) {
        this.passwordNumberRequired = passwordNumberRequired;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder passwordSymbolRequired(final Boolean passwordSymbolRequired) {
        this.passwordSymbolRequired = passwordSymbolRequired;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder passwordUppercaseRequired(final Boolean passwordUppercaseRequired) {
        this.passwordUppercaseRequired = passwordUppercaseRequired;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder signinEnabled(final Boolean signinEnabled) {
        this.signinEnabled = signinEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder performanceBarAllowedGroupId(final String performanceBarAllowedGroupId) {
        this.performanceBarAllowedGroupId = performanceBarAllowedGroupId;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder performanceBarAllowedGroupPath(final String performanceBarAllowedGroupPath) {
        this.performanceBarAllowedGroupPath = performanceBarAllowedGroupPath;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder performanceBarEnabled(final String performanceBarEnabled) {
        this.performanceBarEnabled = performanceBarEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder personalAccessTokenPrefix(final String personalAccessTokenPrefix) {
        this.personalAccessTokenPrefix = personalAccessTokenPrefix;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder requirePersonalAccessTokenExpiry(final Boolean requirePersonalAccessTokenExpiry) {
        this.requirePersonalAccessTokenExpiry = requirePersonalAccessTokenExpiry;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder requireTwoFactorAuthentication(final Boolean requireTwoFactorAuthentication) {
        this.requireTwoFactorAuthentication = requireTwoFactorAuthentication;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder requireAdminApprovalAfterUserSignup(final Boolean requireAdminApprovalAfterUserSignup) {
        this.requireAdminApprovalAfterUserSignup = requireAdminApprovalAfterUserSignup;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder requireAdminTwoFactorAuthentication(final Boolean requireAdminTwoFactorAuthentication) {
        this.requireAdminTwoFactorAuthentication = requireAdminTwoFactorAuthentication;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder requireEmailVerificationOnAccountLocked(final Boolean requireEmailVerificationOnAccountLocked) {
        this.requireEmailVerificationOnAccountLocked = requireEmailVerificationOnAccountLocked;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder requireShaForMerge(final Boolean requireShaForMerge) {
        this.requireShaForMerge = requireShaForMerge;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder krokiEnabled(final Boolean krokiEnabled) {
        this.krokiEnabled = krokiEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder krokiUrl(final String krokiUrl) {
        this.krokiUrl = krokiUrl;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder krokiDiagramProxyEnabled(final Boolean krokiDiagramProxyEnabled) {
        this.krokiDiagramProxyEnabled = krokiDiagramProxyEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder krokiFormats(final Map<String, Object> krokiFormats) {
        this.krokiFormats = krokiFormats;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder plantumlEnabled(final Boolean plantumlEnabled) {
        this.plantumlEnabled = plantumlEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder plantumlUrl(final String plantumlUrl) {
        this.plantumlUrl = plantumlUrl;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder plantumlDiagramProxyEnabled(final Boolean plantumlDiagramProxyEnabled) {
        this.plantumlDiagramProxyEnabled = plantumlDiagramProxyEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder diagramsnetEnabled(final Boolean diagramsnetEnabled) {
        this.diagramsnetEnabled = diagramsnetEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder diagramsnetUrl(final String diagramsnetUrl) {
        this.diagramsnetUrl = diagramsnetUrl;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder pollingIntervalMultiplier(final Double pollingIntervalMultiplier) {
        this.pollingIntervalMultiplier = pollingIntervalMultiplier;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder prometheusMetricsEnabled(final Boolean prometheusMetricsEnabled) {
        this.prometheusMetricsEnabled = prometheusMetricsEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder pushEventHooksLimit(final Integer pushEventHooksLimit) {
        this.pushEventHooksLimit = pushEventHooksLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder pushEventActivitiesLimit(final Integer pushEventActivitiesLimit) {
        this.pushEventActivitiesLimit = pushEventActivitiesLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder recaptchaEnabled(final Boolean recaptchaEnabled) {
        this.recaptchaEnabled = recaptchaEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder recaptchaSiteKey(final String recaptchaSiteKey) {
        this.recaptchaSiteKey = recaptchaSiteKey;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder recaptchaPrivateKey(final String recaptchaPrivateKey) {
        this.recaptchaPrivateKey = recaptchaPrivateKey;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder loginRecaptchaProtectionEnabled(final Boolean loginRecaptchaProtectionEnabled) {
        this.loginRecaptchaProtectionEnabled = loginRecaptchaProtectionEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder repositoryChecksEnabled(final Boolean repositoryChecksEnabled) {
        this.repositoryChecksEnabled = repositoryChecksEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder repositoryStoragesWeighted(final Map<String, Integer> repositoryStoragesWeighted) {
        this.repositoryStoragesWeighted = repositoryStoragesWeighted;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder repositorySizeLimit(final Integer repositorySizeLimit) {
        this.repositorySizeLimit = repositorySizeLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder twoFactorGracePeriod(final Integer twoFactorGracePeriod) {
        this.twoFactorGracePeriod = twoFactorGracePeriod;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder restrictedVisibilityLevels(final List<String> restrictedVisibilityLevels) {
        this.restrictedVisibilityLevels = restrictedVisibilityLevels;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder sessionExpireDelay(final Integer sessionExpireDelay) {
        this.sessionExpireDelay = sessionExpireDelay;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder sessionExpireFromInit(final Boolean sessionExpireFromInit) {
        this.sessionExpireFromInit = sessionExpireFromInit;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder sharedRunnersEnabled(final Boolean sharedRunnersEnabled) {
        this.sharedRunnersEnabled = sharedRunnersEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder sharedRunnersText(final String sharedRunnersText) {
        this.sharedRunnersText = sharedRunnersText;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder sharedRunnersMinutes(final Integer sharedRunnersMinutes) {
        this.sharedRunnersMinutes = sharedRunnersMinutes;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder validRunnerRegistrars(final List<String> validRunnerRegistrars) {
        this.validRunnerRegistrars = validRunnerRegistrars;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder signupEnabled(final Boolean signupEnabled) {
        this.signupEnabled = signupEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder sourcegraphEnabled(final Boolean sourcegraphEnabled) {
        this.sourcegraphEnabled = sourcegraphEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder sourcegraphPublicOnly(final Boolean sourcegraphPublicOnly) {
        this.sourcegraphPublicOnly = sourcegraphPublicOnly;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder sourcegraphUrl(final String sourcegraphUrl) {
        this.sourcegraphUrl = sourcegraphUrl;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder spamCheckEndpointEnabled(final Boolean spamCheckEndpointEnabled) {
        this.spamCheckEndpointEnabled = spamCheckEndpointEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder spamCheckEndpointUrl(final String spamCheckEndpointUrl) {
        this.spamCheckEndpointUrl = spamCheckEndpointUrl;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder spamCheckApiKey(final String spamCheckApiKey) {
        this.spamCheckApiKey = spamCheckApiKey;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder terminalMaxSessionTime(final Integer terminalMaxSessionTime) {
        this.terminalMaxSessionTime = terminalMaxSessionTime;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder usagePingEnabled(final Boolean usagePingEnabled) {
        this.usagePingEnabled = usagePingEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder usagePingGenerationEnabled(final String usagePingGenerationEnabled) {
        this.usagePingGenerationEnabled = usagePingGenerationEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherBuilder usagePingFeaturesEnabled(final String usagePingFeaturesEnabled) {
        this.usagePingFeaturesEnabled = usagePingFeaturesEnabled;
        return this;
    }

    public GitLabSettingsUpdateOther build() {
        return new GitLabSettingsUpdateOther(adminMode, adminNotificationEmail, abuseNotificationEmail, afterSignUpText, afterSignOutPath, akismetEnabled, akismetApiKey, assetProxyEnabled, assetProxyUrl, assetProxySecretKey, assetProxyWhitelist, assetProxyAllowlist, authnDataRetentionCleanupEnabled, containerRegistryTokenExpireDelay, containerExpirationPoliciesEnableHistoricEntries, containerRegistryCleanupTagsServiceMaxListSize, containerRegistryDeleteTagsServiceTimeout, containerRegistryExpirationPoliciesCaching, containerRegistryExpirationPoliciesWorkerCapacity, oauthAccessTokenExpiresIn, decompressArchiveFileTimeout, dependencyManagementSettings, dependencyFirewallPoliciesPerConfigurationLimit, dependencyScanningSbomScanApiDownloadLimit, dependencyScanningSbomScanApiUploadLimit, disableAdminOauthScopes, disableFeedToken, disablePasswordAuthenticationForUsersWithSsoIdentities, disablePersonalAccessTokens, disableOverridingApproversPerMergeRequest, disableInviteMembers, disabledOauthSignInSources, disabledDirectCodeSuggestions, discussionsResolveLimit, draftNotesCreateLimit, domainDenylistEnabled, domainDenylist, domainAllowlist, domainDenylistRaw, domainAllowlistRaw, outboundLocalRequestsWhitelist, outboundLocalRequestsAllowlistRaw, emailOtpEnabled, emailAuthorInBody, emailConfirmationSetting, emailRestrictions, emailRestrictionsEnabled, emailAdditionalText, environmentDeleteRowsLimitPerUser, iframeRenderingEnabled, iframeRenderingAllowlist, iframeRenderingAllowlistRaw, eksIntegrationEnabled, eksAccountId, eksAccessKeyId, eksSecretAccessKey, enabledGitAccessProtocol, enabledExpandedLogging, gitpodEnabled, gitpodUrl, gitalyTimeoutDefault, gitalyTimeoutFast, gitalyTimeoutMedium, grafanaEnabled, grafanaUrl, graphqlParticipantFieldsRequestLimit, gravatarEnabled, helpPageHideCommercialContent, helpPageSupportUrl, helpPageDocumentationBaseUrl, helpPageText, homePageUrl, housekeepingEnabled, housekeepingFullRepackPeriod, housekeepingGcPeriod, housekeepingIncrementalRepackPeriod, housekeepingOptimizeRepositoryPeriod, htmlEmailsEnabled, importSources, importJobsConcurrencyLimit, invisibleCaptchaEnabled, metricsMethodCallThreshold, notesUpdateLimit, notesCreateLimit, notesCreateLimitAllowlistRaw, o11yProvisionerApiKey, o11yProvisionerUrl, pagesDomainCreateLimit, pagesDomainVerifyLimit, pagesDeploymentsApiLimit, pagesDomainVerificationEnabled, pagesUniqueDomainDefaultEnabled, pagesExtraDeploymentsDefaultExpirySeconds, passwordAuthenticationEnabled, passwordAuthenticationEnabledForWeb, passwordAuthenticationEnabledForGit, passwordLowercaseRequired, passwordNumberRequired, passwordSymbolRequired, passwordUppercaseRequired, signinEnabled, performanceBarAllowedGroupId, performanceBarAllowedGroupPath, performanceBarEnabled, personalAccessTokenPrefix, requirePersonalAccessTokenExpiry, requireTwoFactorAuthentication, requireAdminApprovalAfterUserSignup, requireAdminTwoFactorAuthentication, requireEmailVerificationOnAccountLocked, requireShaForMerge, krokiEnabled, krokiUrl, krokiDiagramProxyEnabled, krokiFormats, plantumlEnabled, plantumlUrl, plantumlDiagramProxyEnabled, diagramsnetEnabled, diagramsnetUrl, pollingIntervalMultiplier, prometheusMetricsEnabled, pushEventHooksLimit, pushEventActivitiesLimit, recaptchaEnabled, recaptchaSiteKey, recaptchaPrivateKey, loginRecaptchaProtectionEnabled, repositoryChecksEnabled, repositoryStoragesWeighted, repositorySizeLimit, twoFactorGracePeriod, restrictedVisibilityLevels, sessionExpireDelay, sessionExpireFromInit, sharedRunnersEnabled, sharedRunnersText, sharedRunnersMinutes, validRunnerRegistrars, signupEnabled, sourcegraphEnabled, sourcegraphPublicOnly, sourcegraphUrl, spamCheckEndpointEnabled, spamCheckEndpointUrl, spamCheckApiKey, terminalMaxSessionTime, usagePingEnabled, usagePingGenerationEnabled, usagePingFeaturesEnabled);
    }
}
