package io.github.piotr_janczukowicz.gitlab.api.epics;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupEpicsCreateAwardEmojiPayloadBuilder {

    private String name;

    private GitLabGroupEpicsCreateAwardEmojiPayloadBuilder() {}

    public static GitLabGroupEpicsCreateAwardEmojiPayloadBuilder builder() {
        return new GitLabGroupEpicsCreateAwardEmojiPayloadBuilder();
    }

    public static GitLabGroupEpicsCreateAwardEmojiPayloadBuilder builder(final GitLabGroupEpicsCreateAwardEmojiPayload from) {
        return new GitLabGroupEpicsCreateAwardEmojiPayloadBuilder()
                .name(from.name());
    }

    public GitLabGroupEpicsCreateAwardEmojiPayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabGroupEpicsCreateAwardEmojiPayload build() {
        return new GitLabGroupEpicsCreateAwardEmojiPayload(name);
    }
}
