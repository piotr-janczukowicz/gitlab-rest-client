package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSettingsUpdateGlobalBuilder {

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

    private GitLabSettingsUpdateGlobalBuilder() {}

    public static GitLabSettingsUpdateGlobalBuilder builder() {
        return new GitLabSettingsUpdateGlobalBuilder();
    }

    public static GitLabSettingsUpdateGlobalBuilder builder(final GitLabSettingsUpdateGlobal from) {
        return new GitLabSettingsUpdateGlobalBuilder()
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

    public GitLabSettingsUpdateGlobalBuilder globalSearchSnippetTitlesEnabled(final String globalSearchSnippetTitlesEnabled) {
        this.globalSearchSnippetTitlesEnabled = globalSearchSnippetTitlesEnabled;
        return this;
    }

    public GitLabSettingsUpdateGlobalBuilder globalSearchUsersEnabled(final String globalSearchUsersEnabled) {
        this.globalSearchUsersEnabled = globalSearchUsersEnabled;
        return this;
    }

    public GitLabSettingsUpdateGlobalBuilder globalSearchGroupsEnabled(final String globalSearchGroupsEnabled) {
        this.globalSearchGroupsEnabled = globalSearchGroupsEnabled;
        return this;
    }

    public GitLabSettingsUpdateGlobalBuilder globalSearchWorkItemsEnabled(final String globalSearchWorkItemsEnabled) {
        this.globalSearchWorkItemsEnabled = globalSearchWorkItemsEnabled;
        return this;
    }

    public GitLabSettingsUpdateGlobalBuilder globalSearchMergeRequestsEnabled(final String globalSearchMergeRequestsEnabled) {
        this.globalSearchMergeRequestsEnabled = globalSearchMergeRequestsEnabled;
        return this;
    }

    public GitLabSettingsUpdateGlobalBuilder globalSearchBlockAnonymousSearchesEnabled(final String globalSearchBlockAnonymousSearchesEnabled) {
        this.globalSearchBlockAnonymousSearchesEnabled = globalSearchBlockAnonymousSearchesEnabled;
        return this;
    }

    public GitLabSettingsUpdateGlobalBuilder globalSearchCodeEnabled(final String globalSearchCodeEnabled) {
        this.globalSearchCodeEnabled = globalSearchCodeEnabled;
        return this;
    }

    public GitLabSettingsUpdateGlobalBuilder globalSearchCommitsEnabled(final String globalSearchCommitsEnabled) {
        this.globalSearchCommitsEnabled = globalSearchCommitsEnabled;
        return this;
    }

    public GitLabSettingsUpdateGlobalBuilder globalSearchWikiEnabled(final String globalSearchWikiEnabled) {
        this.globalSearchWikiEnabled = globalSearchWikiEnabled;
        return this;
    }

    public GitLabSettingsUpdateGlobalBuilder globalSearchLimitedIndexingEnabled(final String globalSearchLimitedIndexingEnabled) {
        this.globalSearchLimitedIndexingEnabled = globalSearchLimitedIndexingEnabled;
        return this;
    }

    public GitLabSettingsUpdateGlobal build() {
        return new GitLabSettingsUpdateGlobal(globalSearchSnippetTitlesEnabled, globalSearchUsersEnabled, globalSearchGroupsEnabled, globalSearchWorkItemsEnabled, globalSearchMergeRequestsEnabled, globalSearchBlockAnonymousSearchesEnabled, globalSearchCodeEnabled, globalSearchCommitsEnabled, globalSearchWikiEnabled, globalSearchLimitedIndexingEnabled);
    }
}
