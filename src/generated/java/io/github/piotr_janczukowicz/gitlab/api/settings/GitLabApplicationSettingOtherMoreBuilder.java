package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabApplicationSettingOtherMoreBuilder {

    private String pagesDomainVerifyLimit;
    private String pagesDeploymentsApiLimit;
    private String passwordAuthenticationEnabledForWeb;
    private String passwordAuthenticationEnabledForGit;
    private String passwordAuthenticationEnabled;
    private String passwordNumberRequired;
    private String passwordSymbolRequired;
    private String passwordUppercaseRequired;
    private String passwordLowercaseRequired;
    private String personalAccessTokenPrefix;
    private String instanceTokenPrefix;
    private String instanceLevelAiBetaFeaturesEnabled;
    private String krokiEnabled;
    private String krokiUrl;
    private Map<String, Object> krokiFormats;
    private String krokiDiagramProxyEnabled;
    private String plantumlEnabled;
    private String plantumlUrl;
    private String plantumlDiagramProxyEnabled;
    private String diagramsnetEnabled;
    private String diagramsnetUrl;
    private String pollingIntervalMultiplier;
    private String prometheusMetricsEnabled;
    private String recaptchaEnabled;
    private String recaptchaPrivateKey;
    private String recaptchaSiteKey;
    private String loginRecaptchaProtectionEnabled;
    private String receiveMaxInputSize;
    private String repositoryChecksEnabled;
    private String repositorySizeLimit;
    private Map<String, Object> repositoryStoragesWeighted;
    private String rememberMeEnabled;
    private List<String> restrictedVisibilityLevels;
    private String rsaKeyRestriction;
    private String sessionExpireDelay;
    private String sessionExpireFromInit;
    private String sharedRunnersEnabled;
    private String sharedRunnersText;
    private String sharedRunnersMinutes;
    private Map<String, Object> signInRestrictions;
    private String signupEnabled;
    private String silentModeEnabled;
    private String silentAdminExportsEnabled;
    private String slackAppEnabled;
    private String slackAppId;
    private String slackAppSecret;
    private String slackAppSigningSecret;
    private String slackAppVerificationToken;
    private String sourcegraphEnabled;
    private String sourcegraphUrl;
    private String sourcegraphPublicOnly;
    private String spamCheckEndpointEnabled;
    private String spamCheckEndpointUrl;
    private String spamCheckApiKey;
    private String terminalMaxSessionTime;
    private String terms;
    private String terraformStateEncryptionEnabled;
    private String topLevelGroupCreationEnabled;
    private String protectedPathsRaw;
    private String protectedPathsForGetRequestRaw;
    private String protectedCiVariables;
    private String protectedBranchWriteLimit;
    private String timeTrackingLimitToHours;
    private String twoFactorGracePeriod;
    private String updateRunnerVersionsEnabled;
    private String uniqueIpsLimitEnabled;
    private String uniqueIpsLimitPerUser;
    private String uniqueIpsLimitTimeWindow;
    private String usagePingEnabled;
    private String usagePingGenerationEnabled;
    private String usagePingFeaturesEnabled;
    private String useClickhouseForAnalytics;
    private Boolean useNatsForAuditStreaming;
    private String versionCheckEnabled;
    private String diffMaxPatchBytes;
    private String diffMaxFiles;
    private String diffMaxLines;
    private String diffMaxVersions;
    private String diffMaxCommits;
    private String commitEmailHostname;
    private String localMarkdownVersion;
    private String mailgunSigningKey;
    private String mailgunEventsEnabled;
    private String snowplowCollectorHostname;
    private String snowplowCookieDomain;
    private String snowplowDatabaseCollectorHostname;
    private String snowplowEnabled;
    private String snowplowAppId;
    private String gitlabProductUsageDataEnabled;
    private String gitlabDedicatedInstance;
    private String gitlabEnvironmentToolkitInstance;
    private String gitlabShellOperationLimit;
    private String gitlabShellOperationPerActorLimit;
    private String gitlabProductUsageDataSource;
    private String pushEventHooksLimit;
    private String pushEventActivitiesLimit;
    private String customHttpCloneUrlRoot;
    private String snippetSizeLimit;
    private String descriptionAndNoteMaxSize;
    private String issuesCreateLimit;
    private String issuesAnalyticsLimit;
    private String notesCreateLimit;
    private String notesCreateLimitAllowlistRaw;
    private String notesUpdateLimit;
    private String discussionsResolveLimit;
    private String environmentDeleteRowsLimitPerUser;
    private String featureFlagUserListWriteBytesLimitPerUser;
    private String draftNotesCreateLimit;
    private String markdownUploadLimitMegabytesPerDay;
    private String membersDeleteLimit;
    private String milestoneDestroyLimit;
    private String rawBlobRequestLimit;
    private String rawBlobRequestLimitUnauthenticated;
    private String releaseEvidenceCollectionsLimitPerUser;
    private String releaseWritesLimitPerProject;
    private String releaseWritesLimitPerUser;
    private String releaseEvidenceMaxSizeBytes;
    private String wikiPageMaxContentBytes;
    private String wikiAsciidocAllowUriIncludes;
    private String wikiReadRequestLimitUnauthenticated;
    private String rateLimitingResponseText;
    private String packageRegistryAllowAnyoneToPullOption;
    private String packageRegistryCleanupPoliciesWorkerCapacity;
    private List<Integer> packageMetadataPurlTypes;
    private String keepLatestArtifact;
    private String whatsNewVariant;
    private String resourceAccessTokenNotifyInherited;
    private Map<String, Object> resourceUsageLimits;
    private String sentryEnabled;
    private String sentryDsn;
    private String sentryClientsideDsn;
    private String sentryEnvironment;
    private String sentryClientsideTracesSampleRate;
    private String sidekiqJobLimiterMode;
    private String sidekiqJobLimiterCompressionThresholdBytes;
    private String sidekiqJobLimiterLimitBytes;
    private String sidekiqTimezoneOverride;
    private String enableArtifactExternalRedirectWarningPage;
    private String enableLanguageServerRestrictions;
    private String enableMemberPromotionManagement;
    private String searchRateLimit;
    private String searchRateLimitUnauthenticated;
    private String searchRateLimitAllowlistRaw;
    private String invitationFlowEnforcement;
    private String canCreateGroup;
    private String canCreateOrganization;
    private String bulkImportConcurrentPipelineBatchLimit;
    private String bulkImportEnabled;
    private String bulkImportMaxDownloadFileSize;
    private String relationExportBatchSize;

    private GitLabApplicationSettingOtherMoreBuilder() {}

    public static GitLabApplicationSettingOtherMoreBuilder builder() {
        return new GitLabApplicationSettingOtherMoreBuilder();
    }

    public static GitLabApplicationSettingOtherMoreBuilder builder(final GitLabApplicationSettingOtherMore from) {
        return new GitLabApplicationSettingOtherMoreBuilder()
                .pagesDomainVerifyLimit(from.pagesDomainVerifyLimit())
                .pagesDeploymentsApiLimit(from.pagesDeploymentsApiLimit())
                .passwordAuthenticationEnabledForWeb(from.passwordAuthenticationEnabledForWeb())
                .passwordAuthenticationEnabledForGit(from.passwordAuthenticationEnabledForGit())
                .passwordAuthenticationEnabled(from.passwordAuthenticationEnabled())
                .passwordNumberRequired(from.passwordNumberRequired())
                .passwordSymbolRequired(from.passwordSymbolRequired())
                .passwordUppercaseRequired(from.passwordUppercaseRequired())
                .passwordLowercaseRequired(from.passwordLowercaseRequired())
                .personalAccessTokenPrefix(from.personalAccessTokenPrefix())
                .instanceTokenPrefix(from.instanceTokenPrefix())
                .instanceLevelAiBetaFeaturesEnabled(from.instanceLevelAiBetaFeaturesEnabled())
                .krokiEnabled(from.krokiEnabled())
                .krokiUrl(from.krokiUrl())
                .krokiFormats(from.krokiFormats())
                .krokiDiagramProxyEnabled(from.krokiDiagramProxyEnabled())
                .plantumlEnabled(from.plantumlEnabled())
                .plantumlUrl(from.plantumlUrl())
                .plantumlDiagramProxyEnabled(from.plantumlDiagramProxyEnabled())
                .diagramsnetEnabled(from.diagramsnetEnabled())
                .diagramsnetUrl(from.diagramsnetUrl())
                .pollingIntervalMultiplier(from.pollingIntervalMultiplier())
                .prometheusMetricsEnabled(from.prometheusMetricsEnabled())
                .recaptchaEnabled(from.recaptchaEnabled())
                .recaptchaPrivateKey(from.recaptchaPrivateKey())
                .recaptchaSiteKey(from.recaptchaSiteKey())
                .loginRecaptchaProtectionEnabled(from.loginRecaptchaProtectionEnabled())
                .receiveMaxInputSize(from.receiveMaxInputSize())
                .repositoryChecksEnabled(from.repositoryChecksEnabled())
                .repositorySizeLimit(from.repositorySizeLimit())
                .repositoryStoragesWeighted(from.repositoryStoragesWeighted())
                .rememberMeEnabled(from.rememberMeEnabled())
                .restrictedVisibilityLevels(from.restrictedVisibilityLevels())
                .rsaKeyRestriction(from.rsaKeyRestriction())
                .sessionExpireDelay(from.sessionExpireDelay())
                .sessionExpireFromInit(from.sessionExpireFromInit())
                .sharedRunnersEnabled(from.sharedRunnersEnabled())
                .sharedRunnersText(from.sharedRunnersText())
                .sharedRunnersMinutes(from.sharedRunnersMinutes())
                .signInRestrictions(from.signInRestrictions())
                .signupEnabled(from.signupEnabled())
                .silentModeEnabled(from.silentModeEnabled())
                .silentAdminExportsEnabled(from.silentAdminExportsEnabled())
                .slackAppEnabled(from.slackAppEnabled())
                .slackAppId(from.slackAppId())
                .slackAppSecret(from.slackAppSecret())
                .slackAppSigningSecret(from.slackAppSigningSecret())
                .slackAppVerificationToken(from.slackAppVerificationToken())
                .sourcegraphEnabled(from.sourcegraphEnabled())
                .sourcegraphUrl(from.sourcegraphUrl())
                .sourcegraphPublicOnly(from.sourcegraphPublicOnly())
                .spamCheckEndpointEnabled(from.spamCheckEndpointEnabled())
                .spamCheckEndpointUrl(from.spamCheckEndpointUrl())
                .spamCheckApiKey(from.spamCheckApiKey())
                .terminalMaxSessionTime(from.terminalMaxSessionTime())
                .terms(from.terms())
                .terraformStateEncryptionEnabled(from.terraformStateEncryptionEnabled())
                .topLevelGroupCreationEnabled(from.topLevelGroupCreationEnabled())
                .protectedPathsRaw(from.protectedPathsRaw())
                .protectedPathsForGetRequestRaw(from.protectedPathsForGetRequestRaw())
                .protectedCiVariables(from.protectedCiVariables())
                .protectedBranchWriteLimit(from.protectedBranchWriteLimit())
                .timeTrackingLimitToHours(from.timeTrackingLimitToHours())
                .twoFactorGracePeriod(from.twoFactorGracePeriod())
                .updateRunnerVersionsEnabled(from.updateRunnerVersionsEnabled())
                .uniqueIpsLimitEnabled(from.uniqueIpsLimitEnabled())
                .uniqueIpsLimitPerUser(from.uniqueIpsLimitPerUser())
                .uniqueIpsLimitTimeWindow(from.uniqueIpsLimitTimeWindow())
                .usagePingEnabled(from.usagePingEnabled())
                .usagePingGenerationEnabled(from.usagePingGenerationEnabled())
                .usagePingFeaturesEnabled(from.usagePingFeaturesEnabled())
                .useClickhouseForAnalytics(from.useClickhouseForAnalytics())
                .useNatsForAuditStreaming(from.useNatsForAuditStreaming())
                .versionCheckEnabled(from.versionCheckEnabled())
                .diffMaxPatchBytes(from.diffMaxPatchBytes())
                .diffMaxFiles(from.diffMaxFiles())
                .diffMaxLines(from.diffMaxLines())
                .diffMaxVersions(from.diffMaxVersions())
                .diffMaxCommits(from.diffMaxCommits())
                .commitEmailHostname(from.commitEmailHostname())
                .localMarkdownVersion(from.localMarkdownVersion())
                .mailgunSigningKey(from.mailgunSigningKey())
                .mailgunEventsEnabled(from.mailgunEventsEnabled())
                .snowplowCollectorHostname(from.snowplowCollectorHostname())
                .snowplowCookieDomain(from.snowplowCookieDomain())
                .snowplowDatabaseCollectorHostname(from.snowplowDatabaseCollectorHostname())
                .snowplowEnabled(from.snowplowEnabled())
                .snowplowAppId(from.snowplowAppId())
                .gitlabProductUsageDataEnabled(from.gitlabProductUsageDataEnabled())
                .gitlabDedicatedInstance(from.gitlabDedicatedInstance())
                .gitlabEnvironmentToolkitInstance(from.gitlabEnvironmentToolkitInstance())
                .gitlabShellOperationLimit(from.gitlabShellOperationLimit())
                .gitlabShellOperationPerActorLimit(from.gitlabShellOperationPerActorLimit())
                .gitlabProductUsageDataSource(from.gitlabProductUsageDataSource())
                .pushEventHooksLimit(from.pushEventHooksLimit())
                .pushEventActivitiesLimit(from.pushEventActivitiesLimit())
                .customHttpCloneUrlRoot(from.customHttpCloneUrlRoot())
                .snippetSizeLimit(from.snippetSizeLimit())
                .descriptionAndNoteMaxSize(from.descriptionAndNoteMaxSize())
                .issuesCreateLimit(from.issuesCreateLimit())
                .issuesAnalyticsLimit(from.issuesAnalyticsLimit())
                .notesCreateLimit(from.notesCreateLimit())
                .notesCreateLimitAllowlistRaw(from.notesCreateLimitAllowlistRaw())
                .notesUpdateLimit(from.notesUpdateLimit())
                .discussionsResolveLimit(from.discussionsResolveLimit())
                .environmentDeleteRowsLimitPerUser(from.environmentDeleteRowsLimitPerUser())
                .featureFlagUserListWriteBytesLimitPerUser(from.featureFlagUserListWriteBytesLimitPerUser())
                .draftNotesCreateLimit(from.draftNotesCreateLimit())
                .markdownUploadLimitMegabytesPerDay(from.markdownUploadLimitMegabytesPerDay())
                .membersDeleteLimit(from.membersDeleteLimit())
                .milestoneDestroyLimit(from.milestoneDestroyLimit())
                .rawBlobRequestLimit(from.rawBlobRequestLimit())
                .rawBlobRequestLimitUnauthenticated(from.rawBlobRequestLimitUnauthenticated())
                .releaseEvidenceCollectionsLimitPerUser(from.releaseEvidenceCollectionsLimitPerUser())
                .releaseWritesLimitPerProject(from.releaseWritesLimitPerProject())
                .releaseWritesLimitPerUser(from.releaseWritesLimitPerUser())
                .releaseEvidenceMaxSizeBytes(from.releaseEvidenceMaxSizeBytes())
                .wikiPageMaxContentBytes(from.wikiPageMaxContentBytes())
                .wikiAsciidocAllowUriIncludes(from.wikiAsciidocAllowUriIncludes())
                .wikiReadRequestLimitUnauthenticated(from.wikiReadRequestLimitUnauthenticated())
                .rateLimitingResponseText(from.rateLimitingResponseText())
                .packageRegistryAllowAnyoneToPullOption(from.packageRegistryAllowAnyoneToPullOption())
                .packageRegistryCleanupPoliciesWorkerCapacity(from.packageRegistryCleanupPoliciesWorkerCapacity())
                .packageMetadataPurlTypes(from.packageMetadataPurlTypes())
                .keepLatestArtifact(from.keepLatestArtifact())
                .whatsNewVariant(from.whatsNewVariant())
                .resourceAccessTokenNotifyInherited(from.resourceAccessTokenNotifyInherited())
                .resourceUsageLimits(from.resourceUsageLimits())
                .sentryEnabled(from.sentryEnabled())
                .sentryDsn(from.sentryDsn())
                .sentryClientsideDsn(from.sentryClientsideDsn())
                .sentryEnvironment(from.sentryEnvironment())
                .sentryClientsideTracesSampleRate(from.sentryClientsideTracesSampleRate())
                .sidekiqJobLimiterMode(from.sidekiqJobLimiterMode())
                .sidekiqJobLimiterCompressionThresholdBytes(from.sidekiqJobLimiterCompressionThresholdBytes())
                .sidekiqJobLimiterLimitBytes(from.sidekiqJobLimiterLimitBytes())
                .sidekiqTimezoneOverride(from.sidekiqTimezoneOverride())
                .enableArtifactExternalRedirectWarningPage(from.enableArtifactExternalRedirectWarningPage())
                .enableLanguageServerRestrictions(from.enableLanguageServerRestrictions())
                .enableMemberPromotionManagement(from.enableMemberPromotionManagement())
                .searchRateLimit(from.searchRateLimit())
                .searchRateLimitUnauthenticated(from.searchRateLimitUnauthenticated())
                .searchRateLimitAllowlistRaw(from.searchRateLimitAllowlistRaw())
                .invitationFlowEnforcement(from.invitationFlowEnforcement())
                .canCreateGroup(from.canCreateGroup())
                .canCreateOrganization(from.canCreateOrganization())
                .bulkImportConcurrentPipelineBatchLimit(from.bulkImportConcurrentPipelineBatchLimit())
                .bulkImportEnabled(from.bulkImportEnabled())
                .bulkImportMaxDownloadFileSize(from.bulkImportMaxDownloadFileSize())
                .relationExportBatchSize(from.relationExportBatchSize());
    }

    public GitLabApplicationSettingOtherMoreBuilder pagesDomainVerifyLimit(final String pagesDomainVerifyLimit) {
        this.pagesDomainVerifyLimit = pagesDomainVerifyLimit;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder pagesDeploymentsApiLimit(final String pagesDeploymentsApiLimit) {
        this.pagesDeploymentsApiLimit = pagesDeploymentsApiLimit;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder passwordAuthenticationEnabledForWeb(final String passwordAuthenticationEnabledForWeb) {
        this.passwordAuthenticationEnabledForWeb = passwordAuthenticationEnabledForWeb;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder passwordAuthenticationEnabledForGit(final String passwordAuthenticationEnabledForGit) {
        this.passwordAuthenticationEnabledForGit = passwordAuthenticationEnabledForGit;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder passwordAuthenticationEnabled(final String passwordAuthenticationEnabled) {
        this.passwordAuthenticationEnabled = passwordAuthenticationEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder passwordNumberRequired(final String passwordNumberRequired) {
        this.passwordNumberRequired = passwordNumberRequired;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder passwordSymbolRequired(final String passwordSymbolRequired) {
        this.passwordSymbolRequired = passwordSymbolRequired;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder passwordUppercaseRequired(final String passwordUppercaseRequired) {
        this.passwordUppercaseRequired = passwordUppercaseRequired;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder passwordLowercaseRequired(final String passwordLowercaseRequired) {
        this.passwordLowercaseRequired = passwordLowercaseRequired;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder personalAccessTokenPrefix(final String personalAccessTokenPrefix) {
        this.personalAccessTokenPrefix = personalAccessTokenPrefix;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder instanceTokenPrefix(final String instanceTokenPrefix) {
        this.instanceTokenPrefix = instanceTokenPrefix;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder instanceLevelAiBetaFeaturesEnabled(final String instanceLevelAiBetaFeaturesEnabled) {
        this.instanceLevelAiBetaFeaturesEnabled = instanceLevelAiBetaFeaturesEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder krokiEnabled(final String krokiEnabled) {
        this.krokiEnabled = krokiEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder krokiUrl(final String krokiUrl) {
        this.krokiUrl = krokiUrl;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder krokiFormats(final Map<String, Object> krokiFormats) {
        this.krokiFormats = krokiFormats;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder krokiDiagramProxyEnabled(final String krokiDiagramProxyEnabled) {
        this.krokiDiagramProxyEnabled = krokiDiagramProxyEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder plantumlEnabled(final String plantumlEnabled) {
        this.plantumlEnabled = plantumlEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder plantumlUrl(final String plantumlUrl) {
        this.plantumlUrl = plantumlUrl;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder plantumlDiagramProxyEnabled(final String plantumlDiagramProxyEnabled) {
        this.plantumlDiagramProxyEnabled = plantumlDiagramProxyEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder diagramsnetEnabled(final String diagramsnetEnabled) {
        this.diagramsnetEnabled = diagramsnetEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder diagramsnetUrl(final String diagramsnetUrl) {
        this.diagramsnetUrl = diagramsnetUrl;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder pollingIntervalMultiplier(final String pollingIntervalMultiplier) {
        this.pollingIntervalMultiplier = pollingIntervalMultiplier;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder prometheusMetricsEnabled(final String prometheusMetricsEnabled) {
        this.prometheusMetricsEnabled = prometheusMetricsEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder recaptchaEnabled(final String recaptchaEnabled) {
        this.recaptchaEnabled = recaptchaEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder recaptchaPrivateKey(final String recaptchaPrivateKey) {
        this.recaptchaPrivateKey = recaptchaPrivateKey;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder recaptchaSiteKey(final String recaptchaSiteKey) {
        this.recaptchaSiteKey = recaptchaSiteKey;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder loginRecaptchaProtectionEnabled(final String loginRecaptchaProtectionEnabled) {
        this.loginRecaptchaProtectionEnabled = loginRecaptchaProtectionEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder receiveMaxInputSize(final String receiveMaxInputSize) {
        this.receiveMaxInputSize = receiveMaxInputSize;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder repositoryChecksEnabled(final String repositoryChecksEnabled) {
        this.repositoryChecksEnabled = repositoryChecksEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder repositorySizeLimit(final String repositorySizeLimit) {
        this.repositorySizeLimit = repositorySizeLimit;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder repositoryStoragesWeighted(final Map<String, Object> repositoryStoragesWeighted) {
        this.repositoryStoragesWeighted = repositoryStoragesWeighted;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder rememberMeEnabled(final String rememberMeEnabled) {
        this.rememberMeEnabled = rememberMeEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder restrictedVisibilityLevels(final List<String> restrictedVisibilityLevels) {
        this.restrictedVisibilityLevels = restrictedVisibilityLevels;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder rsaKeyRestriction(final String rsaKeyRestriction) {
        this.rsaKeyRestriction = rsaKeyRestriction;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder sessionExpireDelay(final String sessionExpireDelay) {
        this.sessionExpireDelay = sessionExpireDelay;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder sessionExpireFromInit(final String sessionExpireFromInit) {
        this.sessionExpireFromInit = sessionExpireFromInit;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder sharedRunnersEnabled(final String sharedRunnersEnabled) {
        this.sharedRunnersEnabled = sharedRunnersEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder sharedRunnersText(final String sharedRunnersText) {
        this.sharedRunnersText = sharedRunnersText;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder sharedRunnersMinutes(final String sharedRunnersMinutes) {
        this.sharedRunnersMinutes = sharedRunnersMinutes;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder signInRestrictions(final Map<String, Object> signInRestrictions) {
        this.signInRestrictions = signInRestrictions;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder signupEnabled(final String signupEnabled) {
        this.signupEnabled = signupEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder silentModeEnabled(final String silentModeEnabled) {
        this.silentModeEnabled = silentModeEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder silentAdminExportsEnabled(final String silentAdminExportsEnabled) {
        this.silentAdminExportsEnabled = silentAdminExportsEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder slackAppEnabled(final String slackAppEnabled) {
        this.slackAppEnabled = slackAppEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder slackAppId(final String slackAppId) {
        this.slackAppId = slackAppId;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder slackAppSecret(final String slackAppSecret) {
        this.slackAppSecret = slackAppSecret;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder slackAppSigningSecret(final String slackAppSigningSecret) {
        this.slackAppSigningSecret = slackAppSigningSecret;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder slackAppVerificationToken(final String slackAppVerificationToken) {
        this.slackAppVerificationToken = slackAppVerificationToken;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder sourcegraphEnabled(final String sourcegraphEnabled) {
        this.sourcegraphEnabled = sourcegraphEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder sourcegraphUrl(final String sourcegraphUrl) {
        this.sourcegraphUrl = sourcegraphUrl;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder sourcegraphPublicOnly(final String sourcegraphPublicOnly) {
        this.sourcegraphPublicOnly = sourcegraphPublicOnly;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder spamCheckEndpointEnabled(final String spamCheckEndpointEnabled) {
        this.spamCheckEndpointEnabled = spamCheckEndpointEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder spamCheckEndpointUrl(final String spamCheckEndpointUrl) {
        this.spamCheckEndpointUrl = spamCheckEndpointUrl;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder spamCheckApiKey(final String spamCheckApiKey) {
        this.spamCheckApiKey = spamCheckApiKey;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder terminalMaxSessionTime(final String terminalMaxSessionTime) {
        this.terminalMaxSessionTime = terminalMaxSessionTime;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder terms(final String terms) {
        this.terms = terms;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder terraformStateEncryptionEnabled(final String terraformStateEncryptionEnabled) {
        this.terraformStateEncryptionEnabled = terraformStateEncryptionEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder topLevelGroupCreationEnabled(final String topLevelGroupCreationEnabled) {
        this.topLevelGroupCreationEnabled = topLevelGroupCreationEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder protectedPathsRaw(final String protectedPathsRaw) {
        this.protectedPathsRaw = protectedPathsRaw;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder protectedPathsForGetRequestRaw(final String protectedPathsForGetRequestRaw) {
        this.protectedPathsForGetRequestRaw = protectedPathsForGetRequestRaw;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder protectedCiVariables(final String protectedCiVariables) {
        this.protectedCiVariables = protectedCiVariables;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder protectedBranchWriteLimit(final String protectedBranchWriteLimit) {
        this.protectedBranchWriteLimit = protectedBranchWriteLimit;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder timeTrackingLimitToHours(final String timeTrackingLimitToHours) {
        this.timeTrackingLimitToHours = timeTrackingLimitToHours;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder twoFactorGracePeriod(final String twoFactorGracePeriod) {
        this.twoFactorGracePeriod = twoFactorGracePeriod;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder updateRunnerVersionsEnabled(final String updateRunnerVersionsEnabled) {
        this.updateRunnerVersionsEnabled = updateRunnerVersionsEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder uniqueIpsLimitEnabled(final String uniqueIpsLimitEnabled) {
        this.uniqueIpsLimitEnabled = uniqueIpsLimitEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder uniqueIpsLimitPerUser(final String uniqueIpsLimitPerUser) {
        this.uniqueIpsLimitPerUser = uniqueIpsLimitPerUser;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder uniqueIpsLimitTimeWindow(final String uniqueIpsLimitTimeWindow) {
        this.uniqueIpsLimitTimeWindow = uniqueIpsLimitTimeWindow;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder usagePingEnabled(final String usagePingEnabled) {
        this.usagePingEnabled = usagePingEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder usagePingGenerationEnabled(final String usagePingGenerationEnabled) {
        this.usagePingGenerationEnabled = usagePingGenerationEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder usagePingFeaturesEnabled(final String usagePingFeaturesEnabled) {
        this.usagePingFeaturesEnabled = usagePingFeaturesEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder useClickhouseForAnalytics(final String useClickhouseForAnalytics) {
        this.useClickhouseForAnalytics = useClickhouseForAnalytics;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder useNatsForAuditStreaming(final Boolean useNatsForAuditStreaming) {
        this.useNatsForAuditStreaming = useNatsForAuditStreaming;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder versionCheckEnabled(final String versionCheckEnabled) {
        this.versionCheckEnabled = versionCheckEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder diffMaxPatchBytes(final String diffMaxPatchBytes) {
        this.diffMaxPatchBytes = diffMaxPatchBytes;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder diffMaxFiles(final String diffMaxFiles) {
        this.diffMaxFiles = diffMaxFiles;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder diffMaxLines(final String diffMaxLines) {
        this.diffMaxLines = diffMaxLines;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder diffMaxVersions(final String diffMaxVersions) {
        this.diffMaxVersions = diffMaxVersions;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder diffMaxCommits(final String diffMaxCommits) {
        this.diffMaxCommits = diffMaxCommits;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder commitEmailHostname(final String commitEmailHostname) {
        this.commitEmailHostname = commitEmailHostname;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder localMarkdownVersion(final String localMarkdownVersion) {
        this.localMarkdownVersion = localMarkdownVersion;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder mailgunSigningKey(final String mailgunSigningKey) {
        this.mailgunSigningKey = mailgunSigningKey;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder mailgunEventsEnabled(final String mailgunEventsEnabled) {
        this.mailgunEventsEnabled = mailgunEventsEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder snowplowCollectorHostname(final String snowplowCollectorHostname) {
        this.snowplowCollectorHostname = snowplowCollectorHostname;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder snowplowCookieDomain(final String snowplowCookieDomain) {
        this.snowplowCookieDomain = snowplowCookieDomain;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder snowplowDatabaseCollectorHostname(final String snowplowDatabaseCollectorHostname) {
        this.snowplowDatabaseCollectorHostname = snowplowDatabaseCollectorHostname;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder snowplowEnabled(final String snowplowEnabled) {
        this.snowplowEnabled = snowplowEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder snowplowAppId(final String snowplowAppId) {
        this.snowplowAppId = snowplowAppId;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder gitlabProductUsageDataEnabled(final String gitlabProductUsageDataEnabled) {
        this.gitlabProductUsageDataEnabled = gitlabProductUsageDataEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder gitlabDedicatedInstance(final String gitlabDedicatedInstance) {
        this.gitlabDedicatedInstance = gitlabDedicatedInstance;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder gitlabEnvironmentToolkitInstance(final String gitlabEnvironmentToolkitInstance) {
        this.gitlabEnvironmentToolkitInstance = gitlabEnvironmentToolkitInstance;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder gitlabShellOperationLimit(final String gitlabShellOperationLimit) {
        this.gitlabShellOperationLimit = gitlabShellOperationLimit;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder gitlabShellOperationPerActorLimit(final String gitlabShellOperationPerActorLimit) {
        this.gitlabShellOperationPerActorLimit = gitlabShellOperationPerActorLimit;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder gitlabProductUsageDataSource(final String gitlabProductUsageDataSource) {
        this.gitlabProductUsageDataSource = gitlabProductUsageDataSource;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder pushEventHooksLimit(final String pushEventHooksLimit) {
        this.pushEventHooksLimit = pushEventHooksLimit;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder pushEventActivitiesLimit(final String pushEventActivitiesLimit) {
        this.pushEventActivitiesLimit = pushEventActivitiesLimit;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder customHttpCloneUrlRoot(final String customHttpCloneUrlRoot) {
        this.customHttpCloneUrlRoot = customHttpCloneUrlRoot;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder snippetSizeLimit(final String snippetSizeLimit) {
        this.snippetSizeLimit = snippetSizeLimit;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder descriptionAndNoteMaxSize(final String descriptionAndNoteMaxSize) {
        this.descriptionAndNoteMaxSize = descriptionAndNoteMaxSize;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder issuesCreateLimit(final String issuesCreateLimit) {
        this.issuesCreateLimit = issuesCreateLimit;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder issuesAnalyticsLimit(final String issuesAnalyticsLimit) {
        this.issuesAnalyticsLimit = issuesAnalyticsLimit;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder notesCreateLimit(final String notesCreateLimit) {
        this.notesCreateLimit = notesCreateLimit;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder notesCreateLimitAllowlistRaw(final String notesCreateLimitAllowlistRaw) {
        this.notesCreateLimitAllowlistRaw = notesCreateLimitAllowlistRaw;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder notesUpdateLimit(final String notesUpdateLimit) {
        this.notesUpdateLimit = notesUpdateLimit;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder discussionsResolveLimit(final String discussionsResolveLimit) {
        this.discussionsResolveLimit = discussionsResolveLimit;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder environmentDeleteRowsLimitPerUser(final String environmentDeleteRowsLimitPerUser) {
        this.environmentDeleteRowsLimitPerUser = environmentDeleteRowsLimitPerUser;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder featureFlagUserListWriteBytesLimitPerUser(final String featureFlagUserListWriteBytesLimitPerUser) {
        this.featureFlagUserListWriteBytesLimitPerUser = featureFlagUserListWriteBytesLimitPerUser;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder draftNotesCreateLimit(final String draftNotesCreateLimit) {
        this.draftNotesCreateLimit = draftNotesCreateLimit;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder markdownUploadLimitMegabytesPerDay(final String markdownUploadLimitMegabytesPerDay) {
        this.markdownUploadLimitMegabytesPerDay = markdownUploadLimitMegabytesPerDay;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder membersDeleteLimit(final String membersDeleteLimit) {
        this.membersDeleteLimit = membersDeleteLimit;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder milestoneDestroyLimit(final String milestoneDestroyLimit) {
        this.milestoneDestroyLimit = milestoneDestroyLimit;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder rawBlobRequestLimit(final String rawBlobRequestLimit) {
        this.rawBlobRequestLimit = rawBlobRequestLimit;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder rawBlobRequestLimitUnauthenticated(final String rawBlobRequestLimitUnauthenticated) {
        this.rawBlobRequestLimitUnauthenticated = rawBlobRequestLimitUnauthenticated;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder releaseEvidenceCollectionsLimitPerUser(final String releaseEvidenceCollectionsLimitPerUser) {
        this.releaseEvidenceCollectionsLimitPerUser = releaseEvidenceCollectionsLimitPerUser;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder releaseWritesLimitPerProject(final String releaseWritesLimitPerProject) {
        this.releaseWritesLimitPerProject = releaseWritesLimitPerProject;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder releaseWritesLimitPerUser(final String releaseWritesLimitPerUser) {
        this.releaseWritesLimitPerUser = releaseWritesLimitPerUser;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder releaseEvidenceMaxSizeBytes(final String releaseEvidenceMaxSizeBytes) {
        this.releaseEvidenceMaxSizeBytes = releaseEvidenceMaxSizeBytes;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder wikiPageMaxContentBytes(final String wikiPageMaxContentBytes) {
        this.wikiPageMaxContentBytes = wikiPageMaxContentBytes;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder wikiAsciidocAllowUriIncludes(final String wikiAsciidocAllowUriIncludes) {
        this.wikiAsciidocAllowUriIncludes = wikiAsciidocAllowUriIncludes;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder wikiReadRequestLimitUnauthenticated(final String wikiReadRequestLimitUnauthenticated) {
        this.wikiReadRequestLimitUnauthenticated = wikiReadRequestLimitUnauthenticated;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder rateLimitingResponseText(final String rateLimitingResponseText) {
        this.rateLimitingResponseText = rateLimitingResponseText;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder packageRegistryAllowAnyoneToPullOption(final String packageRegistryAllowAnyoneToPullOption) {
        this.packageRegistryAllowAnyoneToPullOption = packageRegistryAllowAnyoneToPullOption;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder packageRegistryCleanupPoliciesWorkerCapacity(final String packageRegistryCleanupPoliciesWorkerCapacity) {
        this.packageRegistryCleanupPoliciesWorkerCapacity = packageRegistryCleanupPoliciesWorkerCapacity;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder packageMetadataPurlTypes(final List<Integer> packageMetadataPurlTypes) {
        this.packageMetadataPurlTypes = packageMetadataPurlTypes;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder keepLatestArtifact(final String keepLatestArtifact) {
        this.keepLatestArtifact = keepLatestArtifact;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder whatsNewVariant(final String whatsNewVariant) {
        this.whatsNewVariant = whatsNewVariant;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder resourceAccessTokenNotifyInherited(final String resourceAccessTokenNotifyInherited) {
        this.resourceAccessTokenNotifyInherited = resourceAccessTokenNotifyInherited;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder resourceUsageLimits(final Map<String, Object> resourceUsageLimits) {
        this.resourceUsageLimits = resourceUsageLimits;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder sentryEnabled(final String sentryEnabled) {
        this.sentryEnabled = sentryEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder sentryDsn(final String sentryDsn) {
        this.sentryDsn = sentryDsn;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder sentryClientsideDsn(final String sentryClientsideDsn) {
        this.sentryClientsideDsn = sentryClientsideDsn;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder sentryEnvironment(final String sentryEnvironment) {
        this.sentryEnvironment = sentryEnvironment;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder sentryClientsideTracesSampleRate(final String sentryClientsideTracesSampleRate) {
        this.sentryClientsideTracesSampleRate = sentryClientsideTracesSampleRate;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder sidekiqJobLimiterMode(final String sidekiqJobLimiterMode) {
        this.sidekiqJobLimiterMode = sidekiqJobLimiterMode;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder sidekiqJobLimiterCompressionThresholdBytes(final String sidekiqJobLimiterCompressionThresholdBytes) {
        this.sidekiqJobLimiterCompressionThresholdBytes = sidekiqJobLimiterCompressionThresholdBytes;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder sidekiqJobLimiterLimitBytes(final String sidekiqJobLimiterLimitBytes) {
        this.sidekiqJobLimiterLimitBytes = sidekiqJobLimiterLimitBytes;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder sidekiqTimezoneOverride(final String sidekiqTimezoneOverride) {
        this.sidekiqTimezoneOverride = sidekiqTimezoneOverride;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder enableArtifactExternalRedirectWarningPage(final String enableArtifactExternalRedirectWarningPage) {
        this.enableArtifactExternalRedirectWarningPage = enableArtifactExternalRedirectWarningPage;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder enableLanguageServerRestrictions(final String enableLanguageServerRestrictions) {
        this.enableLanguageServerRestrictions = enableLanguageServerRestrictions;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder enableMemberPromotionManagement(final String enableMemberPromotionManagement) {
        this.enableMemberPromotionManagement = enableMemberPromotionManagement;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder searchRateLimit(final String searchRateLimit) {
        this.searchRateLimit = searchRateLimit;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder searchRateLimitUnauthenticated(final String searchRateLimitUnauthenticated) {
        this.searchRateLimitUnauthenticated = searchRateLimitUnauthenticated;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder searchRateLimitAllowlistRaw(final String searchRateLimitAllowlistRaw) {
        this.searchRateLimitAllowlistRaw = searchRateLimitAllowlistRaw;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder invitationFlowEnforcement(final String invitationFlowEnforcement) {
        this.invitationFlowEnforcement = invitationFlowEnforcement;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder canCreateGroup(final String canCreateGroup) {
        this.canCreateGroup = canCreateGroup;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder canCreateOrganization(final String canCreateOrganization) {
        this.canCreateOrganization = canCreateOrganization;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder bulkImportConcurrentPipelineBatchLimit(final String bulkImportConcurrentPipelineBatchLimit) {
        this.bulkImportConcurrentPipelineBatchLimit = bulkImportConcurrentPipelineBatchLimit;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder bulkImportEnabled(final String bulkImportEnabled) {
        this.bulkImportEnabled = bulkImportEnabled;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder bulkImportMaxDownloadFileSize(final String bulkImportMaxDownloadFileSize) {
        this.bulkImportMaxDownloadFileSize = bulkImportMaxDownloadFileSize;
        return this;
    }

    public GitLabApplicationSettingOtherMoreBuilder relationExportBatchSize(final String relationExportBatchSize) {
        this.relationExportBatchSize = relationExportBatchSize;
        return this;
    }

    public GitLabApplicationSettingOtherMore build() {
        return new GitLabApplicationSettingOtherMore(pagesDomainVerifyLimit, pagesDeploymentsApiLimit, passwordAuthenticationEnabledForWeb, passwordAuthenticationEnabledForGit, passwordAuthenticationEnabled, passwordNumberRequired, passwordSymbolRequired, passwordUppercaseRequired, passwordLowercaseRequired, personalAccessTokenPrefix, instanceTokenPrefix, instanceLevelAiBetaFeaturesEnabled, krokiEnabled, krokiUrl, krokiFormats, krokiDiagramProxyEnabled, plantumlEnabled, plantumlUrl, plantumlDiagramProxyEnabled, diagramsnetEnabled, diagramsnetUrl, pollingIntervalMultiplier, prometheusMetricsEnabled, recaptchaEnabled, recaptchaPrivateKey, recaptchaSiteKey, loginRecaptchaProtectionEnabled, receiveMaxInputSize, repositoryChecksEnabled, repositorySizeLimit, repositoryStoragesWeighted, rememberMeEnabled, restrictedVisibilityLevels, rsaKeyRestriction, sessionExpireDelay, sessionExpireFromInit, sharedRunnersEnabled, sharedRunnersText, sharedRunnersMinutes, signInRestrictions, signupEnabled, silentModeEnabled, silentAdminExportsEnabled, slackAppEnabled, slackAppId, slackAppSecret, slackAppSigningSecret, slackAppVerificationToken, sourcegraphEnabled, sourcegraphUrl, sourcegraphPublicOnly, spamCheckEndpointEnabled, spamCheckEndpointUrl, spamCheckApiKey, terminalMaxSessionTime, terms, terraformStateEncryptionEnabled, topLevelGroupCreationEnabled, protectedPathsRaw, protectedPathsForGetRequestRaw, protectedCiVariables, protectedBranchWriteLimit, timeTrackingLimitToHours, twoFactorGracePeriod, updateRunnerVersionsEnabled, uniqueIpsLimitEnabled, uniqueIpsLimitPerUser, uniqueIpsLimitTimeWindow, usagePingEnabled, usagePingGenerationEnabled, usagePingFeaturesEnabled, useClickhouseForAnalytics, useNatsForAuditStreaming, versionCheckEnabled, diffMaxPatchBytes, diffMaxFiles, diffMaxLines, diffMaxVersions, diffMaxCommits, commitEmailHostname, localMarkdownVersion, mailgunSigningKey, mailgunEventsEnabled, snowplowCollectorHostname, snowplowCookieDomain, snowplowDatabaseCollectorHostname, snowplowEnabled, snowplowAppId, gitlabProductUsageDataEnabled, gitlabDedicatedInstance, gitlabEnvironmentToolkitInstance, gitlabShellOperationLimit, gitlabShellOperationPerActorLimit, gitlabProductUsageDataSource, pushEventHooksLimit, pushEventActivitiesLimit, customHttpCloneUrlRoot, snippetSizeLimit, descriptionAndNoteMaxSize, issuesCreateLimit, issuesAnalyticsLimit, notesCreateLimit, notesCreateLimitAllowlistRaw, notesUpdateLimit, discussionsResolveLimit, environmentDeleteRowsLimitPerUser, featureFlagUserListWriteBytesLimitPerUser, draftNotesCreateLimit, markdownUploadLimitMegabytesPerDay, membersDeleteLimit, milestoneDestroyLimit, rawBlobRequestLimit, rawBlobRequestLimitUnauthenticated, releaseEvidenceCollectionsLimitPerUser, releaseWritesLimitPerProject, releaseWritesLimitPerUser, releaseEvidenceMaxSizeBytes, wikiPageMaxContentBytes, wikiAsciidocAllowUriIncludes, wikiReadRequestLimitUnauthenticated, rateLimitingResponseText, packageRegistryAllowAnyoneToPullOption, packageRegistryCleanupPoliciesWorkerCapacity, packageMetadataPurlTypes, keepLatestArtifact, whatsNewVariant, resourceAccessTokenNotifyInherited, resourceUsageLimits, sentryEnabled, sentryDsn, sentryClientsideDsn, sentryEnvironment, sentryClientsideTracesSampleRate, sidekiqJobLimiterMode, sidekiqJobLimiterCompressionThresholdBytes, sidekiqJobLimiterLimitBytes, sidekiqTimezoneOverride, enableArtifactExternalRedirectWarningPage, enableLanguageServerRestrictions, enableMemberPromotionManagement, searchRateLimit, searchRateLimitUnauthenticated, searchRateLimitAllowlistRaw, invitationFlowEnforcement, canCreateGroup, canCreateOrganization, bulkImportConcurrentPipelineBatchLimit, bulkImportEnabled, bulkImportMaxDownloadFileSize, relationExportBatchSize);
    }
}
