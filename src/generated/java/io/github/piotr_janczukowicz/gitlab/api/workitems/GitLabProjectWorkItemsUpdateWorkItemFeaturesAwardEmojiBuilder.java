package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWorkItemsUpdateWorkItemFeaturesAwardEmojiBuilder {

    private GitLabProjectWorkItemsUpdateWorkItemFeaturesAwardEmojiAction action;
    private String name;

    private GitLabProjectWorkItemsUpdateWorkItemFeaturesAwardEmojiBuilder() {}

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesAwardEmojiBuilder builder() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesAwardEmojiBuilder();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesAwardEmojiBuilder builder(final GitLabProjectWorkItemsUpdateWorkItemFeaturesAwardEmoji from) {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesAwardEmojiBuilder()
                .action(from.action())
                .name(from.name());
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesAwardEmojiBuilder action(final GitLabProjectWorkItemsUpdateWorkItemFeaturesAwardEmojiAction action) {
        this.action = action;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesAwardEmojiBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesAwardEmoji build() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesAwardEmoji(action, name);
    }
}
