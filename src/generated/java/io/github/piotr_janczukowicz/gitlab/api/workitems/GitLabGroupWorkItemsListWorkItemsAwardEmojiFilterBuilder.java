package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsListWorkItemsAwardEmojiFilterBuilder {

    private String cursor;

    private GitLabGroupWorkItemsListWorkItemsAwardEmojiFilterBuilder() {}

    public static GitLabGroupWorkItemsListWorkItemsAwardEmojiFilterBuilder builder() {
        return new GitLabGroupWorkItemsListWorkItemsAwardEmojiFilterBuilder();
    }

    public static GitLabGroupWorkItemsListWorkItemsAwardEmojiFilterBuilder builder(final GitLabGroupWorkItemsListWorkItemsAwardEmojiFilter from) {
        return new GitLabGroupWorkItemsListWorkItemsAwardEmojiFilterBuilder()
                .cursor(from.cursor());
    }

    public GitLabGroupWorkItemsListWorkItemsAwardEmojiFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsAwardEmojiFilter build() {
        return new GitLabGroupWorkItemsListWorkItemsAwardEmojiFilter(cursor);
    }
}
