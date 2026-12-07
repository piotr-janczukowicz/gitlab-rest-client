package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabWorkItemsFeaturesAwardEmojiBuilder {

    private Integer upvotes;
    private Integer downvotes;
    private String newCustomEmojiPath;

    private GitLabWorkItemsFeaturesAwardEmojiBuilder() {}

    public static GitLabWorkItemsFeaturesAwardEmojiBuilder builder() {
        return new GitLabWorkItemsFeaturesAwardEmojiBuilder();
    }

    public static GitLabWorkItemsFeaturesAwardEmojiBuilder builder(final GitLabWorkItemsFeaturesAwardEmoji from) {
        return new GitLabWorkItemsFeaturesAwardEmojiBuilder()
                .upvotes(from.upvotes())
                .downvotes(from.downvotes())
                .newCustomEmojiPath(from.newCustomEmojiPath());
    }

    public GitLabWorkItemsFeaturesAwardEmojiBuilder upvotes(final Integer upvotes) {
        this.upvotes = upvotes;
        return this;
    }

    public GitLabWorkItemsFeaturesAwardEmojiBuilder downvotes(final Integer downvotes) {
        this.downvotes = downvotes;
        return this;
    }

    public GitLabWorkItemsFeaturesAwardEmojiBuilder newCustomEmojiPath(final String newCustomEmojiPath) {
        this.newCustomEmojiPath = newCustomEmojiPath;
        return this;
    }

    public GitLabWorkItemsFeaturesAwardEmoji build() {
        return new GitLabWorkItemsFeaturesAwardEmoji(upvotes, downvotes, newCustomEmojiPath);
    }
}
