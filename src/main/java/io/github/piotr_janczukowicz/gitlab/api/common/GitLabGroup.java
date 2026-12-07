package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroup(
        @Nullable Long id,
        @Nullable String webUrl,
        @Nullable String name,
        @Nullable String path,
        @Nullable String description,
        @Nullable GitLabVisibility visibility,
        @Nullable Boolean shareWithGroupLock,
        @Nullable Boolean requireTwoFactorAuthentication,
        @Nullable Integer twoFactorGracePeriod,
        @Nullable String projectCreationLevel,
        @Nullable Boolean autoDevopsEnabled,
        @Nullable String subgroupCreationLevel,
        @Nullable Boolean emailsDisabled,
        @Nullable Boolean emailsEnabled,
        @Nullable Boolean showDiffPreviewInEmail,
        @Nullable Boolean mentionsDisabled,
        @Nullable Boolean lfsEnabled,
        @Nullable Boolean archived,
        @Nullable Boolean mathRenderingLimitsEnabled,
        @Nullable Boolean lockMathRenderingLimitsEnabled,
        @Nullable Boolean crmEnabled,
        @Nullable Boolean resourceAccessTokenNotifyInherited,
        @Nullable Boolean lockResourceAccessTokenNotifyInherited,
        @Nullable String defaultBranch,
        @Nullable Integer defaultBranchProtection,
        @Nullable GitLabGroupDefaultBranchProtectionDefaults defaultBranchProtectionDefaults,
        @Nullable String avatarUrl,
        @Nullable Boolean requestAccessEnabled,
        @Nullable String fullName,
        @Nullable String fullPath,

        @Nullable Instant createdAt,
        @Nullable Long parentId,
        @Nullable Long organizationId,
        @Nullable String sharedRunnersSetting,
        @Nullable Long maxArtifactsSize,
        @Nullable List<GitLabCustomAttribute> customAttributes,
        @Nullable GitLabGroupStatistics statistics,

        @Nullable LocalDate markedForDeletionOn,
        @Nullable GitLabNamespaceRootStorageStatistics rootStorageStatistics,
        @Nullable String ldapCn,
        @Nullable Integer ldapAccess,
        @Nullable List<GitLabLdapGroupLink> ldapGroupLinks,
        @Nullable List<GitLabSamlGroupLink> samlGroupLinks,
        @Nullable Long fileTemplateProjectId,
        @Nullable String wikiAccessLevel,
        @Nullable String repositoryStorage,
        @Nullable Boolean duoCoreFeaturesEnabled,
        @Nullable Boolean duoFeaturesEnabled,
        @Nullable Boolean lockDuoFeaturesEnabled,
        @Nullable Boolean duoCodeSuggestionsEnabled,
        @Nullable Boolean lockDuoCodeSuggestionsEnabled,
        @Nullable Boolean autoDuoCodeReviewEnabled,
        @Nullable Boolean duoCodeReviewLevelAllowed,
        @Nullable String duoCodeReviewDefaultLevel,
        @Nullable Boolean duoCodeReviewDecisionsEnabled,
        @Nullable Boolean webBasedCommitSigningEnabled,
        @Nullable Boolean allowPersonalSnippets,

        @Nullable List<Map<String, Object>> duoNamespaceAccessRules,
        @Nullable Boolean builtInProjectTemplatesEnabled,
        @Nullable Boolean lockBuiltInProjectTemplatesEnabled) {}
