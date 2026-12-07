package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsListWorkItemsAwardEmojiFilterBuilder {

    private String cursor;

    private GitLabProjectWorkItemsListWorkItemsAwardEmojiFilterBuilder() {}

    public static GitLabProjectWorkItemsListWorkItemsAwardEmojiFilterBuilder builder() {
        return new GitLabProjectWorkItemsListWorkItemsAwardEmojiFilterBuilder();
    }

    public static GitLabProjectWorkItemsListWorkItemsAwardEmojiFilterBuilder builder(final GitLabProjectWorkItemsListWorkItemsAwardEmojiFilter from) {
        return new GitLabProjectWorkItemsListWorkItemsAwardEmojiFilterBuilder()
                .cursor(from.cursor());
    }

    public GitLabProjectWorkItemsListWorkItemsAwardEmojiFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsAwardEmojiFilter build() {
        return new GitLabProjectWorkItemsListWorkItemsAwardEmojiFilter(cursor);
    }
}
