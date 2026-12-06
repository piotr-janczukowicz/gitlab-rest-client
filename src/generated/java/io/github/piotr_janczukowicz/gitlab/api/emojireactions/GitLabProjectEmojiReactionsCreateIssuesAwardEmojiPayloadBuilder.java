package io.github.piotr_janczukowicz.gitlab.api.emojireactions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectEmojiReactionsCreateIssuesAwardEmojiPayloadBuilder {

    private String name;

    private GitLabProjectEmojiReactionsCreateIssuesAwardEmojiPayloadBuilder() {}

    public static GitLabProjectEmojiReactionsCreateIssuesAwardEmojiPayloadBuilder builder() {
        return new GitLabProjectEmojiReactionsCreateIssuesAwardEmojiPayloadBuilder();
    }

    public static GitLabProjectEmojiReactionsCreateIssuesAwardEmojiPayloadBuilder builder(final GitLabProjectEmojiReactionsCreateIssuesAwardEmojiPayload from) {
        return new GitLabProjectEmojiReactionsCreateIssuesAwardEmojiPayloadBuilder()
                .name(from.name());
    }

    public GitLabProjectEmojiReactionsCreateIssuesAwardEmojiPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectEmojiReactionsCreateIssuesAwardEmojiPayload build() {
        return new GitLabProjectEmojiReactionsCreateIssuesAwardEmojiPayload(name);
    }
}
