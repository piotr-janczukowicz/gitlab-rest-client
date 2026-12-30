package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCustomAttribute;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabLdapGroupLink;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabNamespaceRootStorageStatistics;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProject;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabSamlGroupLink;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabGroupDetailBuilder {

    private Long id;
    private String webUrl;
    private String name;
    private String path;
    private String description;
    private GitLabVisibility visibility;
    private Boolean shareWithGroupLock;
    private Boolean requireTwoFactorAuthentication;
    private Integer twoFactorGracePeriod;
    private String projectCreationLevel;
    private Boolean autoDevopsEnabled;
    private String subgroupCreationLevel;
    private Boolean emailsDisabled;
    private Boolean emailsEnabled;
    private Boolean showDiffPreviewInEmail;
    private Boolean mentionsDisabled;
    private Boolean lfsEnabled;
    private Boolean archived;
    private Boolean mathRenderingLimitsEnabled;
    private Boolean lockMathRenderingLimitsEnabled;
    private Boolean crmEnabled;
    private Boolean resourceAccessTokenNotifyInherited;
    private Boolean lockResourceAccessTokenNotifyInherited;
    private String defaultBranch;
    private Integer defaultBranchProtection;
    private GitLabGroupDetailDefaultBranchProtectionDefaults defaultBranchProtectionDefaults;
    private String avatarUrl;
    private Boolean requestAccessEnabled;
    private String fullName;
    private String fullPath;
    private Instant createdAt;
    private Long parentId;
    private Long organizationId;
    private String sharedRunnersSetting;
    private Long maxArtifactsSize;
    private List<GitLabCustomAttribute> customAttributes;
    private GitLabGroupDetailStatistics statistics;
    private LocalDate markedForDeletionOn;
    private GitLabNamespaceRootStorageStatistics rootStorageStatistics;
    private String ldapCn;
    private Integer ldapAccess;
    private List<GitLabLdapGroupLink> ldapGroupLinks;
    private List<GitLabSamlGroupLink> samlGroupLinks;
    private Long fileTemplateProjectId;
    private String wikiAccessLevel;
    private String repositoryStorage;
    private Boolean duoCoreFeaturesEnabled;
    private Boolean duoFeaturesEnabled;
    private Boolean lockDuoFeaturesEnabled;
    private Boolean duoCodeSuggestionsEnabled;
    private Boolean lockDuoCodeSuggestionsEnabled;
    private Boolean autoDuoCodeReviewEnabled;
    private Boolean duoCodeReviewLevelAllowed;
    private String duoCodeReviewDefaultLevel;
    private Boolean duoCodeReviewDecisionsEnabled;
    private Boolean webBasedCommitSigningEnabled;
    private Boolean allowPersonalSnippets;
    private List<Map<String, Object>> duoNamespaceAccessRules;
    private Boolean builtInProjectTemplatesEnabled;
    private Boolean lockBuiltInProjectTemplatesEnabled;
    private Boolean requireShaForMerge;
    private Boolean lockRequireShaForMerge;
    private Boolean requireTwoFactorAuthenticationFromAncestor;
    private Boolean markedForDeletion;
    private List<Map<String, Object>> sharedWithGroups;
    private String runnersToken;
    private String enabledGitAccessProtocol;
    private Boolean preventSharingGroupsOutsideHierarchy;
    private String stepUpAuthRequiredOauthProvider;
    private List<GitLabProject> projects;
    private List<GitLabProject> sharedProjects;
    private Integer sharedRunnersMinutesLimit;
    private Integer extraSharedRunnersMinutesLimit;
    private Boolean preventForkingOutsideGroup;
    private Boolean serviceAccessTokensExpirationEnforced;
    private Boolean experimentFeaturesEnabled;
    private GitLabAiSettings aiSettings;
    private Boolean duoRemoteFlowsEnabled;
    private Boolean lockDuoRemoteFlowsEnabled;
    private Boolean aiGovernanceEnabled;
    private Boolean lockAiGovernanceEnabled;
    private Boolean aiGovernanceDapDashboardEnabled;
    private Boolean lockAiGovernanceDapDashboardEnabled;
    private Boolean aiGovernanceExternalAgentsDashboardEnabled;
    private Boolean lockAiGovernanceExternalAgentsDashboardEnabled;
    private Boolean aiGovernanceMcpAuditingEnabled;
    private Boolean lockAiGovernanceMcpAuditingEnabled;
    private Boolean membershipLock;
    private String ipRestrictionRanges;
    private String allowedEmailDomainsList;
    private Boolean onlyAllowMergeIfPipelineSucceeds;
    private Boolean allowMergeOnSkippedPipeline;
    private Boolean onlyAllowMergeIfAllDiscussionsAreResolved;
    private Integer uniqueProjectDownloadLimit;
    private Integer uniqueProjectDownloadLimitIntervalInSeconds;
    private List<String> uniqueProjectDownloadLimitAllowlist;
    private List<Integer> uniqueProjectDownloadLimitAlertlist;
    private Boolean autoBanUserOnExcessiveProjectsDownload;

    private GitLabGroupDetailBuilder() {}

    public static GitLabGroupDetailBuilder builder() {
        return new GitLabGroupDetailBuilder();
    }

    public static GitLabGroupDetailBuilder builder(final GitLabGroupDetail from) {
        return new GitLabGroupDetailBuilder()
                .id(from.id())
                .webUrl(from.webUrl())
                .name(from.name())
                .path(from.path())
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
                .archived(from.archived())
                .mathRenderingLimitsEnabled(from.mathRenderingLimitsEnabled())
                .lockMathRenderingLimitsEnabled(from.lockMathRenderingLimitsEnabled())
                .crmEnabled(from.crmEnabled())
                .resourceAccessTokenNotifyInherited(from.resourceAccessTokenNotifyInherited())
                .lockResourceAccessTokenNotifyInherited(from.lockResourceAccessTokenNotifyInherited())
                .defaultBranch(from.defaultBranch())
                .defaultBranchProtection(from.defaultBranchProtection())
                .defaultBranchProtectionDefaults(from.defaultBranchProtectionDefaults())
                .avatarUrl(from.avatarUrl())
                .requestAccessEnabled(from.requestAccessEnabled())
                .fullName(from.fullName())
                .fullPath(from.fullPath())
                .createdAt(from.createdAt())
                .parentId(from.parentId())
                .organizationId(from.organizationId())
                .sharedRunnersSetting(from.sharedRunnersSetting())
                .maxArtifactsSize(from.maxArtifactsSize())
                .customAttributes(from.customAttributes())
                .statistics(from.statistics())
                .markedForDeletionOn(from.markedForDeletionOn())
                .rootStorageStatistics(from.rootStorageStatistics())
                .ldapCn(from.ldapCn())
                .ldapAccess(from.ldapAccess())
                .ldapGroupLinks(from.ldapGroupLinks())
                .samlGroupLinks(from.samlGroupLinks())
                .fileTemplateProjectId(from.fileTemplateProjectId())
                .wikiAccessLevel(from.wikiAccessLevel())
                .repositoryStorage(from.repositoryStorage())
                .duoCoreFeaturesEnabled(from.duoCoreFeaturesEnabled())
                .duoFeaturesEnabled(from.duoFeaturesEnabled())
                .lockDuoFeaturesEnabled(from.lockDuoFeaturesEnabled())
                .duoCodeSuggestionsEnabled(from.duoCodeSuggestionsEnabled())
                .lockDuoCodeSuggestionsEnabled(from.lockDuoCodeSuggestionsEnabled())
                .autoDuoCodeReviewEnabled(from.autoDuoCodeReviewEnabled())
                .duoCodeReviewLevelAllowed(from.duoCodeReviewLevelAllowed())
                .duoCodeReviewDefaultLevel(from.duoCodeReviewDefaultLevel())
                .duoCodeReviewDecisionsEnabled(from.duoCodeReviewDecisionsEnabled())
                .webBasedCommitSigningEnabled(from.webBasedCommitSigningEnabled())
                .allowPersonalSnippets(from.allowPersonalSnippets())
                .duoNamespaceAccessRules(from.duoNamespaceAccessRules())
                .builtInProjectTemplatesEnabled(from.builtInProjectTemplatesEnabled())
                .lockBuiltInProjectTemplatesEnabled(from.lockBuiltInProjectTemplatesEnabled())
                .requireShaForMerge(from.requireShaForMerge())
                .lockRequireShaForMerge(from.lockRequireShaForMerge())
                .requireTwoFactorAuthenticationFromAncestor(from.requireTwoFactorAuthenticationFromAncestor())
                .markedForDeletion(from.markedForDeletion())
                .sharedWithGroups(from.sharedWithGroups())
                .runnersToken(from.runnersToken())
                .enabledGitAccessProtocol(from.enabledGitAccessProtocol())
                .preventSharingGroupsOutsideHierarchy(from.preventSharingGroupsOutsideHierarchy())
                .stepUpAuthRequiredOauthProvider(from.stepUpAuthRequiredOauthProvider())
                .projects(from.projects())
                .sharedProjects(from.sharedProjects())
                .sharedRunnersMinutesLimit(from.sharedRunnersMinutesLimit())
                .extraSharedRunnersMinutesLimit(from.extraSharedRunnersMinutesLimit())
                .preventForkingOutsideGroup(from.preventForkingOutsideGroup())
                .serviceAccessTokensExpirationEnforced(from.serviceAccessTokensExpirationEnforced())
                .experimentFeaturesEnabled(from.experimentFeaturesEnabled())
                .aiSettings(from.aiSettings())
                .duoRemoteFlowsEnabled(from.duoRemoteFlowsEnabled())
                .lockDuoRemoteFlowsEnabled(from.lockDuoRemoteFlowsEnabled())
                .aiGovernanceEnabled(from.aiGovernanceEnabled())
                .lockAiGovernanceEnabled(from.lockAiGovernanceEnabled())
                .aiGovernanceDapDashboardEnabled(from.aiGovernanceDapDashboardEnabled())
                .lockAiGovernanceDapDashboardEnabled(from.lockAiGovernanceDapDashboardEnabled())
                .aiGovernanceExternalAgentsDashboardEnabled(from.aiGovernanceExternalAgentsDashboardEnabled())
                .lockAiGovernanceExternalAgentsDashboardEnabled(from.lockAiGovernanceExternalAgentsDashboardEnabled())
                .aiGovernanceMcpAuditingEnabled(from.aiGovernanceMcpAuditingEnabled())
                .lockAiGovernanceMcpAuditingEnabled(from.lockAiGovernanceMcpAuditingEnabled())
                .membershipLock(from.membershipLock())
                .ipRestrictionRanges(from.ipRestrictionRanges())
                .allowedEmailDomainsList(from.allowedEmailDomainsList())
                .onlyAllowMergeIfPipelineSucceeds(from.onlyAllowMergeIfPipelineSucceeds())
                .allowMergeOnSkippedPipeline(from.allowMergeOnSkippedPipeline())
                .onlyAllowMergeIfAllDiscussionsAreResolved(from.onlyAllowMergeIfAllDiscussionsAreResolved())
                .uniqueProjectDownloadLimit(from.uniqueProjectDownloadLimit())
                .uniqueProjectDownloadLimitIntervalInSeconds(from.uniqueProjectDownloadLimitIntervalInSeconds())
                .uniqueProjectDownloadLimitAllowlist(from.uniqueProjectDownloadLimitAllowlist())
                .uniqueProjectDownloadLimitAlertlist(from.uniqueProjectDownloadLimitAlertlist())
                .autoBanUserOnExcessiveProjectsDownload(from.autoBanUserOnExcessiveProjectsDownload());
    }

    public GitLabGroupDetailBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabGroupDetailBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabGroupDetailBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupDetailBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabGroupDetailBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabGroupDetailBuilder visibility(final GitLabVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabGroupDetailBuilder shareWithGroupLock(final Boolean shareWithGroupLock) {
        this.shareWithGroupLock = shareWithGroupLock;
        return this;
    }

    public GitLabGroupDetailBuilder requireTwoFactorAuthentication(final Boolean requireTwoFactorAuthentication) {
        this.requireTwoFactorAuthentication = requireTwoFactorAuthentication;
        return this;
    }

    public GitLabGroupDetailBuilder twoFactorGracePeriod(final Integer twoFactorGracePeriod) {
        this.twoFactorGracePeriod = twoFactorGracePeriod;
        return this;
    }

    public GitLabGroupDetailBuilder projectCreationLevel(final String projectCreationLevel) {
        this.projectCreationLevel = projectCreationLevel;
        return this;
    }

    public GitLabGroupDetailBuilder autoDevopsEnabled(final Boolean autoDevopsEnabled) {
        this.autoDevopsEnabled = autoDevopsEnabled;
        return this;
    }

    public GitLabGroupDetailBuilder subgroupCreationLevel(final String subgroupCreationLevel) {
        this.subgroupCreationLevel = subgroupCreationLevel;
        return this;
    }

    public GitLabGroupDetailBuilder emailsDisabled(final Boolean emailsDisabled) {
        this.emailsDisabled = emailsDisabled;
        return this;
    }

    public GitLabGroupDetailBuilder emailsEnabled(final Boolean emailsEnabled) {
        this.emailsEnabled = emailsEnabled;
        return this;
    }

    public GitLabGroupDetailBuilder showDiffPreviewInEmail(final Boolean showDiffPreviewInEmail) {
        this.showDiffPreviewInEmail = showDiffPreviewInEmail;
        return this;
    }

    public GitLabGroupDetailBuilder mentionsDisabled(final Boolean mentionsDisabled) {
        this.mentionsDisabled = mentionsDisabled;
        return this;
    }

    public GitLabGroupDetailBuilder lfsEnabled(final Boolean lfsEnabled) {
        this.lfsEnabled = lfsEnabled;
        return this;
    }

    public GitLabGroupDetailBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitLabGroupDetailBuilder mathRenderingLimitsEnabled(final Boolean mathRenderingLimitsEnabled) {
        this.mathRenderingLimitsEnabled = mathRenderingLimitsEnabled;
        return this;
    }

    public GitLabGroupDetailBuilder lockMathRenderingLimitsEnabled(final Boolean lockMathRenderingLimitsEnabled) {
        this.lockMathRenderingLimitsEnabled = lockMathRenderingLimitsEnabled;
        return this;
    }

    public GitLabGroupDetailBuilder crmEnabled(final Boolean crmEnabled) {
        this.crmEnabled = crmEnabled;
        return this;
    }

    public GitLabGroupDetailBuilder resourceAccessTokenNotifyInherited(final Boolean resourceAccessTokenNotifyInherited) {
        this.resourceAccessTokenNotifyInherited = resourceAccessTokenNotifyInherited;
        return this;
    }

    public GitLabGroupDetailBuilder lockResourceAccessTokenNotifyInherited(final Boolean lockResourceAccessTokenNotifyInherited) {
        this.lockResourceAccessTokenNotifyInherited = lockResourceAccessTokenNotifyInherited;
        return this;
    }

    public GitLabGroupDetailBuilder defaultBranch(final String defaultBranch) {
        this.defaultBranch = defaultBranch;
        return this;
    }

    public GitLabGroupDetailBuilder defaultBranchProtection(final Integer defaultBranchProtection) {
        this.defaultBranchProtection = defaultBranchProtection;
        return this;
    }

    public GitLabGroupDetailBuilder defaultBranchProtectionDefaults(final GitLabGroupDetailDefaultBranchProtectionDefaults defaultBranchProtectionDefaults) {
        this.defaultBranchProtectionDefaults = defaultBranchProtectionDefaults;
        return this;
    }

    public GitLabGroupDetailBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitLabGroupDetailBuilder requestAccessEnabled(final Boolean requestAccessEnabled) {
        this.requestAccessEnabled = requestAccessEnabled;
        return this;
    }

    public GitLabGroupDetailBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public GitLabGroupDetailBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabGroupDetailBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabGroupDetailBuilder parentId(final Long parentId) {
        this.parentId = parentId;
        return this;
    }

    public GitLabGroupDetailBuilder organizationId(final Long organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabGroupDetailBuilder sharedRunnersSetting(final String sharedRunnersSetting) {
        this.sharedRunnersSetting = sharedRunnersSetting;
        return this;
    }

    public GitLabGroupDetailBuilder maxArtifactsSize(final Long maxArtifactsSize) {
        this.maxArtifactsSize = maxArtifactsSize;
        return this;
    }

    public GitLabGroupDetailBuilder customAttributes(final List<GitLabCustomAttribute> customAttributes) {
        this.customAttributes = customAttributes;
        return this;
    }

    public GitLabGroupDetailBuilder statistics(final GitLabGroupDetailStatistics statistics) {
        this.statistics = statistics;
        return this;
    }

    public GitLabGroupDetailBuilder markedForDeletionOn(final LocalDate markedForDeletionOn) {
        this.markedForDeletionOn = markedForDeletionOn;
        return this;
    }

    public GitLabGroupDetailBuilder rootStorageStatistics(final GitLabNamespaceRootStorageStatistics rootStorageStatistics) {
        this.rootStorageStatistics = rootStorageStatistics;
        return this;
    }

    public GitLabGroupDetailBuilder ldapCn(final String ldapCn) {
        this.ldapCn = ldapCn;
        return this;
    }

    public GitLabGroupDetailBuilder ldapAccess(final Integer ldapAccess) {
        this.ldapAccess = ldapAccess;
        return this;
    }

    public GitLabGroupDetailBuilder ldapGroupLinks(final List<GitLabLdapGroupLink> ldapGroupLinks) {
        this.ldapGroupLinks = ldapGroupLinks;
        return this;
    }

    public GitLabGroupDetailBuilder samlGroupLinks(final List<GitLabSamlGroupLink> samlGroupLinks) {
        this.samlGroupLinks = samlGroupLinks;
        return this;
    }

    public GitLabGroupDetailBuilder fileTemplateProjectId(final Long fileTemplateProjectId) {
        this.fileTemplateProjectId = fileTemplateProjectId;
        return this;
    }

    public GitLabGroupDetailBuilder wikiAccessLevel(final String wikiAccessLevel) {
        this.wikiAccessLevel = wikiAccessLevel;
        return this;
    }

    public GitLabGroupDetailBuilder repositoryStorage(final String repositoryStorage) {
        this.repositoryStorage = repositoryStorage;
        return this;
    }

    public GitLabGroupDetailBuilder duoCoreFeaturesEnabled(final Boolean duoCoreFeaturesEnabled) {
        this.duoCoreFeaturesEnabled = duoCoreFeaturesEnabled;
        return this;
    }

    public GitLabGroupDetailBuilder duoFeaturesEnabled(final Boolean duoFeaturesEnabled) {
        this.duoFeaturesEnabled = duoFeaturesEnabled;
        return this;
    }

    public GitLabGroupDetailBuilder lockDuoFeaturesEnabled(final Boolean lockDuoFeaturesEnabled) {
        this.lockDuoFeaturesEnabled = lockDuoFeaturesEnabled;
        return this;
    }

    public GitLabGroupDetailBuilder duoCodeSuggestionsEnabled(final Boolean duoCodeSuggestionsEnabled) {
        this.duoCodeSuggestionsEnabled = duoCodeSuggestionsEnabled;
        return this;
    }

    public GitLabGroupDetailBuilder lockDuoCodeSuggestionsEnabled(final Boolean lockDuoCodeSuggestionsEnabled) {
        this.lockDuoCodeSuggestionsEnabled = lockDuoCodeSuggestionsEnabled;
        return this;
    }

    public GitLabGroupDetailBuilder autoDuoCodeReviewEnabled(final Boolean autoDuoCodeReviewEnabled) {
        this.autoDuoCodeReviewEnabled = autoDuoCodeReviewEnabled;
        return this;
    }

    public GitLabGroupDetailBuilder duoCodeReviewLevelAllowed(final Boolean duoCodeReviewLevelAllowed) {
        this.duoCodeReviewLevelAllowed = duoCodeReviewLevelAllowed;
        return this;
    }

    public GitLabGroupDetailBuilder duoCodeReviewDefaultLevel(final String duoCodeReviewDefaultLevel) {
        this.duoCodeReviewDefaultLevel = duoCodeReviewDefaultLevel;
        return this;
    }

    public GitLabGroupDetailBuilder duoCodeReviewDecisionsEnabled(final Boolean duoCodeReviewDecisionsEnabled) {
        this.duoCodeReviewDecisionsEnabled = duoCodeReviewDecisionsEnabled;
        return this;
    }

    public GitLabGroupDetailBuilder webBasedCommitSigningEnabled(final Boolean webBasedCommitSigningEnabled) {
        this.webBasedCommitSigningEnabled = webBasedCommitSigningEnabled;
        return this;
    }

    public GitLabGroupDetailBuilder allowPersonalSnippets(final Boolean allowPersonalSnippets) {
        this.allowPersonalSnippets = allowPersonalSnippets;
        return this;
    }

    public GitLabGroupDetailBuilder duoNamespaceAccessRules(final List<Map<String, Object>> duoNamespaceAccessRules) {
        this.duoNamespaceAccessRules = duoNamespaceAccessRules;
        return this;
    }

    public GitLabGroupDetailBuilder builtInProjectTemplatesEnabled(final Boolean builtInProjectTemplatesEnabled) {
        this.builtInProjectTemplatesEnabled = builtInProjectTemplatesEnabled;
        return this;
    }

    public GitLabGroupDetailBuilder lockBuiltInProjectTemplatesEnabled(final Boolean lockBuiltInProjectTemplatesEnabled) {
        this.lockBuiltInProjectTemplatesEnabled = lockBuiltInProjectTemplatesEnabled;
        return this;
    }

    public GitLabGroupDetailBuilder requireShaForMerge(final Boolean requireShaForMerge) {
        this.requireShaForMerge = requireShaForMerge;
        return this;
    }

    public GitLabGroupDetailBuilder lockRequireShaForMerge(final Boolean lockRequireShaForMerge) {
        this.lockRequireShaForMerge = lockRequireShaForMerge;
        return this;
    }

    public GitLabGroupDetailBuilder requireTwoFactorAuthenticationFromAncestor(final Boolean requireTwoFactorAuthenticationFromAncestor) {
        this.requireTwoFactorAuthenticationFromAncestor = requireTwoFactorAuthenticationFromAncestor;
        return this;
    }

    public GitLabGroupDetailBuilder markedForDeletion(final Boolean markedForDeletion) {
        this.markedForDeletion = markedForDeletion;
        return this;
    }

    public GitLabGroupDetailBuilder sharedWithGroups(final List<Map<String, Object>> sharedWithGroups) {
        this.sharedWithGroups = sharedWithGroups;
        return this;
    }

    public GitLabGroupDetailBuilder runnersToken(final String runnersToken) {
        this.runnersToken = runnersToken;
        return this;
    }

    public GitLabGroupDetailBuilder enabledGitAccessProtocol(final String enabledGitAccessProtocol) {
        this.enabledGitAccessProtocol = enabledGitAccessProtocol;
        return this;
    }

    public GitLabGroupDetailBuilder preventSharingGroupsOutsideHierarchy(final Boolean preventSharingGroupsOutsideHierarchy) {
        this.preventSharingGroupsOutsideHierarchy = preventSharingGroupsOutsideHierarchy;
        return this;
    }

    public GitLabGroupDetailBuilder stepUpAuthRequiredOauthProvider(final String stepUpAuthRequiredOauthProvider) {
        this.stepUpAuthRequiredOauthProvider = stepUpAuthRequiredOauthProvider;
        return this;
    }

    public GitLabGroupDetailBuilder projects(final List<GitLabProject> projects) {
        this.projects = projects;
        return this;
    }

    public GitLabGroupDetailBuilder sharedProjects(final List<GitLabProject> sharedProjects) {
        this.sharedProjects = sharedProjects;
        return this;
    }

    public GitLabGroupDetailBuilder sharedRunnersMinutesLimit(final Integer sharedRunnersMinutesLimit) {
        this.sharedRunnersMinutesLimit = sharedRunnersMinutesLimit;
        return this;
    }

    public GitLabGroupDetailBuilder extraSharedRunnersMinutesLimit(final Integer extraSharedRunnersMinutesLimit) {
        this.extraSharedRunnersMinutesLimit = extraSharedRunnersMinutesLimit;
        return this;
    }

    public GitLabGroupDetailBuilder preventForkingOutsideGroup(final Boolean preventForkingOutsideGroup) {
        this.preventForkingOutsideGroup = preventForkingOutsideGroup;
        return this;
    }

    public GitLabGroupDetailBuilder serviceAccessTokensExpirationEnforced(final Boolean serviceAccessTokensExpirationEnforced) {
        this.serviceAccessTokensExpirationEnforced = serviceAccessTokensExpirationEnforced;
        return this;
    }

    public GitLabGroupDetailBuilder experimentFeaturesEnabled(final Boolean experimentFeaturesEnabled) {
        this.experimentFeaturesEnabled = experimentFeaturesEnabled;
        return this;
    }

    public GitLabGroupDetailBuilder aiSettings(final GitLabAiSettings aiSettings) {
        this.aiSettings = aiSettings;
        return this;
    }

    public GitLabGroupDetailBuilder duoRemoteFlowsEnabled(final Boolean duoRemoteFlowsEnabled) {
        this.duoRemoteFlowsEnabled = duoRemoteFlowsEnabled;
        return this;
    }

    public GitLabGroupDetailBuilder lockDuoRemoteFlowsEnabled(final Boolean lockDuoRemoteFlowsEnabled) {
        this.lockDuoRemoteFlowsEnabled = lockDuoRemoteFlowsEnabled;
        return this;
    }

    public GitLabGroupDetailBuilder aiGovernanceEnabled(final Boolean aiGovernanceEnabled) {
        this.aiGovernanceEnabled = aiGovernanceEnabled;
        return this;
    }

    public GitLabGroupDetailBuilder lockAiGovernanceEnabled(final Boolean lockAiGovernanceEnabled) {
        this.lockAiGovernanceEnabled = lockAiGovernanceEnabled;
        return this;
    }

    public GitLabGroupDetailBuilder aiGovernanceDapDashboardEnabled(final Boolean aiGovernanceDapDashboardEnabled) {
        this.aiGovernanceDapDashboardEnabled = aiGovernanceDapDashboardEnabled;
        return this;
    }

    public GitLabGroupDetailBuilder lockAiGovernanceDapDashboardEnabled(final Boolean lockAiGovernanceDapDashboardEnabled) {
        this.lockAiGovernanceDapDashboardEnabled = lockAiGovernanceDapDashboardEnabled;
        return this;
    }

    public GitLabGroupDetailBuilder aiGovernanceExternalAgentsDashboardEnabled(final Boolean aiGovernanceExternalAgentsDashboardEnabled) {
        this.aiGovernanceExternalAgentsDashboardEnabled = aiGovernanceExternalAgentsDashboardEnabled;
        return this;
    }

    public GitLabGroupDetailBuilder lockAiGovernanceExternalAgentsDashboardEnabled(final Boolean lockAiGovernanceExternalAgentsDashboardEnabled) {
        this.lockAiGovernanceExternalAgentsDashboardEnabled = lockAiGovernanceExternalAgentsDashboardEnabled;
        return this;
    }

    public GitLabGroupDetailBuilder aiGovernanceMcpAuditingEnabled(final Boolean aiGovernanceMcpAuditingEnabled) {
        this.aiGovernanceMcpAuditingEnabled = aiGovernanceMcpAuditingEnabled;
        return this;
    }

    public GitLabGroupDetailBuilder lockAiGovernanceMcpAuditingEnabled(final Boolean lockAiGovernanceMcpAuditingEnabled) {
        this.lockAiGovernanceMcpAuditingEnabled = lockAiGovernanceMcpAuditingEnabled;
        return this;
    }

    public GitLabGroupDetailBuilder membershipLock(final Boolean membershipLock) {
        this.membershipLock = membershipLock;
        return this;
    }

    public GitLabGroupDetailBuilder ipRestrictionRanges(final String ipRestrictionRanges) {
        this.ipRestrictionRanges = ipRestrictionRanges;
        return this;
    }

    public GitLabGroupDetailBuilder allowedEmailDomainsList(final String allowedEmailDomainsList) {
        this.allowedEmailDomainsList = allowedEmailDomainsList;
        return this;
    }

    public GitLabGroupDetailBuilder onlyAllowMergeIfPipelineSucceeds(final Boolean onlyAllowMergeIfPipelineSucceeds) {
        this.onlyAllowMergeIfPipelineSucceeds = onlyAllowMergeIfPipelineSucceeds;
        return this;
    }

    public GitLabGroupDetailBuilder allowMergeOnSkippedPipeline(final Boolean allowMergeOnSkippedPipeline) {
        this.allowMergeOnSkippedPipeline = allowMergeOnSkippedPipeline;
        return this;
    }

    public GitLabGroupDetailBuilder onlyAllowMergeIfAllDiscussionsAreResolved(final Boolean onlyAllowMergeIfAllDiscussionsAreResolved) {
        this.onlyAllowMergeIfAllDiscussionsAreResolved = onlyAllowMergeIfAllDiscussionsAreResolved;
        return this;
    }

    public GitLabGroupDetailBuilder uniqueProjectDownloadLimit(final Integer uniqueProjectDownloadLimit) {
        this.uniqueProjectDownloadLimit = uniqueProjectDownloadLimit;
        return this;
    }

    public GitLabGroupDetailBuilder uniqueProjectDownloadLimitIntervalInSeconds(final Integer uniqueProjectDownloadLimitIntervalInSeconds) {
        this.uniqueProjectDownloadLimitIntervalInSeconds = uniqueProjectDownloadLimitIntervalInSeconds;
        return this;
    }

    public GitLabGroupDetailBuilder uniqueProjectDownloadLimitAllowlist(final List<String> uniqueProjectDownloadLimitAllowlist) {
        this.uniqueProjectDownloadLimitAllowlist = uniqueProjectDownloadLimitAllowlist;
        return this;
    }

    public GitLabGroupDetailBuilder uniqueProjectDownloadLimitAlertlist(final List<Integer> uniqueProjectDownloadLimitAlertlist) {
        this.uniqueProjectDownloadLimitAlertlist = uniqueProjectDownloadLimitAlertlist;
        return this;
    }

    public GitLabGroupDetailBuilder autoBanUserOnExcessiveProjectsDownload(final Boolean autoBanUserOnExcessiveProjectsDownload) {
        this.autoBanUserOnExcessiveProjectsDownload = autoBanUserOnExcessiveProjectsDownload;
        return this;
    }

    public GitLabGroupDetail build() {
        return new GitLabGroupDetail(id, webUrl, name, path, description, visibility, shareWithGroupLock, requireTwoFactorAuthentication, twoFactorGracePeriod, projectCreationLevel, autoDevopsEnabled, subgroupCreationLevel, emailsDisabled, emailsEnabled, showDiffPreviewInEmail, mentionsDisabled, lfsEnabled, archived, mathRenderingLimitsEnabled, lockMathRenderingLimitsEnabled, crmEnabled, resourceAccessTokenNotifyInherited, lockResourceAccessTokenNotifyInherited, defaultBranch, defaultBranchProtection, defaultBranchProtectionDefaults, avatarUrl, requestAccessEnabled, fullName, fullPath, createdAt, parentId, organizationId, sharedRunnersSetting, maxArtifactsSize, customAttributes, statistics, markedForDeletionOn, rootStorageStatistics, ldapCn, ldapAccess, ldapGroupLinks, samlGroupLinks, fileTemplateProjectId, wikiAccessLevel, repositoryStorage, duoCoreFeaturesEnabled, duoFeaturesEnabled, lockDuoFeaturesEnabled, duoCodeSuggestionsEnabled, lockDuoCodeSuggestionsEnabled, autoDuoCodeReviewEnabled, duoCodeReviewLevelAllowed, duoCodeReviewDefaultLevel, duoCodeReviewDecisionsEnabled, webBasedCommitSigningEnabled, allowPersonalSnippets, duoNamespaceAccessRules, builtInProjectTemplatesEnabled, lockBuiltInProjectTemplatesEnabled, requireShaForMerge, lockRequireShaForMerge, requireTwoFactorAuthenticationFromAncestor, markedForDeletion, sharedWithGroups, runnersToken, enabledGitAccessProtocol, preventSharingGroupsOutsideHierarchy, stepUpAuthRequiredOauthProvider, projects, sharedProjects, sharedRunnersMinutesLimit, extraSharedRunnersMinutesLimit, preventForkingOutsideGroup, serviceAccessTokensExpirationEnforced, experimentFeaturesEnabled, aiSettings, duoRemoteFlowsEnabled, lockDuoRemoteFlowsEnabled, aiGovernanceEnabled, lockAiGovernanceEnabled, aiGovernanceDapDashboardEnabled, lockAiGovernanceDapDashboardEnabled, aiGovernanceExternalAgentsDashboardEnabled, lockAiGovernanceExternalAgentsDashboardEnabled, aiGovernanceMcpAuditingEnabled, lockAiGovernanceMcpAuditingEnabled, membershipLock, ipRestrictionRanges, allowedEmailDomainsList, onlyAllowMergeIfPipelineSucceeds, allowMergeOnSkippedPipeline, onlyAllowMergeIfAllDiscussionsAreResolved, uniqueProjectDownloadLimit, uniqueProjectDownloadLimitIntervalInSeconds, uniqueProjectDownloadLimitAllowlist, uniqueProjectDownloadLimitAlertlist, autoBanUserOnExcessiveProjectsDownload);
    }
}
