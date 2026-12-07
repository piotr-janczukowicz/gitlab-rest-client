package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsListNamespacesWorkItemsAwardEmojiFilterBuilder {

    private String cursor;

    private GitLabInstanceWorkItemsListNamespacesWorkItemsAwardEmojiFilterBuilder() {}

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsAwardEmojiFilterBuilder builder() {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsAwardEmojiFilterBuilder();
    }

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsAwardEmojiFilterBuilder builder(final GitLabInstanceWorkItemsListNamespacesWorkItemsAwardEmojiFilter from) {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsAwardEmojiFilterBuilder()
                .cursor(from.cursor());
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsAwardEmojiFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsAwardEmojiFilter build() {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsAwardEmojiFilter(cursor);
    }
}
