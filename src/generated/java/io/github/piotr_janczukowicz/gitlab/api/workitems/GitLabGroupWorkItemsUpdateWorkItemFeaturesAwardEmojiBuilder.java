package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupWorkItemsUpdateWorkItemFeaturesAwardEmojiBuilder {

    private GitLabGroupWorkItemsUpdateWorkItemFeaturesAwardEmojiAction action;
    private String name;

    private GitLabGroupWorkItemsUpdateWorkItemFeaturesAwardEmojiBuilder() {}

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesAwardEmojiBuilder builder() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesAwardEmojiBuilder();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesAwardEmojiBuilder builder(final GitLabGroupWorkItemsUpdateWorkItemFeaturesAwardEmoji from) {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesAwardEmojiBuilder()
                .action(from.action())
                .name(from.name());
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesAwardEmojiBuilder action(final GitLabGroupWorkItemsUpdateWorkItemFeaturesAwardEmojiAction action) {
        this.action = action;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesAwardEmojiBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesAwardEmoji build() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesAwardEmoji(action, name);
    }
}
