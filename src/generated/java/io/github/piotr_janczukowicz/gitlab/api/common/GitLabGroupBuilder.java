package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabGroupBuilder {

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
    private GitLabGroupDefaultBranchProtectionDefaults defaultBranchProtectionDefaults;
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
    private GitLabGroupStatistics statistics;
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

    private GitLabGroupBuilder() {}

    public static GitLabGroupBuilder builder() {
        return new GitLabGroupBuilder();
    }

    public static GitLabGroupBuilder builder(final GitLabGroup from) {
        return new GitLabGroupBuilder()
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
                .lockBuiltInProjectTemplatesEnabled(from.lockBuiltInProjectTemplatesEnabled());
    }

    public GitLabGroupBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabGroupBuilder webUrl(final String webUrl) {
        this.webUrl = webUrl;
        return this;
    }

    public GitLabGroupBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupBuilder path(final String path) {
        this.path = path;
        return this;
    }

    public GitLabGroupBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabGroupBuilder visibility(final GitLabVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabGroupBuilder shareWithGroupLock(final Boolean shareWithGroupLock) {
        this.shareWithGroupLock = shareWithGroupLock;
        return this;
    }

    public GitLabGroupBuilder requireTwoFactorAuthentication(final Boolean requireTwoFactorAuthentication) {
        this.requireTwoFactorAuthentication = requireTwoFactorAuthentication;
        return this;
    }

    public GitLabGroupBuilder twoFactorGracePeriod(final Integer twoFactorGracePeriod) {
        this.twoFactorGracePeriod = twoFactorGracePeriod;
        return this;
    }

    public GitLabGroupBuilder projectCreationLevel(final String projectCreationLevel) {
        this.projectCreationLevel = projectCreationLevel;
        return this;
    }

    public GitLabGroupBuilder autoDevopsEnabled(final Boolean autoDevopsEnabled) {
        this.autoDevopsEnabled = autoDevopsEnabled;
        return this;
    }

    public GitLabGroupBuilder subgroupCreationLevel(final String subgroupCreationLevel) {
        this.subgroupCreationLevel = subgroupCreationLevel;
        return this;
    }

    public GitLabGroupBuilder emailsDisabled(final Boolean emailsDisabled) {
        this.emailsDisabled = emailsDisabled;
        return this;
    }

    public GitLabGroupBuilder emailsEnabled(final Boolean emailsEnabled) {
        this.emailsEnabled = emailsEnabled;
        return this;
    }

    public GitLabGroupBuilder showDiffPreviewInEmail(final Boolean showDiffPreviewInEmail) {
        this.showDiffPreviewInEmail = showDiffPreviewInEmail;
        return this;
    }

    public GitLabGroupBuilder mentionsDisabled(final Boolean mentionsDisabled) {
        this.mentionsDisabled = mentionsDisabled;
        return this;
    }

    public GitLabGroupBuilder lfsEnabled(final Boolean lfsEnabled) {
        this.lfsEnabled = lfsEnabled;
        return this;
    }

    public GitLabGroupBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitLabGroupBuilder mathRenderingLimitsEnabled(final Boolean mathRenderingLimitsEnabled) {
        this.mathRenderingLimitsEnabled = mathRenderingLimitsEnabled;
        return this;
    }

    public GitLabGroupBuilder lockMathRenderingLimitsEnabled(final Boolean lockMathRenderingLimitsEnabled) {
        this.lockMathRenderingLimitsEnabled = lockMathRenderingLimitsEnabled;
        return this;
    }

    public GitLabGroupBuilder crmEnabled(final Boolean crmEnabled) {
        this.crmEnabled = crmEnabled;
        return this;
    }

    public GitLabGroupBuilder resourceAccessTokenNotifyInherited(final Boolean resourceAccessTokenNotifyInherited) {
        this.resourceAccessTokenNotifyInherited = resourceAccessTokenNotifyInherited;
        return this;
    }

    public GitLabGroupBuilder lockResourceAccessTokenNotifyInherited(final Boolean lockResourceAccessTokenNotifyInherited) {
        this.lockResourceAccessTokenNotifyInherited = lockResourceAccessTokenNotifyInherited;
        return this;
    }

    public GitLabGroupBuilder defaultBranch(final String defaultBranch) {
        this.defaultBranch = defaultBranch;
        return this;
    }

    public GitLabGroupBuilder defaultBranchProtection(final Integer defaultBranchProtection) {
        this.defaultBranchProtection = defaultBranchProtection;
        return this;
    }

    public GitLabGroupBuilder defaultBranchProtectionDefaults(final GitLabGroupDefaultBranchProtectionDefaults defaultBranchProtectionDefaults) {
        this.defaultBranchProtectionDefaults = defaultBranchProtectionDefaults;
        return this;
    }

    public GitLabGroupBuilder avatarUrl(final String avatarUrl) {
        this.avatarUrl = avatarUrl;
        return this;
    }

    public GitLabGroupBuilder requestAccessEnabled(final Boolean requestAccessEnabled) {
        this.requestAccessEnabled = requestAccessEnabled;
        return this;
    }

    public GitLabGroupBuilder fullName(final String fullName) {
        this.fullName = fullName;
        return this;
    }

    public GitLabGroupBuilder fullPath(final String fullPath) {
        this.fullPath = fullPath;
        return this;
    }

    public GitLabGroupBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabGroupBuilder parentId(final Long parentId) {
        this.parentId = parentId;
        return this;
    }

    public GitLabGroupBuilder organizationId(final Long organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabGroupBuilder sharedRunnersSetting(final String sharedRunnersSetting) {
        this.sharedRunnersSetting = sharedRunnersSetting;
        return this;
    }

    public GitLabGroupBuilder maxArtifactsSize(final Long maxArtifactsSize) {
        this.maxArtifactsSize = maxArtifactsSize;
        return this;
    }

    public GitLabGroupBuilder customAttributes(final List<GitLabCustomAttribute> customAttributes) {
        this.customAttributes = customAttributes;
        return this;
    }

    public GitLabGroupBuilder statistics(final GitLabGroupStatistics statistics) {
        this.statistics = statistics;
        return this;
    }

    public GitLabGroupBuilder markedForDeletionOn(final LocalDate markedForDeletionOn) {
        this.markedForDeletionOn = markedForDeletionOn;
        return this;
    }

    public GitLabGroupBuilder rootStorageStatistics(final GitLabNamespaceRootStorageStatistics rootStorageStatistics) {
        this.rootStorageStatistics = rootStorageStatistics;
        return this;
    }

    public GitLabGroupBuilder ldapCn(final String ldapCn) {
        this.ldapCn = ldapCn;
        return this;
    }

    public GitLabGroupBuilder ldapAccess(final Integer ldapAccess) {
        this.ldapAccess = ldapAccess;
        return this;
    }

    public GitLabGroupBuilder ldapGroupLinks(final List<GitLabLdapGroupLink> ldapGroupLinks) {
        this.ldapGroupLinks = ldapGroupLinks;
        return this;
    }

    public GitLabGroupBuilder samlGroupLinks(final List<GitLabSamlGroupLink> samlGroupLinks) {
        this.samlGroupLinks = samlGroupLinks;
        return this;
    }

    public GitLabGroupBuilder fileTemplateProjectId(final Long fileTemplateProjectId) {
        this.fileTemplateProjectId = fileTemplateProjectId;
        return this;
    }

    public GitLabGroupBuilder wikiAccessLevel(final String wikiAccessLevel) {
        this.wikiAccessLevel = wikiAccessLevel;
        return this;
    }

    public GitLabGroupBuilder repositoryStorage(final String repositoryStorage) {
        this.repositoryStorage = repositoryStorage;
        return this;
    }

    public GitLabGroupBuilder duoCoreFeaturesEnabled(final Boolean duoCoreFeaturesEnabled) {
        this.duoCoreFeaturesEnabled = duoCoreFeaturesEnabled;
        return this;
    }

    public GitLabGroupBuilder duoFeaturesEnabled(final Boolean duoFeaturesEnabled) {
        this.duoFeaturesEnabled = duoFeaturesEnabled;
        return this;
    }

    public GitLabGroupBuilder lockDuoFeaturesEnabled(final Boolean lockDuoFeaturesEnabled) {
        this.lockDuoFeaturesEnabled = lockDuoFeaturesEnabled;
        return this;
    }

    public GitLabGroupBuilder duoCodeSuggestionsEnabled(final Boolean duoCodeSuggestionsEnabled) {
        this.duoCodeSuggestionsEnabled = duoCodeSuggestionsEnabled;
        return this;
    }

    public GitLabGroupBuilder lockDuoCodeSuggestionsEnabled(final Boolean lockDuoCodeSuggestionsEnabled) {
        this.lockDuoCodeSuggestionsEnabled = lockDuoCodeSuggestionsEnabled;
        return this;
    }

    public GitLabGroupBuilder autoDuoCodeReviewEnabled(final Boolean autoDuoCodeReviewEnabled) {
        this.autoDuoCodeReviewEnabled = autoDuoCodeReviewEnabled;
        return this;
    }

    public GitLabGroupBuilder duoCodeReviewLevelAllowed(final Boolean duoCodeReviewLevelAllowed) {
        this.duoCodeReviewLevelAllowed = duoCodeReviewLevelAllowed;
        return this;
    }

    public GitLabGroupBuilder duoCodeReviewDefaultLevel(final String duoCodeReviewDefaultLevel) {
        this.duoCodeReviewDefaultLevel = duoCodeReviewDefaultLevel;
        return this;
    }

    public GitLabGroupBuilder duoCodeReviewDecisionsEnabled(final Boolean duoCodeReviewDecisionsEnabled) {
        this.duoCodeReviewDecisionsEnabled = duoCodeReviewDecisionsEnabled;
        return this;
    }

    public GitLabGroupBuilder webBasedCommitSigningEnabled(final Boolean webBasedCommitSigningEnabled) {
        this.webBasedCommitSigningEnabled = webBasedCommitSigningEnabled;
        return this;
    }

    public GitLabGroupBuilder allowPersonalSnippets(final Boolean allowPersonalSnippets) {
        this.allowPersonalSnippets = allowPersonalSnippets;
        return this;
    }

    public GitLabGroupBuilder duoNamespaceAccessRules(final List<Map<String, Object>> duoNamespaceAccessRules) {
        this.duoNamespaceAccessRules = duoNamespaceAccessRules;
        return this;
    }

    public GitLabGroupBuilder builtInProjectTemplatesEnabled(final Boolean builtInProjectTemplatesEnabled) {
        this.builtInProjectTemplatesEnabled = builtInProjectTemplatesEnabled;
        return this;
    }

    public GitLabGroupBuilder lockBuiltInProjectTemplatesEnabled(final Boolean lockBuiltInProjectTemplatesEnabled) {
        this.lockBuiltInProjectTemplatesEnabled = lockBuiltInProjectTemplatesEnabled;
        return this;
    }

    public GitLabGroup build() {
        return new GitLabGroup(id, webUrl, name, path, description, visibility, shareWithGroupLock, requireTwoFactorAuthentication, twoFactorGracePeriod, projectCreationLevel, autoDevopsEnabled, subgroupCreationLevel, emailsDisabled, emailsEnabled, showDiffPreviewInEmail, mentionsDisabled, lfsEnabled, archived, mathRenderingLimitsEnabled, lockMathRenderingLimitsEnabled, crmEnabled, resourceAccessTokenNotifyInherited, lockResourceAccessTokenNotifyInherited, defaultBranch, defaultBranchProtection, defaultBranchProtectionDefaults, avatarUrl, requestAccessEnabled, fullName, fullPath, createdAt, parentId, organizationId, sharedRunnersSetting, maxArtifactsSize, customAttributes, statistics, markedForDeletionOn, rootStorageStatistics, ldapCn, ldapAccess, ldapGroupLinks, samlGroupLinks, fileTemplateProjectId, wikiAccessLevel, repositoryStorage, duoCoreFeaturesEnabled, duoFeaturesEnabled, lockDuoFeaturesEnabled, duoCodeSuggestionsEnabled, lockDuoCodeSuggestionsEnabled, autoDuoCodeReviewEnabled, duoCodeReviewLevelAllowed, duoCodeReviewDefaultLevel, duoCodeReviewDecisionsEnabled, webBasedCommitSigningEnabled, allowPersonalSnippets, duoNamespaceAccessRules, builtInProjectTemplatesEnabled, lockBuiltInProjectTemplatesEnabled);
    }
}
