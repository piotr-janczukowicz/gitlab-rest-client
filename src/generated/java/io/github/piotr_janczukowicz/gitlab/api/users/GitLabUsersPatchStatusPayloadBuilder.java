package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUsersPatchStatusPayloadBuilder {

    private String emoji;
    private String message;
    private String availability;
    private GitLabUsersPatchStatusClearStatusAfter clearStatusAfter;

    private GitLabUsersPatchStatusPayloadBuilder() {}

    public static GitLabUsersPatchStatusPayloadBuilder builder() {
        return new GitLabUsersPatchStatusPayloadBuilder();
    }

    public static GitLabUsersPatchStatusPayloadBuilder builder(final GitLabUsersPatchStatusPayload from) {
        return new GitLabUsersPatchStatusPayloadBuilder()
                .emoji(from.emoji())
                .message(from.message())
                .availability(from.availability())
                .clearStatusAfter(from.clearStatusAfter());
    }

    public GitLabUsersPatchStatusPayloadBuilder emoji(final String emoji) {
        this.emoji = emoji;
        return this;
    }

    public GitLabUsersPatchStatusPayloadBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitLabUsersPatchStatusPayloadBuilder availability(final String availability) {
        this.availability = availability;
        return this;
    }

    public GitLabUsersPatchStatusPayloadBuilder clearStatusAfter(final GitLabUsersPatchStatusClearStatusAfter clearStatusAfter) {
        this.clearStatusAfter = clearStatusAfter;
        return this;
    }

    public GitLabUsersPatchStatusPayload build() {
        return new GitLabUsersPatchStatusPayload(emoji, message, availability, clearStatusAfter);
    }
}
