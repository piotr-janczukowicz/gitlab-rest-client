package io.github.piotr_janczukowicz.gitlab.api.notes;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupNotesCreateAwardEmojiPayloadBuilder {

    private String name;

    private GitLabGroupNotesCreateAwardEmojiPayloadBuilder() {}

    public static GitLabGroupNotesCreateAwardEmojiPayloadBuilder builder() {
        return new GitLabGroupNotesCreateAwardEmojiPayloadBuilder();
    }

    public static GitLabGroupNotesCreateAwardEmojiPayloadBuilder builder(final GitLabGroupNotesCreateAwardEmojiPayload from) {
        return new GitLabGroupNotesCreateAwardEmojiPayloadBuilder()
                .name(from.name());
    }

    public GitLabGroupNotesCreateAwardEmojiPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupNotesCreateAwardEmojiPayload build() {
        return new GitLabGroupNotesCreateAwardEmojiPayload(name);
    }
}
