package io.github.piotr_janczukowicz.gitlab.api.emojireactions;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectEmojiReactionsCreateIssuesNotesAwardEmojiPayloadBuilder {

    private String name;

    private GitLabProjectEmojiReactionsCreateIssuesNotesAwardEmojiPayloadBuilder() {}

    public static GitLabProjectEmojiReactionsCreateIssuesNotesAwardEmojiPayloadBuilder builder() {
        return new GitLabProjectEmojiReactionsCreateIssuesNotesAwardEmojiPayloadBuilder();
    }

    public static GitLabProjectEmojiReactionsCreateIssuesNotesAwardEmojiPayloadBuilder builder(final GitLabProjectEmojiReactionsCreateIssuesNotesAwardEmojiPayload from) {
        return new GitLabProjectEmojiReactionsCreateIssuesNotesAwardEmojiPayloadBuilder()
                .name(from.name());
    }

    public GitLabProjectEmojiReactionsCreateIssuesNotesAwardEmojiPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectEmojiReactionsCreateIssuesNotesAwardEmojiPayload build() {
        return new GitLabProjectEmojiReactionsCreateIssuesNotesAwardEmojiPayload(name);
    }
}
