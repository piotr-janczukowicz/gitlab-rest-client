package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabSettingsUpdateOtherMoreBuilder {

    private Integer localMarkdownVersion;
    private Boolean mailgunEventsEnabled;
    private String mailgunSigningKey;
    private Boolean snowplowEnabled;
    private String snowplowCollectorHostname;
    private String snowplowCookieDomain;
    private String snowplowAppId;
    private String snowplowDatabaseCollectorHostname;
    private Integer issuesCreateLimit;
    private Integer issuesAnalyticsLimit;
    private Integer rawBlobRequestLimit;
    private Integer rawBlobRequestLimitUnauthenticated;
    private Integer releaseEvidenceCollectionsLimitPerUser;
    private Integer releaseWritesLimitPerProject;
    private Integer releaseWritesLimitPerUser;
    private Long releaseEvidenceMaxSizeBytes;
    private Long wikiPageMaxContentBytes;
    private Boolean wikiAsciidocAllowUriIncludes;
    private String wikiReadRequestLimitUnauthenticated;
    private Long descriptionAndNoteMaxSize;
    private GitLabSettingsUpdateWhatsNewVariant whatsNewVariant;
    private Boolean flocEnabled;
    private Boolean showMigrateFromJenkinsBanner;
    private Boolean enableArtifactExternalRedirectWarningPage;
    private Boolean enableLanguageServerRestrictions;
    private String enableMemberPromotionManagement;
    private String jiraConnectApplicationKey;
    private Boolean jiraConnectPublicKeyStorageEnabled;
    private String jiraConnectProxyUrl;
    private List<String> jiraConnectDomainAllowlist;
    private String jiraConnectDomainAllowlistRaw;
    private String jiraForgeAppId;
    private String jiraConnectAdditionalAudienceUrl;
    private Integer bulkImportConcurrentPipelineBatchLimit;
    private Boolean bulkImportEnabled;
    private Integer bulkImportMaxDownloadFile;
    private String bulkImportMaxDownloadFileSize;
    private Integer concurrentRelationBatchExportLimit;
    private Integer concurrentGithubImportJobsLimit;
    private Integer concurrentBitbucketImportJobsLimit;
    private Integer concurrentBitbucketServerImportJobsLimit;
    private Integer concurrentPullRequestImportJobsLimit;
    private String concurrentRelationExportLimit;
    private Integer autocompleteUsersLimit;
    private Integer autocompleteUsersUnauthenticatedLimit;
    private Integer gitPushPipelineLimit;
    private Integer gitPushPerProjectLimit;
    private Integer gitTwoFactorSessionExpiry;
    private List<String> gitRateLimitUsersAllowlist;
    private List<Long> gitRateLimitUsersAlertlist;
    private Boolean securityPolicyGlobalGroupApproversEnabled;
    private String securityTxtContent;
    private Integer securityScanStaleAfterDays;
    private String securityApprovalPoliciesLimit;
    private String securityMrReportCacheLifetimeMinutes;
    private Boolean slackAppEnabled;
    private String slackAppId;
    private String slackAppSecret;
    private String slackAppSigningSecret;
    private String slackAppVerificationToken;
    private Integer namespaceAggregationScheduleLeaseDurationInSeconds;
    private Integer downstreamPipelineTriggerLimitPerProjectUserSha;
    private Integer jobRetryLimitPerUserProject;
    private Integer jobPlayLimitPerUserProject;
    private Integer jobEraseLimitPerUserProject;
    private Integer jobCancelLimitPerUserProject;
    private Integer aiActionApiRateLimit;
    private String aiAuditEventsStreamingEnabled;
    private Integer codeSuggestionsApiRateLimit;
    private List<GitLabSettingsUpdateCodeDropdownCustomClient> codeDropdownCustomClients;
    private Map<String, Object> resourceUsageLimits;
    private String resourceAccessTokenNotifyInherited;
    private GitLabSettingsUpdateVscodeExtensionMarketplace vscodeExtensionMarketplace;
    private String vscodeExtensionMarketplaceEnabled;
    private String vscodeExtensionMarketplaceExtensionHostDomain;
    private String vscodeExtensionMarketplaceSingleOriginFallbackEnabled;
    private String minimumLanguageServerVersion;
    private String minimumPasswordLength;
    private Boolean terraformStateEncryptionEnabled;
    private GitLabSettingsUpdateLoggingFieldSchemaVersion loggingFieldSchemaVersion;
    private OptionalNull<GitLabSettingsUpdateLoggingFieldDualEmitTarget> loggingFieldDualEmitTarget;
    private GitLabSettingsUpdateRsaKeyRestriction rsaKeyRestriction;
    private GitLabSettingsUpdateDsaKeyRestriction dsaKeyRestriction;
    private GitLabSettingsUpdateEcdsaKeyRestriction ecdsaKeyRestriction;
    private GitLabSettingsUpdateEcdsaSkKeyRestriction ecdsaSkKeyRestriction;
    private GitLabSettingsUpdateEd25519KeyRestriction ed25519KeyRestriction;
    private GitLabSettingsUpdateEd25519SkKeyRestriction ed25519SkKeyRestriction;
    private String archiveBuildsInHumanReadable;
    private String asciidocMaxIncludes;
    private String authorizedKeysEnabled;
    private String autoAcceptAwardedAchievements;
    private String autoDevopsDomain;
    private String autoDevopsEnabled;
    private Boolean autoBanUserOnExcessiveProjectsDownload;
    private Boolean autoDuoCodeReviewEnabled;
    private String autoDuoCodeReviewOnPushEnabled;
    private String blockJwtForReclaimedPaths;
    private String canCreateGroup;
    private String canCreateOrganization;
    private String commitEmailHostname;
    private String createOrganizationApiLimit;
    private String customHttpCloneUrlRoot;
    private String deleteInactiveProjects;
    private String deleteUnconfirmedUsers;
    private String deleteMergedBranchesLimit;
    private String deletionAdjournedPeriod;
    private String diffMaxCommits;
    private String diffMaxFiles;
    private String diffMaxLines;
    private String diffMaxPatchBytes;
    private String diffMaxVersions;
    private String dnsRebindingProtectionEnabled;
    private String enforceTerms;
    private String enforceNamespaceStorageLimit;
    private String enforcePiplCompliance;
    private String enforceCiInboundJobTokenScopeEnabled;
    private String enforceEmailSubaddressRestrictions;
    private String enforceGranularTokens;
    private String failedLoginAttemptsUnlockPeriodInMinutes;
    private Integer featureFlagUserListWriteBytesLimitPerUser;
    private String firstDayOfWeek;
    private String githubGistsImportLimit;
    private String gitlabDedicatedInstance;
    private String gitlabEnvironmentToolkitInstance;
    private String gitlabProductUsageDataEnabled;
    private String gitlabShellOperationLimit;
    private Integer gitlabShellOperationPerActorLimit;
    private String groupsApiLimit;
    private String hashedStorageEnabled;
    private String helmMaxPackagesCount;
    private String hideThirdPartyOffers;
    private String inactiveProjectsDeleteAfterMonths;
    private String inactiveProjectsMinSizeMb;
    private String inactiveProjectsSendWarningEmailAfterMonths;
    private String inactiveResourceAccessTokensDeleteAfterDays;
    private String includeOptionalMetricsInServicePing;
    private String issuableCsvImportLimit;
    private String keepLatestArtifact;
    private String labelDeleteLimit;
    private String membersDeleteLimit;
    private String mirrorAvailable;
    private String mirrorCapacityThreshold;
    private String mirrorMaxCapacity;
    private String mirrorMaxDelay;
    private Integer mlExperimentTrackingRunRetentionDays;
    private String notifyOnUnknownSignIn;
    private String nugetSkipMetadataUrlValidation;
    private String offlineTransferExportsEnabled;
    private String offlineTransferImportsEnabled;
    private String packageRegistryAllowAnyoneToPullOption;

    private GitLabSettingsUpdateOtherMoreBuilder() {}

    public static GitLabSettingsUpdateOtherMoreBuilder builder() {
        return new GitLabSettingsUpdateOtherMoreBuilder();
    }

    public static GitLabSettingsUpdateOtherMoreBuilder builder(final GitLabSettingsUpdateOtherMore from) {
        return new GitLabSettingsUpdateOtherMoreBuilder()
                .localMarkdownVersion(from.localMarkdownVersion())
                .mailgunEventsEnabled(from.mailgunEventsEnabled())
                .mailgunSigningKey(from.mailgunSigningKey())
                .snowplowEnabled(from.snowplowEnabled())
                .snowplowCollectorHostname(from.snowplowCollectorHostname())
                .snowplowCookieDomain(from.snowplowCookieDomain())
                .snowplowAppId(from.snowplowAppId())
                .snowplowDatabaseCollectorHostname(from.snowplowDatabaseCollectorHostname())
                .issuesCreateLimit(from.issuesCreateLimit())
                .issuesAnalyticsLimit(from.issuesAnalyticsLimit())
                .rawBlobRequestLimit(from.rawBlobRequestLimit())
                .rawBlobRequestLimitUnauthenticated(from.rawBlobRequestLimitUnauthenticated())
                .releaseEvidenceCollectionsLimitPerUser(from.releaseEvidenceCollectionsLimitPerUser())
                .releaseWritesLimitPerProject(from.releaseWritesLimitPerProject())
                .releaseWritesLimitPerUser(from.releaseWritesLimitPerUser())
                .releaseEvidenceMaxSizeBytes(from.releaseEvidenceMaxSizeBytes())
                .wikiPageMaxContentBytes(from.wikiPageMaxContentBytes())
                .wikiAsciidocAllowUriIncludes(from.wikiAsciidocAllowUriIncludes())
                .wikiReadRequestLimitUnauthenticated(from.wikiReadRequestLimitUnauthenticated())
                .descriptionAndNoteMaxSize(from.descriptionAndNoteMaxSize())
                .whatsNewVariant(from.whatsNewVariant())
                .flocEnabled(from.flocEnabled())
                .showMigrateFromJenkinsBanner(from.showMigrateFromJenkinsBanner())
                .enableArtifactExternalRedirectWarningPage(from.enableArtifactExternalRedirectWarningPage())
                .enableLanguageServerRestrictions(from.enableLanguageServerRestrictions())
                .enableMemberPromotionManagement(from.enableMemberPromotionManagement())
                .jiraConnectApplicationKey(from.jiraConnectApplicationKey())
                .jiraConnectPublicKeyStorageEnabled(from.jiraConnectPublicKeyStorageEnabled())
                .jiraConnectProxyUrl(from.jiraConnectProxyUrl())
                .jiraConnectDomainAllowlist(from.jiraConnectDomainAllowlist())
                .jiraConnectDomainAllowlistRaw(from.jiraConnectDomainAllowlistRaw())
                .jiraForgeAppId(from.jiraForgeAppId())
                .jiraConnectAdditionalAudienceUrl(from.jiraConnectAdditionalAudienceUrl())
                .bulkImportConcurrentPipelineBatchLimit(from.bulkImportConcurrentPipelineBatchLimit())
                .bulkImportEnabled(from.bulkImportEnabled())
                .bulkImportMaxDownloadFile(from.bulkImportMaxDownloadFile())
                .bulkImportMaxDownloadFileSize(from.bulkImportMaxDownloadFileSize())
                .concurrentRelationBatchExportLimit(from.concurrentRelationBatchExportLimit())
                .concurrentGithubImportJobsLimit(from.concurrentGithubImportJobsLimit())
                .concurrentBitbucketImportJobsLimit(from.concurrentBitbucketImportJobsLimit())
                .concurrentBitbucketServerImportJobsLimit(from.concurrentBitbucketServerImportJobsLimit())
                .concurrentPullRequestImportJobsLimit(from.concurrentPullRequestImportJobsLimit())
                .concurrentRelationExportLimit(from.concurrentRelationExportLimit())
                .autocompleteUsersLimit(from.autocompleteUsersLimit())
                .autocompleteUsersUnauthenticatedLimit(from.autocompleteUsersUnauthenticatedLimit())
                .gitPushPipelineLimit(from.gitPushPipelineLimit())
                .gitPushPerProjectLimit(from.gitPushPerProjectLimit())
                .gitTwoFactorSessionExpiry(from.gitTwoFactorSessionExpiry())
                .gitRateLimitUsersAllowlist(from.gitRateLimitUsersAllowlist())
                .gitRateLimitUsersAlertlist(from.gitRateLimitUsersAlertlist())
                .securityPolicyGlobalGroupApproversEnabled(from.securityPolicyGlobalGroupApproversEnabled())
                .securityTxtContent(from.securityTxtContent())
                .securityScanStaleAfterDays(from.securityScanStaleAfterDays())
                .securityApprovalPoliciesLimit(from.securityApprovalPoliciesLimit())
                .securityMrReportCacheLifetimeMinutes(from.securityMrReportCacheLifetimeMinutes())
                .slackAppEnabled(from.slackAppEnabled())
                .slackAppId(from.slackAppId())
                .slackAppSecret(from.slackAppSecret())
                .slackAppSigningSecret(from.slackAppSigningSecret())
                .slackAppVerificationToken(from.slackAppVerificationToken())
                .namespaceAggregationScheduleLeaseDurationInSeconds(from.namespaceAggregationScheduleLeaseDurationInSeconds())
                .downstreamPipelineTriggerLimitPerProjectUserSha(from.downstreamPipelineTriggerLimitPerProjectUserSha())
                .jobRetryLimitPerUserProject(from.jobRetryLimitPerUserProject())
                .jobPlayLimitPerUserProject(from.jobPlayLimitPerUserProject())
                .jobEraseLimitPerUserProject(from.jobEraseLimitPerUserProject())
                .jobCancelLimitPerUserProject(from.jobCancelLimitPerUserProject())
                .aiActionApiRateLimit(from.aiActionApiRateLimit())
                .aiAuditEventsStreamingEnabled(from.aiAuditEventsStreamingEnabled())
                .codeSuggestionsApiRateLimit(from.codeSuggestionsApiRateLimit())
                .codeDropdownCustomClients(from.codeDropdownCustomClients())
                .resourceUsageLimits(from.resourceUsageLimits())
                .resourceAccessTokenNotifyInherited(from.resourceAccessTokenNotifyInherited())
                .vscodeExtensionMarketplace(from.vscodeExtensionMarketplace())
                .vscodeExtensionMarketplaceEnabled(from.vscodeExtensionMarketplaceEnabled())
                .vscodeExtensionMarketplaceExtensionHostDomain(from.vscodeExtensionMarketplaceExtensionHostDomain())
                .vscodeExtensionMarketplaceSingleOriginFallbackEnabled(from.vscodeExtensionMarketplaceSingleOriginFallbackEnabled())
                .minimumLanguageServerVersion(from.minimumLanguageServerVersion())
                .minimumPasswordLength(from.minimumPasswordLength())
                .terraformStateEncryptionEnabled(from.terraformStateEncryptionEnabled())
                .loggingFieldSchemaVersion(from.loggingFieldSchemaVersion())
                .loggingFieldDualEmitTarget(from.loggingFieldDualEmitTarget())
                .rsaKeyRestriction(from.rsaKeyRestriction())
                .dsaKeyRestriction(from.dsaKeyRestriction())
                .ecdsaKeyRestriction(from.ecdsaKeyRestriction())
                .ecdsaSkKeyRestriction(from.ecdsaSkKeyRestriction())
                .ed25519KeyRestriction(from.ed25519KeyRestriction())
                .ed25519SkKeyRestriction(from.ed25519SkKeyRestriction())
                .archiveBuildsInHumanReadable(from.archiveBuildsInHumanReadable())
                .asciidocMaxIncludes(from.asciidocMaxIncludes())
                .authorizedKeysEnabled(from.authorizedKeysEnabled())
                .autoAcceptAwardedAchievements(from.autoAcceptAwardedAchievements())
                .autoDevopsDomain(from.autoDevopsDomain())
                .autoDevopsEnabled(from.autoDevopsEnabled())
                .autoBanUserOnExcessiveProjectsDownload(from.autoBanUserOnExcessiveProjectsDownload())
                .autoDuoCodeReviewEnabled(from.autoDuoCodeReviewEnabled())
                .autoDuoCodeReviewOnPushEnabled(from.autoDuoCodeReviewOnPushEnabled())
                .blockJwtForReclaimedPaths(from.blockJwtForReclaimedPaths())
                .canCreateGroup(from.canCreateGroup())
                .canCreateOrganization(from.canCreateOrganization())
                .commitEmailHostname(from.commitEmailHostname())
                .createOrganizationApiLimit(from.createOrganizationApiLimit())
                .customHttpCloneUrlRoot(from.customHttpCloneUrlRoot())
                .deleteInactiveProjects(from.deleteInactiveProjects())
                .deleteUnconfirmedUsers(from.deleteUnconfirmedUsers())
                .deleteMergedBranchesLimit(from.deleteMergedBranchesLimit())
                .deletionAdjournedPeriod(from.deletionAdjournedPeriod())
                .diffMaxCommits(from.diffMaxCommits())
                .diffMaxFiles(from.diffMaxFiles())
                .diffMaxLines(from.diffMaxLines())
                .diffMaxPatchBytes(from.diffMaxPatchBytes())
                .diffMaxVersions(from.diffMaxVersions())
                .dnsRebindingProtectionEnabled(from.dnsRebindingProtectionEnabled())
                .enforceTerms(from.enforceTerms())
                .enforceNamespaceStorageLimit(from.enforceNamespaceStorageLimit())
                .enforcePiplCompliance(from.enforcePiplCompliance())
                .enforceCiInboundJobTokenScopeEnabled(from.enforceCiInboundJobTokenScopeEnabled())
                .enforceEmailSubaddressRestrictions(from.enforceEmailSubaddressRestrictions())
                .enforceGranularTokens(from.enforceGranularTokens())
                .failedLoginAttemptsUnlockPeriodInMinutes(from.failedLoginAttemptsUnlockPeriodInMinutes())
                .featureFlagUserListWriteBytesLimitPerUser(from.featureFlagUserListWriteBytesLimitPerUser())
                .firstDayOfWeek(from.firstDayOfWeek())
                .githubGistsImportLimit(from.githubGistsImportLimit())
                .gitlabDedicatedInstance(from.gitlabDedicatedInstance())
                .gitlabEnvironmentToolkitInstance(from.gitlabEnvironmentToolkitInstance())
                .gitlabProductUsageDataEnabled(from.gitlabProductUsageDataEnabled())
                .gitlabShellOperationLimit(from.gitlabShellOperationLimit())
                .gitlabShellOperationPerActorLimit(from.gitlabShellOperationPerActorLimit())
                .groupsApiLimit(from.groupsApiLimit())
                .hashedStorageEnabled(from.hashedStorageEnabled())
                .helmMaxPackagesCount(from.helmMaxPackagesCount())
                .hideThirdPartyOffers(from.hideThirdPartyOffers())
                .inactiveProjectsDeleteAfterMonths(from.inactiveProjectsDeleteAfterMonths())
                .inactiveProjectsMinSizeMb(from.inactiveProjectsMinSizeMb())
                .inactiveProjectsSendWarningEmailAfterMonths(from.inactiveProjectsSendWarningEmailAfterMonths())
                .inactiveResourceAccessTokensDeleteAfterDays(from.inactiveResourceAccessTokensDeleteAfterDays())
                .includeOptionalMetricsInServicePing(from.includeOptionalMetricsInServicePing())
                .issuableCsvImportLimit(from.issuableCsvImportLimit())
                .keepLatestArtifact(from.keepLatestArtifact())
                .labelDeleteLimit(from.labelDeleteLimit())
                .membersDeleteLimit(from.membersDeleteLimit())
                .mirrorAvailable(from.mirrorAvailable())
                .mirrorCapacityThreshold(from.mirrorCapacityThreshold())
                .mirrorMaxCapacity(from.mirrorMaxCapacity())
                .mirrorMaxDelay(from.mirrorMaxDelay())
                .mlExperimentTrackingRunRetentionDays(from.mlExperimentTrackingRunRetentionDays())
                .notifyOnUnknownSignIn(from.notifyOnUnknownSignIn())
                .nugetSkipMetadataUrlValidation(from.nugetSkipMetadataUrlValidation())
                .offlineTransferExportsEnabled(from.offlineTransferExportsEnabled())
                .offlineTransferImportsEnabled(from.offlineTransferImportsEnabled())
                .packageRegistryAllowAnyoneToPullOption(from.packageRegistryAllowAnyoneToPullOption());
    }

    public GitLabSettingsUpdateOtherMoreBuilder localMarkdownVersion(final Integer localMarkdownVersion) {
        this.localMarkdownVersion = localMarkdownVersion;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder mailgunEventsEnabled(final Boolean mailgunEventsEnabled) {
        this.mailgunEventsEnabled = mailgunEventsEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder mailgunSigningKey(final String mailgunSigningKey) {
        this.mailgunSigningKey = mailgunSigningKey;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder snowplowEnabled(final Boolean snowplowEnabled) {
        this.snowplowEnabled = snowplowEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder snowplowCollectorHostname(final String snowplowCollectorHostname) {
        this.snowplowCollectorHostname = snowplowCollectorHostname;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder snowplowCookieDomain(final String snowplowCookieDomain) {
        this.snowplowCookieDomain = snowplowCookieDomain;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder snowplowAppId(final String snowplowAppId) {
        this.snowplowAppId = snowplowAppId;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder snowplowDatabaseCollectorHostname(final String snowplowDatabaseCollectorHostname) {
        this.snowplowDatabaseCollectorHostname = snowplowDatabaseCollectorHostname;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder issuesCreateLimit(final Integer issuesCreateLimit) {
        this.issuesCreateLimit = issuesCreateLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder issuesAnalyticsLimit(final Integer issuesAnalyticsLimit) {
        this.issuesAnalyticsLimit = issuesAnalyticsLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder rawBlobRequestLimit(final Integer rawBlobRequestLimit) {
        this.rawBlobRequestLimit = rawBlobRequestLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder rawBlobRequestLimitUnauthenticated(final Integer rawBlobRequestLimitUnauthenticated) {
        this.rawBlobRequestLimitUnauthenticated = rawBlobRequestLimitUnauthenticated;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder releaseEvidenceCollectionsLimitPerUser(final Integer releaseEvidenceCollectionsLimitPerUser) {
        this.releaseEvidenceCollectionsLimitPerUser = releaseEvidenceCollectionsLimitPerUser;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder releaseWritesLimitPerProject(final Integer releaseWritesLimitPerProject) {
        this.releaseWritesLimitPerProject = releaseWritesLimitPerProject;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder releaseWritesLimitPerUser(final Integer releaseWritesLimitPerUser) {
        this.releaseWritesLimitPerUser = releaseWritesLimitPerUser;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder releaseEvidenceMaxSizeBytes(final Long releaseEvidenceMaxSizeBytes) {
        this.releaseEvidenceMaxSizeBytes = releaseEvidenceMaxSizeBytes;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder wikiPageMaxContentBytes(final Long wikiPageMaxContentBytes) {
        this.wikiPageMaxContentBytes = wikiPageMaxContentBytes;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder wikiAsciidocAllowUriIncludes(final Boolean wikiAsciidocAllowUriIncludes) {
        this.wikiAsciidocAllowUriIncludes = wikiAsciidocAllowUriIncludes;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder wikiReadRequestLimitUnauthenticated(final String wikiReadRequestLimitUnauthenticated) {
        this.wikiReadRequestLimitUnauthenticated = wikiReadRequestLimitUnauthenticated;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder descriptionAndNoteMaxSize(final Long descriptionAndNoteMaxSize) {
        this.descriptionAndNoteMaxSize = descriptionAndNoteMaxSize;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder whatsNewVariant(final GitLabSettingsUpdateWhatsNewVariant whatsNewVariant) {
        this.whatsNewVariant = whatsNewVariant;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder flocEnabled(final Boolean flocEnabled) {
        this.flocEnabled = flocEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder showMigrateFromJenkinsBanner(final Boolean showMigrateFromJenkinsBanner) {
        this.showMigrateFromJenkinsBanner = showMigrateFromJenkinsBanner;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder enableArtifactExternalRedirectWarningPage(final Boolean enableArtifactExternalRedirectWarningPage) {
        this.enableArtifactExternalRedirectWarningPage = enableArtifactExternalRedirectWarningPage;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder enableLanguageServerRestrictions(final Boolean enableLanguageServerRestrictions) {
        this.enableLanguageServerRestrictions = enableLanguageServerRestrictions;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder enableMemberPromotionManagement(final String enableMemberPromotionManagement) {
        this.enableMemberPromotionManagement = enableMemberPromotionManagement;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder jiraConnectApplicationKey(final String jiraConnectApplicationKey) {
        this.jiraConnectApplicationKey = jiraConnectApplicationKey;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder jiraConnectPublicKeyStorageEnabled(final Boolean jiraConnectPublicKeyStorageEnabled) {
        this.jiraConnectPublicKeyStorageEnabled = jiraConnectPublicKeyStorageEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder jiraConnectProxyUrl(final String jiraConnectProxyUrl) {
        this.jiraConnectProxyUrl = jiraConnectProxyUrl;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder jiraConnectDomainAllowlist(final List<String> jiraConnectDomainAllowlist) {
        this.jiraConnectDomainAllowlist = jiraConnectDomainAllowlist;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder jiraConnectDomainAllowlistRaw(final String jiraConnectDomainAllowlistRaw) {
        this.jiraConnectDomainAllowlistRaw = jiraConnectDomainAllowlistRaw;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder jiraForgeAppId(final String jiraForgeAppId) {
        this.jiraForgeAppId = jiraForgeAppId;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder jiraConnectAdditionalAudienceUrl(final String jiraConnectAdditionalAudienceUrl) {
        this.jiraConnectAdditionalAudienceUrl = jiraConnectAdditionalAudienceUrl;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder bulkImportConcurrentPipelineBatchLimit(final Integer bulkImportConcurrentPipelineBatchLimit) {
        this.bulkImportConcurrentPipelineBatchLimit = bulkImportConcurrentPipelineBatchLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder bulkImportEnabled(final Boolean bulkImportEnabled) {
        this.bulkImportEnabled = bulkImportEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder bulkImportMaxDownloadFile(final Integer bulkImportMaxDownloadFile) {
        this.bulkImportMaxDownloadFile = bulkImportMaxDownloadFile;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder bulkImportMaxDownloadFileSize(final String bulkImportMaxDownloadFileSize) {
        this.bulkImportMaxDownloadFileSize = bulkImportMaxDownloadFileSize;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder concurrentRelationBatchExportLimit(final Integer concurrentRelationBatchExportLimit) {
        this.concurrentRelationBatchExportLimit = concurrentRelationBatchExportLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder concurrentGithubImportJobsLimit(final Integer concurrentGithubImportJobsLimit) {
        this.concurrentGithubImportJobsLimit = concurrentGithubImportJobsLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder concurrentBitbucketImportJobsLimit(final Integer concurrentBitbucketImportJobsLimit) {
        this.concurrentBitbucketImportJobsLimit = concurrentBitbucketImportJobsLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder concurrentBitbucketServerImportJobsLimit(final Integer concurrentBitbucketServerImportJobsLimit) {
        this.concurrentBitbucketServerImportJobsLimit = concurrentBitbucketServerImportJobsLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder concurrentPullRequestImportJobsLimit(final Integer concurrentPullRequestImportJobsLimit) {
        this.concurrentPullRequestImportJobsLimit = concurrentPullRequestImportJobsLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder concurrentRelationExportLimit(final String concurrentRelationExportLimit) {
        this.concurrentRelationExportLimit = concurrentRelationExportLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder autocompleteUsersLimit(final Integer autocompleteUsersLimit) {
        this.autocompleteUsersLimit = autocompleteUsersLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder autocompleteUsersUnauthenticatedLimit(final Integer autocompleteUsersUnauthenticatedLimit) {
        this.autocompleteUsersUnauthenticatedLimit = autocompleteUsersUnauthenticatedLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder gitPushPipelineLimit(final Integer gitPushPipelineLimit) {
        this.gitPushPipelineLimit = gitPushPipelineLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder gitPushPerProjectLimit(final Integer gitPushPerProjectLimit) {
        this.gitPushPerProjectLimit = gitPushPerProjectLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder gitTwoFactorSessionExpiry(final Integer gitTwoFactorSessionExpiry) {
        this.gitTwoFactorSessionExpiry = gitTwoFactorSessionExpiry;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder gitRateLimitUsersAllowlist(final List<String> gitRateLimitUsersAllowlist) {
        this.gitRateLimitUsersAllowlist = gitRateLimitUsersAllowlist;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder gitRateLimitUsersAlertlist(final List<Long> gitRateLimitUsersAlertlist) {
        this.gitRateLimitUsersAlertlist = gitRateLimitUsersAlertlist;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder securityPolicyGlobalGroupApproversEnabled(final Boolean securityPolicyGlobalGroupApproversEnabled) {
        this.securityPolicyGlobalGroupApproversEnabled = securityPolicyGlobalGroupApproversEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder securityTxtContent(final String securityTxtContent) {
        this.securityTxtContent = securityTxtContent;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder securityScanStaleAfterDays(final Integer securityScanStaleAfterDays) {
        this.securityScanStaleAfterDays = securityScanStaleAfterDays;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder securityApprovalPoliciesLimit(final String securityApprovalPoliciesLimit) {
        this.securityApprovalPoliciesLimit = securityApprovalPoliciesLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder securityMrReportCacheLifetimeMinutes(final String securityMrReportCacheLifetimeMinutes) {
        this.securityMrReportCacheLifetimeMinutes = securityMrReportCacheLifetimeMinutes;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder slackAppEnabled(final Boolean slackAppEnabled) {
        this.slackAppEnabled = slackAppEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder slackAppId(final String slackAppId) {
        this.slackAppId = slackAppId;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder slackAppSecret(final String slackAppSecret) {
        this.slackAppSecret = slackAppSecret;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder slackAppSigningSecret(final String slackAppSigningSecret) {
        this.slackAppSigningSecret = slackAppSigningSecret;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder slackAppVerificationToken(final String slackAppVerificationToken) {
        this.slackAppVerificationToken = slackAppVerificationToken;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder namespaceAggregationScheduleLeaseDurationInSeconds(final Integer namespaceAggregationScheduleLeaseDurationInSeconds) {
        this.namespaceAggregationScheduleLeaseDurationInSeconds = namespaceAggregationScheduleLeaseDurationInSeconds;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder downstreamPipelineTriggerLimitPerProjectUserSha(final Integer downstreamPipelineTriggerLimitPerProjectUserSha) {
        this.downstreamPipelineTriggerLimitPerProjectUserSha = downstreamPipelineTriggerLimitPerProjectUserSha;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder jobRetryLimitPerUserProject(final Integer jobRetryLimitPerUserProject) {
        this.jobRetryLimitPerUserProject = jobRetryLimitPerUserProject;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder jobPlayLimitPerUserProject(final Integer jobPlayLimitPerUserProject) {
        this.jobPlayLimitPerUserProject = jobPlayLimitPerUserProject;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder jobEraseLimitPerUserProject(final Integer jobEraseLimitPerUserProject) {
        this.jobEraseLimitPerUserProject = jobEraseLimitPerUserProject;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder jobCancelLimitPerUserProject(final Integer jobCancelLimitPerUserProject) {
        this.jobCancelLimitPerUserProject = jobCancelLimitPerUserProject;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder aiActionApiRateLimit(final Integer aiActionApiRateLimit) {
        this.aiActionApiRateLimit = aiActionApiRateLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder aiAuditEventsStreamingEnabled(final String aiAuditEventsStreamingEnabled) {
        this.aiAuditEventsStreamingEnabled = aiAuditEventsStreamingEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder codeSuggestionsApiRateLimit(final Integer codeSuggestionsApiRateLimit) {
        this.codeSuggestionsApiRateLimit = codeSuggestionsApiRateLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder codeDropdownCustomClients(final List<GitLabSettingsUpdateCodeDropdownCustomClient> codeDropdownCustomClients) {
        this.codeDropdownCustomClients = codeDropdownCustomClients;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder resourceUsageLimits(final Map<String, Object> resourceUsageLimits) {
        this.resourceUsageLimits = resourceUsageLimits;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder resourceAccessTokenNotifyInherited(final String resourceAccessTokenNotifyInherited) {
        this.resourceAccessTokenNotifyInherited = resourceAccessTokenNotifyInherited;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder vscodeExtensionMarketplace(final GitLabSettingsUpdateVscodeExtensionMarketplace vscodeExtensionMarketplace) {
        this.vscodeExtensionMarketplace = vscodeExtensionMarketplace;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder vscodeExtensionMarketplaceEnabled(final String vscodeExtensionMarketplaceEnabled) {
        this.vscodeExtensionMarketplaceEnabled = vscodeExtensionMarketplaceEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder vscodeExtensionMarketplaceExtensionHostDomain(final String vscodeExtensionMarketplaceExtensionHostDomain) {
        this.vscodeExtensionMarketplaceExtensionHostDomain = vscodeExtensionMarketplaceExtensionHostDomain;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder vscodeExtensionMarketplaceSingleOriginFallbackEnabled(final String vscodeExtensionMarketplaceSingleOriginFallbackEnabled) {
        this.vscodeExtensionMarketplaceSingleOriginFallbackEnabled = vscodeExtensionMarketplaceSingleOriginFallbackEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder minimumLanguageServerVersion(final String minimumLanguageServerVersion) {
        this.minimumLanguageServerVersion = minimumLanguageServerVersion;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder minimumPasswordLength(final String minimumPasswordLength) {
        this.minimumPasswordLength = minimumPasswordLength;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder terraformStateEncryptionEnabled(final Boolean terraformStateEncryptionEnabled) {
        this.terraformStateEncryptionEnabled = terraformStateEncryptionEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder loggingFieldSchemaVersion(final GitLabSettingsUpdateLoggingFieldSchemaVersion loggingFieldSchemaVersion) {
        this.loggingFieldSchemaVersion = loggingFieldSchemaVersion;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder loggingFieldDualEmitTarget(final OptionalNull<GitLabSettingsUpdateLoggingFieldDualEmitTarget> loggingFieldDualEmitTarget) {
        this.loggingFieldDualEmitTarget = loggingFieldDualEmitTarget;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder rsaKeyRestriction(final GitLabSettingsUpdateRsaKeyRestriction rsaKeyRestriction) {
        this.rsaKeyRestriction = rsaKeyRestriction;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder dsaKeyRestriction(final GitLabSettingsUpdateDsaKeyRestriction dsaKeyRestriction) {
        this.dsaKeyRestriction = dsaKeyRestriction;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder ecdsaKeyRestriction(final GitLabSettingsUpdateEcdsaKeyRestriction ecdsaKeyRestriction) {
        this.ecdsaKeyRestriction = ecdsaKeyRestriction;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder ecdsaSkKeyRestriction(final GitLabSettingsUpdateEcdsaSkKeyRestriction ecdsaSkKeyRestriction) {
        this.ecdsaSkKeyRestriction = ecdsaSkKeyRestriction;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder ed25519KeyRestriction(final GitLabSettingsUpdateEd25519KeyRestriction ed25519KeyRestriction) {
        this.ed25519KeyRestriction = ed25519KeyRestriction;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder ed25519SkKeyRestriction(final GitLabSettingsUpdateEd25519SkKeyRestriction ed25519SkKeyRestriction) {
        this.ed25519SkKeyRestriction = ed25519SkKeyRestriction;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder archiveBuildsInHumanReadable(final String archiveBuildsInHumanReadable) {
        this.archiveBuildsInHumanReadable = archiveBuildsInHumanReadable;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder asciidocMaxIncludes(final String asciidocMaxIncludes) {
        this.asciidocMaxIncludes = asciidocMaxIncludes;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder authorizedKeysEnabled(final String authorizedKeysEnabled) {
        this.authorizedKeysEnabled = authorizedKeysEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder autoAcceptAwardedAchievements(final String autoAcceptAwardedAchievements) {
        this.autoAcceptAwardedAchievements = autoAcceptAwardedAchievements;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder autoDevopsDomain(final String autoDevopsDomain) {
        this.autoDevopsDomain = autoDevopsDomain;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder autoDevopsEnabled(final String autoDevopsEnabled) {
        this.autoDevopsEnabled = autoDevopsEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder autoBanUserOnExcessiveProjectsDownload(final Boolean autoBanUserOnExcessiveProjectsDownload) {
        this.autoBanUserOnExcessiveProjectsDownload = autoBanUserOnExcessiveProjectsDownload;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder autoDuoCodeReviewEnabled(final Boolean autoDuoCodeReviewEnabled) {
        this.autoDuoCodeReviewEnabled = autoDuoCodeReviewEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder autoDuoCodeReviewOnPushEnabled(final String autoDuoCodeReviewOnPushEnabled) {
        this.autoDuoCodeReviewOnPushEnabled = autoDuoCodeReviewOnPushEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder blockJwtForReclaimedPaths(final String blockJwtForReclaimedPaths) {
        this.blockJwtForReclaimedPaths = blockJwtForReclaimedPaths;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder canCreateGroup(final String canCreateGroup) {
        this.canCreateGroup = canCreateGroup;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder canCreateOrganization(final String canCreateOrganization) {
        this.canCreateOrganization = canCreateOrganization;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder commitEmailHostname(final String commitEmailHostname) {
        this.commitEmailHostname = commitEmailHostname;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder createOrganizationApiLimit(final String createOrganizationApiLimit) {
        this.createOrganizationApiLimit = createOrganizationApiLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder customHttpCloneUrlRoot(final String customHttpCloneUrlRoot) {
        this.customHttpCloneUrlRoot = customHttpCloneUrlRoot;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder deleteInactiveProjects(final String deleteInactiveProjects) {
        this.deleteInactiveProjects = deleteInactiveProjects;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder deleteUnconfirmedUsers(final String deleteUnconfirmedUsers) {
        this.deleteUnconfirmedUsers = deleteUnconfirmedUsers;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder deleteMergedBranchesLimit(final String deleteMergedBranchesLimit) {
        this.deleteMergedBranchesLimit = deleteMergedBranchesLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder deletionAdjournedPeriod(final String deletionAdjournedPeriod) {
        this.deletionAdjournedPeriod = deletionAdjournedPeriod;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder diffMaxCommits(final String diffMaxCommits) {
        this.diffMaxCommits = diffMaxCommits;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder diffMaxFiles(final String diffMaxFiles) {
        this.diffMaxFiles = diffMaxFiles;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder diffMaxLines(final String diffMaxLines) {
        this.diffMaxLines = diffMaxLines;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder diffMaxPatchBytes(final String diffMaxPatchBytes) {
        this.diffMaxPatchBytes = diffMaxPatchBytes;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder diffMaxVersions(final String diffMaxVersions) {
        this.diffMaxVersions = diffMaxVersions;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder dnsRebindingProtectionEnabled(final String dnsRebindingProtectionEnabled) {
        this.dnsRebindingProtectionEnabled = dnsRebindingProtectionEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder enforceTerms(final String enforceTerms) {
        this.enforceTerms = enforceTerms;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder enforceNamespaceStorageLimit(final String enforceNamespaceStorageLimit) {
        this.enforceNamespaceStorageLimit = enforceNamespaceStorageLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder enforcePiplCompliance(final String enforcePiplCompliance) {
        this.enforcePiplCompliance = enforcePiplCompliance;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder enforceCiInboundJobTokenScopeEnabled(final String enforceCiInboundJobTokenScopeEnabled) {
        this.enforceCiInboundJobTokenScopeEnabled = enforceCiInboundJobTokenScopeEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder enforceEmailSubaddressRestrictions(final String enforceEmailSubaddressRestrictions) {
        this.enforceEmailSubaddressRestrictions = enforceEmailSubaddressRestrictions;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder enforceGranularTokens(final String enforceGranularTokens) {
        this.enforceGranularTokens = enforceGranularTokens;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder failedLoginAttemptsUnlockPeriodInMinutes(final String failedLoginAttemptsUnlockPeriodInMinutes) {
        this.failedLoginAttemptsUnlockPeriodInMinutes = failedLoginAttemptsUnlockPeriodInMinutes;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder featureFlagUserListWriteBytesLimitPerUser(final Integer featureFlagUserListWriteBytesLimitPerUser) {
        this.featureFlagUserListWriteBytesLimitPerUser = featureFlagUserListWriteBytesLimitPerUser;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder firstDayOfWeek(final String firstDayOfWeek) {
        this.firstDayOfWeek = firstDayOfWeek;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder githubGistsImportLimit(final String githubGistsImportLimit) {
        this.githubGistsImportLimit = githubGistsImportLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder gitlabDedicatedInstance(final String gitlabDedicatedInstance) {
        this.gitlabDedicatedInstance = gitlabDedicatedInstance;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder gitlabEnvironmentToolkitInstance(final String gitlabEnvironmentToolkitInstance) {
        this.gitlabEnvironmentToolkitInstance = gitlabEnvironmentToolkitInstance;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder gitlabProductUsageDataEnabled(final String gitlabProductUsageDataEnabled) {
        this.gitlabProductUsageDataEnabled = gitlabProductUsageDataEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder gitlabShellOperationLimit(final String gitlabShellOperationLimit) {
        this.gitlabShellOperationLimit = gitlabShellOperationLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder gitlabShellOperationPerActorLimit(final Integer gitlabShellOperationPerActorLimit) {
        this.gitlabShellOperationPerActorLimit = gitlabShellOperationPerActorLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder groupsApiLimit(final String groupsApiLimit) {
        this.groupsApiLimit = groupsApiLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder hashedStorageEnabled(final String hashedStorageEnabled) {
        this.hashedStorageEnabled = hashedStorageEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder helmMaxPackagesCount(final String helmMaxPackagesCount) {
        this.helmMaxPackagesCount = helmMaxPackagesCount;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder hideThirdPartyOffers(final String hideThirdPartyOffers) {
        this.hideThirdPartyOffers = hideThirdPartyOffers;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder inactiveProjectsDeleteAfterMonths(final String inactiveProjectsDeleteAfterMonths) {
        this.inactiveProjectsDeleteAfterMonths = inactiveProjectsDeleteAfterMonths;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder inactiveProjectsMinSizeMb(final String inactiveProjectsMinSizeMb) {
        this.inactiveProjectsMinSizeMb = inactiveProjectsMinSizeMb;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder inactiveProjectsSendWarningEmailAfterMonths(final String inactiveProjectsSendWarningEmailAfterMonths) {
        this.inactiveProjectsSendWarningEmailAfterMonths = inactiveProjectsSendWarningEmailAfterMonths;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder inactiveResourceAccessTokensDeleteAfterDays(final String inactiveResourceAccessTokensDeleteAfterDays) {
        this.inactiveResourceAccessTokensDeleteAfterDays = inactiveResourceAccessTokensDeleteAfterDays;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder includeOptionalMetricsInServicePing(final String includeOptionalMetricsInServicePing) {
        this.includeOptionalMetricsInServicePing = includeOptionalMetricsInServicePing;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder issuableCsvImportLimit(final String issuableCsvImportLimit) {
        this.issuableCsvImportLimit = issuableCsvImportLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder keepLatestArtifact(final String keepLatestArtifact) {
        this.keepLatestArtifact = keepLatestArtifact;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder labelDeleteLimit(final String labelDeleteLimit) {
        this.labelDeleteLimit = labelDeleteLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder membersDeleteLimit(final String membersDeleteLimit) {
        this.membersDeleteLimit = membersDeleteLimit;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder mirrorAvailable(final String mirrorAvailable) {
        this.mirrorAvailable = mirrorAvailable;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder mirrorCapacityThreshold(final String mirrorCapacityThreshold) {
        this.mirrorCapacityThreshold = mirrorCapacityThreshold;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder mirrorMaxCapacity(final String mirrorMaxCapacity) {
        this.mirrorMaxCapacity = mirrorMaxCapacity;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder mirrorMaxDelay(final String mirrorMaxDelay) {
        this.mirrorMaxDelay = mirrorMaxDelay;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder mlExperimentTrackingRunRetentionDays(final Integer mlExperimentTrackingRunRetentionDays) {
        this.mlExperimentTrackingRunRetentionDays = mlExperimentTrackingRunRetentionDays;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder notifyOnUnknownSignIn(final String notifyOnUnknownSignIn) {
        this.notifyOnUnknownSignIn = notifyOnUnknownSignIn;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder nugetSkipMetadataUrlValidation(final String nugetSkipMetadataUrlValidation) {
        this.nugetSkipMetadataUrlValidation = nugetSkipMetadataUrlValidation;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder offlineTransferExportsEnabled(final String offlineTransferExportsEnabled) {
        this.offlineTransferExportsEnabled = offlineTransferExportsEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder offlineTransferImportsEnabled(final String offlineTransferImportsEnabled) {
        this.offlineTransferImportsEnabled = offlineTransferImportsEnabled;
        return this;
    }

    public GitLabSettingsUpdateOtherMoreBuilder packageRegistryAllowAnyoneToPullOption(final String packageRegistryAllowAnyoneToPullOption) {
        this.packageRegistryAllowAnyoneToPullOption = packageRegistryAllowAnyoneToPullOption;
        return this;
    }

    public GitLabSettingsUpdateOtherMore build() {
        return new GitLabSettingsUpdateOtherMore(localMarkdownVersion, mailgunEventsEnabled, mailgunSigningKey, snowplowEnabled, snowplowCollectorHostname, snowplowCookieDomain, snowplowAppId, snowplowDatabaseCollectorHostname, issuesCreateLimit, issuesAnalyticsLimit, rawBlobRequestLimit, rawBlobRequestLimitUnauthenticated, releaseEvidenceCollectionsLimitPerUser, releaseWritesLimitPerProject, releaseWritesLimitPerUser, releaseEvidenceMaxSizeBytes, wikiPageMaxContentBytes, wikiAsciidocAllowUriIncludes, wikiReadRequestLimitUnauthenticated, descriptionAndNoteMaxSize, whatsNewVariant, flocEnabled, showMigrateFromJenkinsBanner, enableArtifactExternalRedirectWarningPage, enableLanguageServerRestrictions, enableMemberPromotionManagement, jiraConnectApplicationKey, jiraConnectPublicKeyStorageEnabled, jiraConnectProxyUrl, jiraConnectDomainAllowlist, jiraConnectDomainAllowlistRaw, jiraForgeAppId, jiraConnectAdditionalAudienceUrl, bulkImportConcurrentPipelineBatchLimit, bulkImportEnabled, bulkImportMaxDownloadFile, bulkImportMaxDownloadFileSize, concurrentRelationBatchExportLimit, concurrentGithubImportJobsLimit, concurrentBitbucketImportJobsLimit, concurrentBitbucketServerImportJobsLimit, concurrentPullRequestImportJobsLimit, concurrentRelationExportLimit, autocompleteUsersLimit, autocompleteUsersUnauthenticatedLimit, gitPushPipelineLimit, gitPushPerProjectLimit, gitTwoFactorSessionExpiry, gitRateLimitUsersAllowlist, gitRateLimitUsersAlertlist, securityPolicyGlobalGroupApproversEnabled, securityTxtContent, securityScanStaleAfterDays, securityApprovalPoliciesLimit, securityMrReportCacheLifetimeMinutes, slackAppEnabled, slackAppId, slackAppSecret, slackAppSigningSecret, slackAppVerificationToken, namespaceAggregationScheduleLeaseDurationInSeconds, downstreamPipelineTriggerLimitPerProjectUserSha, jobRetryLimitPerUserProject, jobPlayLimitPerUserProject, jobEraseLimitPerUserProject, jobCancelLimitPerUserProject, aiActionApiRateLimit, aiAuditEventsStreamingEnabled, codeSuggestionsApiRateLimit, codeDropdownCustomClients, resourceUsageLimits, resourceAccessTokenNotifyInherited, vscodeExtensionMarketplace, vscodeExtensionMarketplaceEnabled, vscodeExtensionMarketplaceExtensionHostDomain, vscodeExtensionMarketplaceSingleOriginFallbackEnabled, minimumLanguageServerVersion, minimumPasswordLength, terraformStateEncryptionEnabled, loggingFieldSchemaVersion, loggingFieldDualEmitTarget, rsaKeyRestriction, dsaKeyRestriction, ecdsaKeyRestriction, ecdsaSkKeyRestriction, ed25519KeyRestriction, ed25519SkKeyRestriction, archiveBuildsInHumanReadable, asciidocMaxIncludes, authorizedKeysEnabled, autoAcceptAwardedAchievements, autoDevopsDomain, autoDevopsEnabled, autoBanUserOnExcessiveProjectsDownload, autoDuoCodeReviewEnabled, autoDuoCodeReviewOnPushEnabled, blockJwtForReclaimedPaths, canCreateGroup, canCreateOrganization, commitEmailHostname, createOrganizationApiLimit, customHttpCloneUrlRoot, deleteInactiveProjects, deleteUnconfirmedUsers, deleteMergedBranchesLimit, deletionAdjournedPeriod, diffMaxCommits, diffMaxFiles, diffMaxLines, diffMaxPatchBytes, diffMaxVersions, dnsRebindingProtectionEnabled, enforceTerms, enforceNamespaceStorageLimit, enforcePiplCompliance, enforceCiInboundJobTokenScopeEnabled, enforceEmailSubaddressRestrictions, enforceGranularTokens, failedLoginAttemptsUnlockPeriodInMinutes, featureFlagUserListWriteBytesLimitPerUser, firstDayOfWeek, githubGistsImportLimit, gitlabDedicatedInstance, gitlabEnvironmentToolkitInstance, gitlabProductUsageDataEnabled, gitlabShellOperationLimit, gitlabShellOperationPerActorLimit, groupsApiLimit, hashedStorageEnabled, helmMaxPackagesCount, hideThirdPartyOffers, inactiveProjectsDeleteAfterMonths, inactiveProjectsMinSizeMb, inactiveProjectsSendWarningEmailAfterMonths, inactiveResourceAccessTokensDeleteAfterDays, includeOptionalMetricsInServicePing, issuableCsvImportLimit, keepLatestArtifact, labelDeleteLimit, membersDeleteLimit, mirrorAvailable, mirrorCapacityThreshold, mirrorMaxCapacity, mirrorMaxDelay, mlExperimentTrackingRunRetentionDays, notifyOnUnknownSignIn, nugetSkipMetadataUrlValidation, offlineTransferExportsEnabled, offlineTransferImportsEnabled, packageRegistryAllowAnyoneToPullOption);
    }
}
