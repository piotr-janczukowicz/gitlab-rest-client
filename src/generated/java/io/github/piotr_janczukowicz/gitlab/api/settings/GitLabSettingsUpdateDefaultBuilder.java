package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;

@Generated
public final class GitLabSettingsUpdateDefaultBuilder {

    private String defaultArtifactsExpireIn;
    private String defaultCiConfigPath;
    private GitLabSettingsUpdateDefaultProjectCreation defaultProjectCreation;
    private Boolean defaultRemoveSourceBranchAfterMerge;
    private GitLabSettingsUpdateDefaultBranchProtection defaultBranchProtection;
    private GitLabSettingsUpdateDefaultBranchProtectionDefaults defaultBranchProtectionDefaults;
    private GitLabVisibility defaultGroupVisibility;
    private GitLabVisibility defaultProjectVisibility;
    private Integer defaultProjectsLimit;
    private GitLabVisibility defaultSnippetVisibility;
    private String defaultBranchName;
    private Integer defaultDarkSyntaxHighlightingTheme;
    private String defaultPreferredLanguage;
    private Integer defaultSyntaxHighlightingTheme;
    private Boolean defaultProjectDeletionProtection;
    private String defaultSearchScope;

    private GitLabSettingsUpdateDefaultBuilder() {}

    public static GitLabSettingsUpdateDefaultBuilder builder() {
        return new GitLabSettingsUpdateDefaultBuilder();
    }

    public static GitLabSettingsUpdateDefaultBuilder builder(final GitLabSettingsUpdateDefault from) {
        return new GitLabSettingsUpdateDefaultBuilder()
                .defaultArtifactsExpireIn(from.defaultArtifactsExpireIn())
                .defaultCiConfigPath(from.defaultCiConfigPath())
                .defaultProjectCreation(from.defaultProjectCreation())
                .defaultRemoveSourceBranchAfterMerge(from.defaultRemoveSourceBranchAfterMerge())
                .defaultBranchProtection(from.defaultBranchProtection())
                .defaultBranchProtectionDefaults(from.defaultBranchProtectionDefaults())
                .defaultGroupVisibility(from.defaultGroupVisibility())
                .defaultProjectVisibility(from.defaultProjectVisibility())
                .defaultProjectsLimit(from.defaultProjectsLimit())
                .defaultSnippetVisibility(from.defaultSnippetVisibility())
                .defaultBranchName(from.defaultBranchName())
                .defaultDarkSyntaxHighlightingTheme(from.defaultDarkSyntaxHighlightingTheme())
                .defaultPreferredLanguage(from.defaultPreferredLanguage())
                .defaultSyntaxHighlightingTheme(from.defaultSyntaxHighlightingTheme())
                .defaultProjectDeletionProtection(from.defaultProjectDeletionProtection())
                .defaultSearchScope(from.defaultSearchScope());
    }

    public GitLabSettingsUpdateDefaultBuilder defaultArtifactsExpireIn(final String defaultArtifactsExpireIn) {
        this.defaultArtifactsExpireIn = defaultArtifactsExpireIn;
        return this;
    }

    public GitLabSettingsUpdateDefaultBuilder defaultCiConfigPath(final String defaultCiConfigPath) {
        this.defaultCiConfigPath = defaultCiConfigPath;
        return this;
    }

    public GitLabSettingsUpdateDefaultBuilder defaultProjectCreation(final GitLabSettingsUpdateDefaultProjectCreation defaultProjectCreation) {
        this.defaultProjectCreation = defaultProjectCreation;
        return this;
    }

    public GitLabSettingsUpdateDefaultBuilder defaultRemoveSourceBranchAfterMerge(final Boolean defaultRemoveSourceBranchAfterMerge) {
        this.defaultRemoveSourceBranchAfterMerge = defaultRemoveSourceBranchAfterMerge;
        return this;
    }

    public GitLabSettingsUpdateDefaultBuilder defaultBranchProtection(final GitLabSettingsUpdateDefaultBranchProtection defaultBranchProtection) {
        this.defaultBranchProtection = defaultBranchProtection;
        return this;
    }

    public GitLabSettingsUpdateDefaultBuilder defaultBranchProtectionDefaults(final GitLabSettingsUpdateDefaultBranchProtectionDefaults defaultBranchProtectionDefaults) {
        this.defaultBranchProtectionDefaults = defaultBranchProtectionDefaults;
        return this;
    }

    public GitLabSettingsUpdateDefaultBuilder defaultGroupVisibility(final GitLabVisibility defaultGroupVisibility) {
        this.defaultGroupVisibility = defaultGroupVisibility;
        return this;
    }

    public GitLabSettingsUpdateDefaultBuilder defaultProjectVisibility(final GitLabVisibility defaultProjectVisibility) {
        this.defaultProjectVisibility = defaultProjectVisibility;
        return this;
    }

    public GitLabSettingsUpdateDefaultBuilder defaultProjectsLimit(final Integer defaultProjectsLimit) {
        this.defaultProjectsLimit = defaultProjectsLimit;
        return this;
    }

    public GitLabSettingsUpdateDefaultBuilder defaultSnippetVisibility(final GitLabVisibility defaultSnippetVisibility) {
        this.defaultSnippetVisibility = defaultSnippetVisibility;
        return this;
    }

    public GitLabSettingsUpdateDefaultBuilder defaultBranchName(final String defaultBranchName) {
        this.defaultBranchName = defaultBranchName;
        return this;
    }

    public GitLabSettingsUpdateDefaultBuilder defaultDarkSyntaxHighlightingTheme(final Integer defaultDarkSyntaxHighlightingTheme) {
        this.defaultDarkSyntaxHighlightingTheme = defaultDarkSyntaxHighlightingTheme;
        return this;
    }

    public GitLabSettingsUpdateDefaultBuilder defaultPreferredLanguage(final String defaultPreferredLanguage) {
        this.defaultPreferredLanguage = defaultPreferredLanguage;
        return this;
    }

    public GitLabSettingsUpdateDefaultBuilder defaultSyntaxHighlightingTheme(final Integer defaultSyntaxHighlightingTheme) {
        this.defaultSyntaxHighlightingTheme = defaultSyntaxHighlightingTheme;
        return this;
    }

    public GitLabSettingsUpdateDefaultBuilder defaultProjectDeletionProtection(final Boolean defaultProjectDeletionProtection) {
        this.defaultProjectDeletionProtection = defaultProjectDeletionProtection;
        return this;
    }

    public GitLabSettingsUpdateDefaultBuilder defaultSearchScope(final String defaultSearchScope) {
        this.defaultSearchScope = defaultSearchScope;
        return this;
    }

    public GitLabSettingsUpdateDefault build() {
        return new GitLabSettingsUpdateDefault(defaultArtifactsExpireIn, defaultCiConfigPath, defaultProjectCreation, defaultRemoveSourceBranchAfterMerge, defaultBranchProtection, defaultBranchProtectionDefaults, defaultGroupVisibility, defaultProjectVisibility, defaultProjectsLimit, defaultSnippetVisibility, defaultBranchName, defaultDarkSyntaxHighlightingTheme, defaultPreferredLanguage, defaultSyntaxHighlightingTheme, defaultProjectDeletionProtection, defaultSearchScope);
    }
}
