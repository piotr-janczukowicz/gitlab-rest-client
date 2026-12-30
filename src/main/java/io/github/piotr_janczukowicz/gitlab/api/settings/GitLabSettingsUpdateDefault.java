package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSettingsUpdateDefault(
        @Nullable String defaultArtifactsExpireIn,
        @Nullable String defaultCiConfigPath,
        @Nullable GitLabSettingsUpdateDefaultProjectCreation defaultProjectCreation,
        @Nullable Boolean defaultRemoveSourceBranchAfterMerge,
        @Deprecated @Nullable GitLabSettingsUpdateDefaultBranchProtection defaultBranchProtection,
        @Nullable GitLabSettingsUpdateDefaultBranchProtectionDefaults defaultBranchProtectionDefaults,
        @Nullable GitLabVisibility defaultGroupVisibility,
        @Nullable GitLabVisibility defaultProjectVisibility,
        @Nullable Integer defaultProjectsLimit,
        @Nullable GitLabVisibility defaultSnippetVisibility,
        @Nullable String defaultBranchName,
        @Nullable Integer defaultDarkSyntaxHighlightingTheme,
        @Nullable String defaultPreferredLanguage,
        @Nullable Integer defaultSyntaxHighlightingTheme,
        @Nullable Boolean defaultProjectDeletionProtection,
        @Nullable String defaultSearchScope) {}
