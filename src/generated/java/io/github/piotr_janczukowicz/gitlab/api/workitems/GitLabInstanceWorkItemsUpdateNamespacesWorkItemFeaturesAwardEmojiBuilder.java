package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmojiBuilder {

    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmojiAction action;
    private String name;

    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmojiBuilder() {}

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmojiBuilder builder() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmojiBuilder();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmojiBuilder builder(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmoji from) {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmojiBuilder()
                .action(from.action())
                .name(from.name());
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmojiBuilder action(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmojiAction action) {
        this.action = action;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmojiBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmoji build() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmoji(action, name);
    }
}
