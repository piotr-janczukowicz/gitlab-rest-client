package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabApplicationSettingDefault(
        @Nullable String defaultArtifactsExpireIn,
        @Nullable String defaultBranchName,
        @Nullable String defaultBranchProtection,
        @Nullable GitLabApplicationSettingDefaultBranchProtectionDefaults defaultBranchProtectionDefaults,
        @Nullable String defaultCiConfigPath,
        @Nullable String defaultGroupVisibility,
        @Nullable String defaultPreferredLanguage,
        @Nullable String defaultProjectCreation,
        @Nullable String defaultProjectVisibility,
        @Nullable String defaultProjectsLimit,
        @Nullable String defaultRemoveSourceBranchAfterMerge,
        @Nullable String defaultSnippetVisibility,
        @Nullable String defaultSyntaxHighlightingTheme,
        @Nullable String defaultDarkSyntaxHighlightingTheme,
        @Nullable String defaultSearchScope,
        @Nullable String defaultProjectDeletionProtection) {}
