package io.github.piotr_janczukowicz.gitlab.api.emojireactions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectEmojiReactionsCreateRequestsNotesAwardEmojiPayloadBuilder {

    private String name;

    private GitLabProjectEmojiReactionsCreateRequestsNotesAwardEmojiPayloadBuilder() {}

    public static GitLabProjectEmojiReactionsCreateRequestsNotesAwardEmojiPayloadBuilder builder() {
        return new GitLabProjectEmojiReactionsCreateRequestsNotesAwardEmojiPayloadBuilder();
    }

    public static GitLabProjectEmojiReactionsCreateRequestsNotesAwardEmojiPayloadBuilder builder(final GitLabProjectEmojiReactionsCreateRequestsNotesAwardEmojiPayload from) {
        return new GitLabProjectEmojiReactionsCreateRequestsNotesAwardEmojiPayloadBuilder()
                .name(from.name());
    }

    public GitLabProjectEmojiReactionsCreateRequestsNotesAwardEmojiPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectEmojiReactionsCreateRequestsNotesAwardEmojiPayload build() {
        return new GitLabProjectEmojiReactionsCreateRequestsNotesAwardEmojiPayload(name);
    }
}
