package io.github.piotr_janczukowicz.gitlab.api.emojireactions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectEmojiReactionsCreateRequestsAwardEmojiPayloadBuilder {

    private String name;

    private GitLabProjectEmojiReactionsCreateRequestsAwardEmojiPayloadBuilder() {}

    public static GitLabProjectEmojiReactionsCreateRequestsAwardEmojiPayloadBuilder builder() {
        return new GitLabProjectEmojiReactionsCreateRequestsAwardEmojiPayloadBuilder();
    }

    public static GitLabProjectEmojiReactionsCreateRequestsAwardEmojiPayloadBuilder builder(final GitLabProjectEmojiReactionsCreateRequestsAwardEmojiPayload from) {
        return new GitLabProjectEmojiReactionsCreateRequestsAwardEmojiPayloadBuilder()
                .name(from.name());
    }

    public GitLabProjectEmojiReactionsCreateRequestsAwardEmojiPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectEmojiReactionsCreateRequestsAwardEmojiPayload build() {
        return new GitLabProjectEmojiReactionsCreateRequestsAwardEmojiPayload(name);
    }
}
