package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabApplicationSettingGlobalBuilder {

    private String globalSearchSnippetTitlesEnabled;
    private String globalSearchUsersEnabled;
    private String globalSearchGroupsEnabled;
    private String globalSearchWorkItemsEnabled;
    private String globalSearchMergeRequestsEnabled;
    private String globalSearchBlockAnonymousSearchesEnabled;
    private String globalSearchCodeEnabled;
    private String globalSearchCommitsEnabled;
    private String globalSearchWikiEnabled;
    private String globalSearchLimitedIndexingEnabled;

    private GitLabApplicationSettingGlobalBuilder() {}

    public static GitLabApplicationSettingGlobalBuilder builder() {
        return new GitLabApplicationSettingGlobalBuilder();
    }

    public static GitLabApplicationSettingGlobalBuilder builder(final GitLabApplicationSettingGlobal from) {
        return new GitLabApplicationSettingGlobalBuilder()
                .globalSearchSnippetTitlesEnabled(from.globalSearchSnippetTitlesEnabled())
                .globalSearchUsersEnabled(from.globalSearchUsersEnabled())
                .globalSearchGroupsEnabled(from.globalSearchGroupsEnabled())
                .globalSearchWorkItemsEnabled(from.globalSearchWorkItemsEnabled())
                .globalSearchMergeRequestsEnabled(from.globalSearchMergeRequestsEnabled())
                .globalSearchBlockAnonymousSearchesEnabled(from.globalSearchBlockAnonymousSearchesEnabled())
                .globalSearchCodeEnabled(from.globalSearchCodeEnabled())
                .globalSearchCommitsEnabled(from.globalSearchCommitsEnabled())
                .globalSearchWikiEnabled(from.globalSearchWikiEnabled())
                .globalSearchLimitedIndexingEnabled(from.globalSearchLimitedIndexingEnabled());
    }

    public GitLabApplicationSettingGlobalBuilder globalSearchSnippetTitlesEnabled(final String globalSearchSnippetTitlesEnabled) {
        this.globalSearchSnippetTitlesEnabled = globalSearchSnippetTitlesEnabled;
        return this;
    }

    public GitLabApplicationSettingGlobalBuilder globalSearchUsersEnabled(final String globalSearchUsersEnabled) {
        this.globalSearchUsersEnabled = globalSearchUsersEnabled;
        return this;
    }

    public GitLabApplicationSettingGlobalBuilder globalSearchGroupsEnabled(final String globalSearchGroupsEnabled) {
        this.globalSearchGroupsEnabled = globalSearchGroupsEnabled;
        return this;
    }

    public GitLabApplicationSettingGlobalBuilder globalSearchWorkItemsEnabled(final String globalSearchWorkItemsEnabled) {
        this.globalSearchWorkItemsEnabled = globalSearchWorkItemsEnabled;
        return this;
    }

    public GitLabApplicationSettingGlobalBuilder globalSearchMergeRequestsEnabled(final String globalSearchMergeRequestsEnabled) {
        this.globalSearchMergeRequestsEnabled = globalSearchMergeRequestsEnabled;
        return this;
    }

    public GitLabApplicationSettingGlobalBuilder globalSearchBlockAnonymousSearchesEnabled(final String globalSearchBlockAnonymousSearchesEnabled) {
        this.globalSearchBlockAnonymousSearchesEnabled = globalSearchBlockAnonymousSearchesEnabled;
        return this;
    }

    public GitLabApplicationSettingGlobalBuilder globalSearchCodeEnabled(final String globalSearchCodeEnabled) {
        this.globalSearchCodeEnabled = globalSearchCodeEnabled;
        return this;
    }

    public GitLabApplicationSettingGlobalBuilder globalSearchCommitsEnabled(final String globalSearchCommitsEnabled) {
        this.globalSearchCommitsEnabled = globalSearchCommitsEnabled;
        return this;
    }

    public GitLabApplicationSettingGlobalBuilder globalSearchWikiEnabled(final String globalSearchWikiEnabled) {
        this.globalSearchWikiEnabled = globalSearchWikiEnabled;
        return this;
    }

    public GitLabApplicationSettingGlobalBuilder globalSearchLimitedIndexingEnabled(final String globalSearchLimitedIndexingEnabled) {
        this.globalSearchLimitedIndexingEnabled = globalSearchLimitedIndexingEnabled;
        return this;
    }

    public GitLabApplicationSettingGlobal build() {
        return new GitLabApplicationSettingGlobal(globalSearchSnippetTitlesEnabled, globalSearchUsersEnabled, globalSearchGroupsEnabled, globalSearchWorkItemsEnabled, globalSearchMergeRequestsEnabled, globalSearchBlockAnonymousSearchesEnabled, globalSearchCodeEnabled, globalSearchCommitsEnabled, globalSearchWikiEnabled, globalSearchLimitedIndexingEnabled);
    }
}
