package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupUpdatePayloadBuilder {

    private String name;
    private String path;
    private GitLabGroupUpdateSharedRunnersSetting sharedRunnersSetting;
    private String description;
    private GitLabGroupUpdateVisibility visibility;
    private Boolean shareWithGroupLock;
    private Boolean requireTwoFactorAuthentication;
    private Integer twoFactorGracePeriod;
    private GitLabGroupUpdateProjectCreationLevel projectCreationLevel;
    private Boolean autoDevopsEnabled;
    private GitLabGroupUpdateSubgroupCreationLevel subgroupCreationLevel;
    private Boolean emailsDisabled;
    private Boolean emailsEnabled;
    private Boolean showDiffPreviewInEmail;
    private Boolean mentionsDisabled;
    private Boolean lfsEnabled;
    private Boolean requestAccessEnabled;
    private String defaultBranch;
    private GitLabGroupUpdateDefaultBranchProtection defaultBranchProtection;
    private GitLabGroupUpdateDefaultBranchProtectionDefaults defaultBranchProtectionDefaults;
    private GitLabGroupUpdateEnabledGitAccessProtocol enabledGitAccessProtocol;
    private Boolean crmEnabled;
    private Boolean resourceAccessTokenNotifyInherited;
    private Boolean lockResourceAccessTokenNotifyInherited;
    private Boolean membershipLock;
    private String ldapCn;
    private Integer ldapAccess;
    private Integer sharedRunnersMinutesLimit;
    private Integer extraSharedRunnersMinutesLimit;
    private GitLabGroupUpdateWikiAccessLevel wikiAccessLevel;
    private GitLabGroupUpdateDuoAvailability duoAvailability;
    private Boolean duoRemoteFlowsAvailability;
    private Boolean duoFoundationalFlowsAvailability;
    private Boolean duoScheduledAutomationsAvailability;
    private Boolean duoCodeSuggestionsAvailability;
    private Boolean duoCustomAgentsAvailability;
    private Boolean duoCustomFlowsAvailability;
    private Boolean duoExternalAgentsAvailability;
    private GitLabGroupUpdateToolApprovalForSessionAvailability toolApprovalForSessionAvailability;
    private GitLabGroupUpdateDuoAutoModeAvailability duoAutoModeAvailability;
    private Boolean amazonQAutoReviewEnabled;
    private Boolean experimentFeaturesEnabled;
    private Boolean modelPromptCacheEnabled;
    private List<GitLabGroupUpdateFoundationalAgentsStatuse> foundationalAgentsStatuses;
    private GitLabGroupUpdateAiSettingsAttributes aiSettingsAttributes;
    private Boolean preventSharingGroupsOutsideHierarchy;
    private String stepUpAuthRequiredOauthProvider;
    private Boolean lockMathRenderingLimitsEnabled;
    private Boolean mathRenderingLimitsEnabled;
    private Boolean requireShaForMerge;
    private Boolean lockRequireShaForMerge;
    private Long maxArtifactsSize;
    private Long fileTemplateProjectId;
    private Boolean preventForkingOutsideGroup;
    private Integer uniqueProjectDownloadLimit;
    private Integer uniqueProjectDownloadLimitIntervalInSeconds;
    private List<String> uniqueProjectDownloadLimitAllowlist;
    private List<Long> uniqueProjectDownloadLimitAlertlist;
    private Boolean autoBanUserOnExcessiveProjectsDownload;
    private String ipRestrictionRanges;
    private String allowedEmailDomainsList;
    private Boolean serviceAccessTokensExpirationEnforced;
    private Boolean duoCoreFeaturesEnabled;
    private Boolean duoFeaturesEnabled;
    private Boolean lockDuoFeaturesEnabled;
    private Boolean autoDuoCodeReviewEnabled;
    private Boolean duoCodeReviewDecisionsEnabled;
    private Boolean duoCodeReviewLevelAllowed;
    private GitLabGroupUpdateDuoCodeReviewDefaultLevel duoCodeReviewDefaultLevel;
    private Boolean aiAuditEventsStorageEnabled;
    private Boolean lockAiAuditEventsStorageEnabled;
    private Boolean aiGovernanceEnabled;
    private Boolean lockAiGovernanceEnabled;
    private Boolean aiGovernanceDapDashboardEnabled;
    private Boolean lockAiGovernanceDapDashboardEnabled;
    private Boolean aiGovernanceExternalAgentsDashboardEnabled;
    private Boolean lockAiGovernanceExternalAgentsDashboardEnabled;
    private Boolean aiGovernanceMcpAuditingEnabled;
    private Boolean lockAiGovernanceMcpAuditingEnabled;
    private Boolean webBasedCommitSigningEnabled;
    private Boolean onlyAllowMergeIfPipelineSucceeds;
    private Boolean allowMergeOnSkippedPipeline;
    private Boolean onlyAllowMergeIfAllDiscussionsAreResolved;
    private List<String> enabledFoundationalFlows;
    private Long duoTemplateProjectId;
    private Boolean allowPersonalSnippets;
    private List<GitLabGroupUpdateDuoNamespaceAccessRule> duoNamespaceAccessRules;
    private Boolean builtInProjectTemplatesEnabled;
    private Boolean lockBuiltInProjectTemplatesEnabled;
    private Boolean createCodeReviewFlowConsent;

    private GitLabGroupUpdatePayloadBuilder() {}

    public static GitLabGroupUpdatePayloadBuilder builder() {
        return new GitLabGroupUpdatePayloadBuilder();
    }

    public static GitLabGroupUpdatePayloadBuilder builder(final GitLabGroupUpdatePayload from) {
        return new GitLabGroupUpdatePayloadBuilder()
                .name(from.name())
                .path(from.path())
                .sharedRunnersSetting(from.sharedRunnersSetting())
                .description(from.description())
                .visibility(from.visibility())
                .shareWithGroupLock(from.shareWithGroupLock())
                .requireTwoFactorAuthentication(from.requireTwoFactorAuthentication())
                .twoFactorGracePeriod(from.twoFactorGracePeriod())
                .projectCreationLevel(from.projectCreationLevel())
                .autoDevopsEnabled(from.autoDevopsEnabled())
                .subgroupCreationLevel(from.subgroupCreationLevel())
                .emailsDisabled(from.emailsDisabled())
                .emailsEnabled(from.emailsEnabled())
                .showDiffPreviewInEmail(from.showDiffPreviewInEmail())
                .mentionsDisabled(from.mentionsDisabled())
                .lfsEnabled(from.lfsEnabled())
                .requestAccessEnabled(from.requestAccessEnabled())
                .defaultBranch(from.defaultBranch())
                .defaultBranchProtection(from.defaultBranchProtection())
                .defaultBranchProtectionDefaults(from.defaultBranchProtectionDefaults())
                .enabledGitAccessProtocol(from.enabledGitAccessProtocol())
                .crmEnabled(from.crmEnabled())
                .resourceAccessTokenNotifyInherited(from.resourceAccessTokenNotifyInherited())
                .lockResourceAccessTokenNotifyInherited(from.lockResourceAccessTokenNotifyInherited())
                .membershipLock(from.membershipLock())
                .ldapCn(from.ldapCn())
                .ldapAccess(from.ldapAccess())
                .sharedRunnersMinutesLimit(from.sharedRunnersMinutesLimit())
                .extraSharedRunnersMinutesLimit(from.extraSharedRunnersMinutesLimit())
                .wikiAccessLevel(from.wikiAccessLevel())
                .duoAvailability(from.duoAvailability())
                .duoRemoteFlowsAvailability(from.duoRemoteFlowsAvailability())
                .duoFoundationalFlowsAvailability(from.duoFoundationalFlowsAvailability())
                .duoScheduledAutomationsAvailability(from.duoScheduledAutomationsAvailability())
                .duoCodeSuggestionsAvailability(from.duoCodeSuggestionsAvailability())
                .duoCustomAgentsAvailability(from.duoCustomAgentsAvailability())
                .duoCustomFlowsAvailability(from.duoCustomFlowsAvailability())
                .duoExternalAgentsAvailability(from.duoExternalAgentsAvailability())
                .toolApprovalForSessionAvailability(from.toolApprovalForSessionAvailability())
                .duoAutoModeAvailability(from.duoAutoModeAvailability())
                .amazonQAutoReviewEnabled(from.amazonQAutoReviewEnabled())
                .experimentFeaturesEnabled(from.experimentFeaturesEnabled())
                .modelPromptCacheEnabled(from.modelPromptCacheEnabled())
                .foundationalAgentsStatuses(from.foundationalAgentsStatuses())
                .aiSettingsAttributes(from.aiSettingsAttributes())
                .preventSharingGroupsOutsideHierarchy(from.preventSharingGroupsOutsideHierarchy())
                .stepUpAuthRequiredOauthProvider(from.stepUpAuthRequiredOauthProvider())
                .lockMathRenderingLimitsEnabled(from.lockMathRenderingLimitsEnabled())
                .mathRenderingLimitsEnabled(from.mathRenderingLimitsEnabled())
                .requireShaForMerge(from.requireShaForMerge())
                .lockRequireShaForMerge(from.lockRequireShaForMerge())
                .maxArtifactsSize(from.maxArtifactsSize())
                .fileTemplateProjectId(from.fileTemplateProjectId())
                .preventForkingOutsideGroup(from.preventForkingOutsideGroup())
                .uniqueProjectDownloadLimit(from.uniqueProjectDownloadLimit())
                .uniqueProjectDownloadLimitIntervalInSeconds(from.uniqueProjectDownloadLimitIntervalInSeconds())
                .uniqueProjectDownloadLimitAllowlist(from.uniqueProjectDownloadLimitAllowlist())
                .uniqueProjectDownloadLimitAlertlist(from.uniqueProjectDownloadLimitAlertlist())
                .autoBanUserOnExcessiveProjectsDownload(from.autoBanUserOnExcessiveProjectsDownload())
                .ipRestrictionRanges(from.ipRestrictionRanges())
                .allowedEmailDomainsList(from.allowedEmailDomainsList())
                .serviceAccessTokensExpirationEnforced(from.serviceAccessTokensExpirationEnforced())
                .duoCoreFeaturesEnabled(from.duoCoreFeaturesEnabled())
                .duoFeaturesEnabled(from.duoFeaturesEnabled())
                .lockDuoFeaturesEnabled(from.lockDuoFeaturesEnabled())
                .autoDuoCodeReviewEnabled(from.autoDuoCodeReviewEnabled())
                .duoCodeReviewDecisionsEnabled(from.duoCodeReviewDecisionsEnabled())
                .duoCodeReviewLevelAllowed(from.duoCodeReviewLevelAllowed())
                .duoCodeReviewDefaultLevel(from.duoCodeReviewDefaultLevel())
                .aiAuditEventsStorageEnabled(from.aiAuditEventsStorageEnabled())
                .lockAiAuditEventsStorageEnabled(from.lockAiAuditEventsStorageEnabled())
                .aiGovernanceEnabled(from.aiGovernanceEnabled())
                .lockAiGovernanceEnabled(from.lockAiGovernanceEnabled())
                .aiGovernanceDapDashboardEnabled(from.aiGovernanceDapDashboardEnabled())
                .lockAiGovernanceDapDashboardEnabled(from.lockAiGovernanceDapDashboardEnabled())
                .aiGovernanceExternalAgentsDashboardEnabled(from.aiGovernanceExternalAgentsDashboardEnabled())
                .lockAiGovernanceExternalAgentsDashboardEnabled(from.lockAiGovernanceExternalAgentsDashboardEnabled())
                .aiGovernanceMcpAuditingEnabled(from.aiGovernanceMcpAuditingEnabled())
                .lockAiGovernanceMcpAuditingEnabled(from.lockAiGovernanceMcpAuditingEnabled())
                .webBasedCommitSigningEnabled(from.webBasedCommitSigningEnabled())
                .onlyAllowMergeIfPipelineSucceeds(from.onlyAllowMergeIfPipelineSucceeds())
                .allowMergeOnSkippedPipeline(from.allowMergeOnSkippedPipeline())
                .onlyAllowMergeIfAllDiscussionsAreResolved(from.onlyAllowMergeIfAllDiscussionsAreResolved())
                .enabledFoundationalFlows(from.enabledFoundationalFlows())
                .duoTemplateProjectId(from.duoTemplateProjectId())
                .allowPersonalSnippets(from.allowPersonalSnippets())
                .duoNamespaceAccessRules(from.duoNamespaceAccessRules())
                .builtInProjectTemplatesEnabled(from.builtInProjectTemplatesEnabled())
                .lockBuiltInProjectTemplatesEnabled(from.lockBuiltInProjectTemplatesEnabled())
                .createCodeReviewFlowConsent(from.createCodeReviewFlowConsent());
    }

    public GitLabGroupUpdatePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder sharedRunnersSetting(final GitLabGroupUpdateSharedRunnersSetting sharedRunnersSetting) {
        this.sharedRunnersSetting = sharedRunnersSetting;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder visibility(final GitLabGroupUpdateVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder shareWithGroupLock(final Boolean shareWithGroupLock) {
        this.shareWithGroupLock = shareWithGroupLock;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder requireTwoFactorAuthentication(final Boolean requireTwoFactorAuthentication) {
        this.requireTwoFactorAuthentication = requireTwoFactorAuthentication;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder twoFactorGracePeriod(final Integer twoFactorGracePeriod) {
        this.twoFactorGracePeriod = twoFactorGracePeriod;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder projectCreationLevel(final GitLabGroupUpdateProjectCreationLevel projectCreationLevel) {
        this.projectCreationLevel = projectCreationLevel;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder autoDevopsEnabled(final Boolean autoDevopsEnabled) {
        this.autoDevopsEnabled = autoDevopsEnabled;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder subgroupCreationLevel(final GitLabGroupUpdateSubgroupCreationLevel subgroupCreationLevel) {
        this.subgroupCreationLevel = subgroupCreationLevel;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder emailsDisabled(final Boolean emailsDisabled) {
        this.emailsDisabled = emailsDisabled;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder emailsEnabled(final Boolean emailsEnabled) {
        this.emailsEnabled = emailsEnabled;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder showDiffPreviewInEmail(final Boolean showDiffPreviewInEmail) {
        this.showDiffPreviewInEmail = showDiffPreviewInEmail;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder mentionsDisabled(final Boolean mentionsDisabled) {
        this.mentionsDisabled = mentionsDisabled;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder lfsEnabled(final Boolean lfsEnabled) {
        this.lfsEnabled = lfsEnabled;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder requestAccessEnabled(final Boolean requestAccessEnabled) {
        this.requestAccessEnabled = requestAccessEnabled;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder defaultBranch(final String defaultBranch) {
        this.defaultBranch = defaultBranch;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder defaultBranchProtection(final GitLabGroupUpdateDefaultBranchProtection defaultBranchProtection) {
        this.defaultBranchProtection = defaultBranchProtection;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder defaultBranchProtectionDefaults(final GitLabGroupUpdateDefaultBranchProtectionDefaults defaultBranchProtectionDefaults) {
        this.defaultBranchProtectionDefaults = defaultBranchProtectionDefaults;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder enabledGitAccessProtocol(final GitLabGroupUpdateEnabledGitAccessProtocol enabledGitAccessProtocol) {
        this.enabledGitAccessProtocol = enabledGitAccessProtocol;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder crmEnabled(final Boolean crmEnabled) {
        this.crmEnabled = crmEnabled;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder resourceAccessTokenNotifyInherited(final Boolean resourceAccessTokenNotifyInherited) {
        this.resourceAccessTokenNotifyInherited = resourceAccessTokenNotifyInherited;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder lockResourceAccessTokenNotifyInherited(final Boolean lockResourceAccessTokenNotifyInherited) {
        this.lockResourceAccessTokenNotifyInherited = lockResourceAccessTokenNotifyInherited;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder membershipLock(final Boolean membershipLock) {
        this.membershipLock = membershipLock;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder ldapCn(final String ldapCn) {
        this.ldapCn = ldapCn;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder ldapAccess(final Integer ldapAccess) {
        this.ldapAccess = ldapAccess;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder sharedRunnersMinutesLimit(final Integer sharedRunnersMinutesLimit) {
        this.sharedRunnersMinutesLimit = sharedRunnersMinutesLimit;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder extraSharedRunnersMinutesLimit(final Integer extraSharedRunnersMinutesLimit) {
        this.extraSharedRunnersMinutesLimit = extraSharedRunnersMinutesLimit;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder wikiAccessLevel(final GitLabGroupUpdateWikiAccessLevel wikiAccessLevel) {
        this.wikiAccessLevel = wikiAccessLevel;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder duoAvailability(final GitLabGroupUpdateDuoAvailability duoAvailability) {
        this.duoAvailability = duoAvailability;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder duoRemoteFlowsAvailability(final Boolean duoRemoteFlowsAvailability) {
        this.duoRemoteFlowsAvailability = duoRemoteFlowsAvailability;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder duoFoundationalFlowsAvailability(final Boolean duoFoundationalFlowsAvailability) {
        this.duoFoundationalFlowsAvailability = duoFoundationalFlowsAvailability;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder duoScheduledAutomationsAvailability(final Boolean duoScheduledAutomationsAvailability) {
        this.duoScheduledAutomationsAvailability = duoScheduledAutomationsAvailability;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder duoCodeSuggestionsAvailability(final Boolean duoCodeSuggestionsAvailability) {
        this.duoCodeSuggestionsAvailability = duoCodeSuggestionsAvailability;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder duoCustomAgentsAvailability(final Boolean duoCustomAgentsAvailability) {
        this.duoCustomAgentsAvailability = duoCustomAgentsAvailability;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder duoCustomFlowsAvailability(final Boolean duoCustomFlowsAvailability) {
        this.duoCustomFlowsAvailability = duoCustomFlowsAvailability;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder duoExternalAgentsAvailability(final Boolean duoExternalAgentsAvailability) {
        this.duoExternalAgentsAvailability = duoExternalAgentsAvailability;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder toolApprovalForSessionAvailability(final GitLabGroupUpdateToolApprovalForSessionAvailability toolApprovalForSessionAvailability) {
        this.toolApprovalForSessionAvailability = toolApprovalForSessionAvailability;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder duoAutoModeAvailability(final GitLabGroupUpdateDuoAutoModeAvailability duoAutoModeAvailability) {
        this.duoAutoModeAvailability = duoAutoModeAvailability;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder amazonQAutoReviewEnabled(final Boolean amazonQAutoReviewEnabled) {
        this.amazonQAutoReviewEnabled = amazonQAutoReviewEnabled;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder experimentFeaturesEnabled(final Boolean experimentFeaturesEnabled) {
        this.experimentFeaturesEnabled = experimentFeaturesEnabled;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder modelPromptCacheEnabled(final Boolean modelPromptCacheEnabled) {
        this.modelPromptCacheEnabled = modelPromptCacheEnabled;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder foundationalAgentsStatuses(final List<GitLabGroupUpdateFoundationalAgentsStatuse> foundationalAgentsStatuses) {
        this.foundationalAgentsStatuses = foundationalAgentsStatuses;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder aiSettingsAttributes(final GitLabGroupUpdateAiSettingsAttributes aiSettingsAttributes) {
        this.aiSettingsAttributes = aiSettingsAttributes;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder preventSharingGroupsOutsideHierarchy(final Boolean preventSharingGroupsOutsideHierarchy) {
        this.preventSharingGroupsOutsideHierarchy = preventSharingGroupsOutsideHierarchy;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder stepUpAuthRequiredOauthProvider(final String stepUpAuthRequiredOauthProvider) {
        this.stepUpAuthRequiredOauthProvider = stepUpAuthRequiredOauthProvider;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder lockMathRenderingLimitsEnabled(final Boolean lockMathRenderingLimitsEnabled) {
        this.lockMathRenderingLimitsEnabled = lockMathRenderingLimitsEnabled;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder mathRenderingLimitsEnabled(final Boolean mathRenderingLimitsEnabled) {
        this.mathRenderingLimitsEnabled = mathRenderingLimitsEnabled;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder requireShaForMerge(final Boolean requireShaForMerge) {
        this.requireShaForMerge = requireShaForMerge;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder lockRequireShaForMerge(final Boolean lockRequireShaForMerge) {
        this.lockRequireShaForMerge = lockRequireShaForMerge;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder maxArtifactsSize(final Long maxArtifactsSize) {
        this.maxArtifactsSize = maxArtifactsSize;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder fileTemplateProjectId(final Long fileTemplateProjectId) {
        this.fileTemplateProjectId = fileTemplateProjectId;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder preventForkingOutsideGroup(final Boolean preventForkingOutsideGroup) {
        this.preventForkingOutsideGroup = preventForkingOutsideGroup;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder uniqueProjectDownloadLimit(final Integer uniqueProjectDownloadLimit) {
        this.uniqueProjectDownloadLimit = uniqueProjectDownloadLimit;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder uniqueProjectDownloadLimitIntervalInSeconds(final Integer uniqueProjectDownloadLimitIntervalInSeconds) {
        this.uniqueProjectDownloadLimitIntervalInSeconds = uniqueProjectDownloadLimitIntervalInSeconds;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder uniqueProjectDownloadLimitAllowlist(final List<String> uniqueProjectDownloadLimitAllowlist) {
        this.uniqueProjectDownloadLimitAllowlist = uniqueProjectDownloadLimitAllowlist;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder uniqueProjectDownloadLimitAlertlist(final List<Long> uniqueProjectDownloadLimitAlertlist) {
        this.uniqueProjectDownloadLimitAlertlist = uniqueProjectDownloadLimitAlertlist;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder autoBanUserOnExcessiveProjectsDownload(final Boolean autoBanUserOnExcessiveProjectsDownload) {
        this.autoBanUserOnExcessiveProjectsDownload = autoBanUserOnExcessiveProjectsDownload;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder ipRestrictionRanges(final String ipRestrictionRanges) {
        this.ipRestrictionRanges = ipRestrictionRanges;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder allowedEmailDomainsList(final String allowedEmailDomainsList) {
        this.allowedEmailDomainsList = allowedEmailDomainsList;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder serviceAccessTokensExpirationEnforced(final Boolean serviceAccessTokensExpirationEnforced) {
        this.serviceAccessTokensExpirationEnforced = serviceAccessTokensExpirationEnforced;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder duoCoreFeaturesEnabled(final Boolean duoCoreFeaturesEnabled) {
        this.duoCoreFeaturesEnabled = duoCoreFeaturesEnabled;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder duoFeaturesEnabled(final Boolean duoFeaturesEnabled) {
        this.duoFeaturesEnabled = duoFeaturesEnabled;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder lockDuoFeaturesEnabled(final Boolean lockDuoFeaturesEnabled) {
        this.lockDuoFeaturesEnabled = lockDuoFeaturesEnabled;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder autoDuoCodeReviewEnabled(final Boolean autoDuoCodeReviewEnabled) {
        this.autoDuoCodeReviewEnabled = autoDuoCodeReviewEnabled;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder duoCodeReviewDecisionsEnabled(final Boolean duoCodeReviewDecisionsEnabled) {
        this.duoCodeReviewDecisionsEnabled = duoCodeReviewDecisionsEnabled;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder duoCodeReviewLevelAllowed(final Boolean duoCodeReviewLevelAllowed) {
        this.duoCodeReviewLevelAllowed = duoCodeReviewLevelAllowed;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder duoCodeReviewDefaultLevel(final GitLabGroupUpdateDuoCodeReviewDefaultLevel duoCodeReviewDefaultLevel) {
        this.duoCodeReviewDefaultLevel = duoCodeReviewDefaultLevel;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder aiAuditEventsStorageEnabled(final Boolean aiAuditEventsStorageEnabled) {
        this.aiAuditEventsStorageEnabled = aiAuditEventsStorageEnabled;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder lockAiAuditEventsStorageEnabled(final Boolean lockAiAuditEventsStorageEnabled) {
        this.lockAiAuditEventsStorageEnabled = lockAiAuditEventsStorageEnabled;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder aiGovernanceEnabled(final Boolean aiGovernanceEnabled) {
        this.aiGovernanceEnabled = aiGovernanceEnabled;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder lockAiGovernanceEnabled(final Boolean lockAiGovernanceEnabled) {
        this.lockAiGovernanceEnabled = lockAiGovernanceEnabled;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder aiGovernanceDapDashboardEnabled(final Boolean aiGovernanceDapDashboardEnabled) {
        this.aiGovernanceDapDashboardEnabled = aiGovernanceDapDashboardEnabled;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder lockAiGovernanceDapDashboardEnabled(final Boolean lockAiGovernanceDapDashboardEnabled) {
        this.lockAiGovernanceDapDashboardEnabled = lockAiGovernanceDapDashboardEnabled;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder aiGovernanceExternalAgentsDashboardEnabled(final Boolean aiGovernanceExternalAgentsDashboardEnabled) {
        this.aiGovernanceExternalAgentsDashboardEnabled = aiGovernanceExternalAgentsDashboardEnabled;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder lockAiGovernanceExternalAgentsDashboardEnabled(final Boolean lockAiGovernanceExternalAgentsDashboardEnabled) {
        this.lockAiGovernanceExternalAgentsDashboardEnabled = lockAiGovernanceExternalAgentsDashboardEnabled;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder aiGovernanceMcpAuditingEnabled(final Boolean aiGovernanceMcpAuditingEnabled) {
        this.aiGovernanceMcpAuditingEnabled = aiGovernanceMcpAuditingEnabled;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder lockAiGovernanceMcpAuditingEnabled(final Boolean lockAiGovernanceMcpAuditingEnabled) {
        this.lockAiGovernanceMcpAuditingEnabled = lockAiGovernanceMcpAuditingEnabled;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder webBasedCommitSigningEnabled(final Boolean webBasedCommitSigningEnabled) {
        this.webBasedCommitSigningEnabled = webBasedCommitSigningEnabled;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder onlyAllowMergeIfPipelineSucceeds(final Boolean onlyAllowMergeIfPipelineSucceeds) {
        this.onlyAllowMergeIfPipelineSucceeds = onlyAllowMergeIfPipelineSucceeds;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder allowMergeOnSkippedPipeline(final Boolean allowMergeOnSkippedPipeline) {
        this.allowMergeOnSkippedPipeline = allowMergeOnSkippedPipeline;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder onlyAllowMergeIfAllDiscussionsAreResolved(final Boolean onlyAllowMergeIfAllDiscussionsAreResolved) {
        this.onlyAllowMergeIfAllDiscussionsAreResolved = onlyAllowMergeIfAllDiscussionsAreResolved;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder enabledFoundationalFlows(final List<String> enabledFoundationalFlows) {
        this.enabledFoundationalFlows = enabledFoundationalFlows;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder duoTemplateProjectId(final Long duoTemplateProjectId) {
        this.duoTemplateProjectId = duoTemplateProjectId;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder allowPersonalSnippets(final Boolean allowPersonalSnippets) {
        this.allowPersonalSnippets = allowPersonalSnippets;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder duoNamespaceAccessRules(final List<GitLabGroupUpdateDuoNamespaceAccessRule> duoNamespaceAccessRules) {
        this.duoNamespaceAccessRules = duoNamespaceAccessRules;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder builtInProjectTemplatesEnabled(final Boolean builtInProjectTemplatesEnabled) {
        this.builtInProjectTemplatesEnabled = builtInProjectTemplatesEnabled;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder lockBuiltInProjectTemplatesEnabled(final Boolean lockBuiltInProjectTemplatesEnabled) {
        this.lockBuiltInProjectTemplatesEnabled = lockBuiltInProjectTemplatesEnabled;
        return this;
    }

    public GitLabGroupUpdatePayloadBuilder createCodeReviewFlowConsent(final Boolean createCodeReviewFlowConsent) {
        this.createCodeReviewFlowConsent = createCodeReviewFlowConsent;
        return this;
    }

    public GitLabGroupUpdatePayload build() {
        return new GitLabGroupUpdatePayload(name, path, sharedRunnersSetting, description, visibility, shareWithGroupLock, requireTwoFactorAuthentication, twoFactorGracePeriod, projectCreationLevel, autoDevopsEnabled, subgroupCreationLevel, emailsDisabled, emailsEnabled, showDiffPreviewInEmail, mentionsDisabled, lfsEnabled, requestAccessEnabled, defaultBranch, defaultBranchProtection, defaultBranchProtectionDefaults, enabledGitAccessProtocol, crmEnabled, resourceAccessTokenNotifyInherited, lockResourceAccessTokenNotifyInherited, membershipLock, ldapCn, ldapAccess, sharedRunnersMinutesLimit, extraSharedRunnersMinutesLimit, wikiAccessLevel, duoAvailability, duoRemoteFlowsAvailability, duoFoundationalFlowsAvailability, duoScheduledAutomationsAvailability, duoCodeSuggestionsAvailability, duoCustomAgentsAvailability, duoCustomFlowsAvailability, duoExternalAgentsAvailability, toolApprovalForSessionAvailability, duoAutoModeAvailability, amazonQAutoReviewEnabled, experimentFeaturesEnabled, modelPromptCacheEnabled, foundationalAgentsStatuses, aiSettingsAttributes, preventSharingGroupsOutsideHierarchy, stepUpAuthRequiredOauthProvider, lockMathRenderingLimitsEnabled, mathRenderingLimitsEnabled, requireShaForMerge, lockRequireShaForMerge, maxArtifactsSize, fileTemplateProjectId, preventForkingOutsideGroup, uniqueProjectDownloadLimit, uniqueProjectDownloadLimitIntervalInSeconds, uniqueProjectDownloadLimitAllowlist, uniqueProjectDownloadLimitAlertlist, autoBanUserOnExcessiveProjectsDownload, ipRestrictionRanges, allowedEmailDomainsList, serviceAccessTokensExpirationEnforced, duoCoreFeaturesEnabled, duoFeaturesEnabled, lockDuoFeaturesEnabled, autoDuoCodeReviewEnabled, duoCodeReviewDecisionsEnabled, duoCodeReviewLevelAllowed, duoCodeReviewDefaultLevel, aiAuditEventsStorageEnabled, lockAiAuditEventsStorageEnabled, aiGovernanceEnabled, lockAiGovernanceEnabled, aiGovernanceDapDashboardEnabled, lockAiGovernanceDapDashboardEnabled, aiGovernanceExternalAgentsDashboardEnabled, lockAiGovernanceExternalAgentsDashboardEnabled, aiGovernanceMcpAuditingEnabled, lockAiGovernanceMcpAuditingEnabled, webBasedCommitSigningEnabled, onlyAllowMergeIfPipelineSucceeds, allowMergeOnSkippedPipeline, onlyAllowMergeIfAllDiscussionsAreResolved, enabledFoundationalFlows, duoTemplateProjectId, allowPersonalSnippets, duoNamespaceAccessRules, builtInProjectTemplatesEnabled, lockBuiltInProjectTemplatesEnabled, createCodeReviewFlowConsent);
    }
}
