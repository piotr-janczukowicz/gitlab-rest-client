package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabApplicationSettingDefaultBuilder {

    private String defaultArtifactsExpireIn;
    private String defaultBranchName;
    private String defaultBranchProtection;
    private GitLabApplicationSettingDefaultBranchProtectionDefaults defaultBranchProtectionDefaults;
    private String defaultCiConfigPath;
    private String defaultGroupVisibility;
    private String defaultPreferredLanguage;
    private String defaultProjectCreation;
    private String defaultProjectVisibility;
    private String defaultProjectsLimit;
    private String defaultRemoveSourceBranchAfterMerge;
    private String defaultSnippetVisibility;
    private String defaultSyntaxHighlightingTheme;
    private String defaultDarkSyntaxHighlightingTheme;
    private String defaultSearchScope;
    private String defaultProjectDeletionProtection;

    private GitLabApplicationSettingDefaultBuilder() {}

    public static GitLabApplicationSettingDefaultBuilder builder() {
        return new GitLabApplicationSettingDefaultBuilder();
    }

    public static GitLabApplicationSettingDefaultBuilder builder(final GitLabApplicationSettingDefault from) {
        return new GitLabApplicationSettingDefaultBuilder()
                .defaultArtifactsExpireIn(from.defaultArtifactsExpireIn())
                .defaultBranchName(from.defaultBranchName())
                .defaultBranchProtection(from.defaultBranchProtection())
                .defaultBranchProtectionDefaults(from.defaultBranchProtectionDefaults())
                .defaultCiConfigPath(from.defaultCiConfigPath())
                .defaultGroupVisibility(from.defaultGroupVisibility())
                .defaultPreferredLanguage(from.defaultPreferredLanguage())
                .defaultProjectCreation(from.defaultProjectCreation())
                .defaultProjectVisibility(from.defaultProjectVisibility())
                .defaultProjectsLimit(from.defaultProjectsLimit())
                .defaultRemoveSourceBranchAfterMerge(from.defaultRemoveSourceBranchAfterMerge())
                .defaultSnippetVisibility(from.defaultSnippetVisibility())
                .defaultSyntaxHighlightingTheme(from.defaultSyntaxHighlightingTheme())
                .defaultDarkSyntaxHighlightingTheme(from.defaultDarkSyntaxHighlightingTheme())
                .defaultSearchScope(from.defaultSearchScope())
                .defaultProjectDeletionProtection(from.defaultProjectDeletionProtection());
    }

    public GitLabApplicationSettingDefaultBuilder defaultArtifactsExpireIn(final String defaultArtifactsExpireIn) {
        this.defaultArtifactsExpireIn = defaultArtifactsExpireIn;
        return this;
    }

    public GitLabApplicationSettingDefaultBuilder defaultBranchName(final String defaultBranchName) {
        this.defaultBranchName = defaultBranchName;
        return this;
    }

    public GitLabApplicationSettingDefaultBuilder defaultBranchProtection(final String defaultBranchProtection) {
        this.defaultBranchProtection = defaultBranchProtection;
        return this;
    }

    public GitLabApplicationSettingDefaultBuilder defaultBranchProtectionDefaults(final GitLabApplicationSettingDefaultBranchProtectionDefaults defaultBranchProtectionDefaults) {
        this.defaultBranchProtectionDefaults = defaultBranchProtectionDefaults;
        return this;
    }

    public GitLabApplicationSettingDefaultBuilder defaultCiConfigPath(final String defaultCiConfigPath) {
        this.defaultCiConfigPath = defaultCiConfigPath;
        return this;
    }

    public GitLabApplicationSettingDefaultBuilder defaultGroupVisibility(final String defaultGroupVisibility) {
        this.defaultGroupVisibility = defaultGroupVisibility;
        return this;
    }

    public GitLabApplicationSettingDefaultBuilder defaultPreferredLanguage(final String defaultPreferredLanguage) {
        this.defaultPreferredLanguage = defaultPreferredLanguage;
        return this;
    }

    public GitLabApplicationSettingDefaultBuilder defaultProjectCreation(final String defaultProjectCreation) {
        this.defaultProjectCreation = defaultProjectCreation;
        return this;
    }

    public GitLabApplicationSettingDefaultBuilder defaultProjectVisibility(final String defaultProjectVisibility) {
        this.defaultProjectVisibility = defaultProjectVisibility;
        return this;
    }

    public GitLabApplicationSettingDefaultBuilder defaultProjectsLimit(final String defaultProjectsLimit) {
        this.defaultProjectsLimit = defaultProjectsLimit;
        return this;
    }

    public GitLabApplicationSettingDefaultBuilder defaultRemoveSourceBranchAfterMerge(final String defaultRemoveSourceBranchAfterMerge) {
        this.defaultRemoveSourceBranchAfterMerge = defaultRemoveSourceBranchAfterMerge;
        return this;
    }

    public GitLabApplicationSettingDefaultBuilder defaultSnippetVisibility(final String defaultSnippetVisibility) {
        this.defaultSnippetVisibility = defaultSnippetVisibility;
        return this;
    }

    public GitLabApplicationSettingDefaultBuilder defaultSyntaxHighlightingTheme(final String defaultSyntaxHighlightingTheme) {
        this.defaultSyntaxHighlightingTheme = defaultSyntaxHighlightingTheme;
        return this;
    }

    public GitLabApplicationSettingDefaultBuilder defaultDarkSyntaxHighlightingTheme(final String defaultDarkSyntaxHighlightingTheme) {
        this.defaultDarkSyntaxHighlightingTheme = defaultDarkSyntaxHighlightingTheme;
        return this;
    }

    public GitLabApplicationSettingDefaultBuilder defaultSearchScope(final String defaultSearchScope) {
        this.defaultSearchScope = defaultSearchScope;
        return this;
    }

    public GitLabApplicationSettingDefaultBuilder defaultProjectDeletionProtection(final String defaultProjectDeletionProtection) {
        this.defaultProjectDeletionProtection = defaultProjectDeletionProtection;
        return this;
    }

    public GitLabApplicationSettingDefault build() {
        return new GitLabApplicationSettingDefault(defaultArtifactsExpireIn, defaultBranchName, defaultBranchProtection, defaultBranchProtectionDefaults, defaultCiConfigPath, defaultGroupVisibility, defaultPreferredLanguage, defaultProjectCreation, defaultProjectVisibility, defaultProjectsLimit, defaultRemoveSourceBranchAfterMerge, defaultSnippetVisibility, defaultSyntaxHighlightingTheme, defaultDarkSyntaxHighlightingTheme, defaultSearchScope, defaultProjectDeletionProtection);
    }
}
