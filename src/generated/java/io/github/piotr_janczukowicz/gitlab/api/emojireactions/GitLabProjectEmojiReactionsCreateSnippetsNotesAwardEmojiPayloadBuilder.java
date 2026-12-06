package io.github.piotr_janczukowicz.gitlab.api.emojireactions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectEmojiReactionsCreateSnippetsNotesAwardEmojiPayloadBuilder {

    private String name;

    private GitLabProjectEmojiReactionsCreateSnippetsNotesAwardEmojiPayloadBuilder() {}

    public static GitLabProjectEmojiReactionsCreateSnippetsNotesAwardEmojiPayloadBuilder builder() {
        return new GitLabProjectEmojiReactionsCreateSnippetsNotesAwardEmojiPayloadBuilder();
    }

    public static GitLabProjectEmojiReactionsCreateSnippetsNotesAwardEmojiPayloadBuilder builder(final GitLabProjectEmojiReactionsCreateSnippetsNotesAwardEmojiPayload from) {
        return new GitLabProjectEmojiReactionsCreateSnippetsNotesAwardEmojiPayloadBuilder()
                .name(from.name());
    }

    public GitLabProjectEmojiReactionsCreateSnippetsNotesAwardEmojiPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectEmojiReactionsCreateSnippetsNotesAwardEmojiPayload build() {
        return new GitLabProjectEmojiReactionsCreateSnippetsNotesAwardEmojiPayload(name);
    }
}
