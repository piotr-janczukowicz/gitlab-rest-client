package io.github.piotr_janczukowicz.gitlab.api.emojireactions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectEmojiReactionsCreateSnippetsAwardEmojiPayloadBuilder {

    private String name;

    private GitLabProjectEmojiReactionsCreateSnippetsAwardEmojiPayloadBuilder() {}

    public static GitLabProjectEmojiReactionsCreateSnippetsAwardEmojiPayloadBuilder builder() {
        return new GitLabProjectEmojiReactionsCreateSnippetsAwardEmojiPayloadBuilder();
    }

    public static GitLabProjectEmojiReactionsCreateSnippetsAwardEmojiPayloadBuilder builder(final GitLabProjectEmojiReactionsCreateSnippetsAwardEmojiPayload from) {
        return new GitLabProjectEmojiReactionsCreateSnippetsAwardEmojiPayloadBuilder()
                .name(from.name());
    }

    public GitLabProjectEmojiReactionsCreateSnippetsAwardEmojiPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectEmojiReactionsCreateSnippetsAwardEmojiPayload build() {
        return new GitLabProjectEmojiReactionsCreateSnippetsAwardEmojiPayload(name);
    }
}
