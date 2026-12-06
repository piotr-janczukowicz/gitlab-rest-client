package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUsersUpdateStatusPayloadBuilder {

    private String emoji;
    private String message;
    private String availability;
    private GitLabUsersUpdateStatusClearStatusAfter clearStatusAfter;

    private GitLabUsersUpdateStatusPayloadBuilder() {}

    public static GitLabUsersUpdateStatusPayloadBuilder builder() {
        return new GitLabUsersUpdateStatusPayloadBuilder();
    }

    public static GitLabUsersUpdateStatusPayloadBuilder builder(final GitLabUsersUpdateStatusPayload from) {
        return new GitLabUsersUpdateStatusPayloadBuilder()
                .emoji(from.emoji())
                .message(from.message())
                .availability(from.availability())
                .clearStatusAfter(from.clearStatusAfter());
    }

    public GitLabUsersUpdateStatusPayloadBuilder emoji(final String emoji) {
        this.emoji = emoji;
        return this;
    }

    public GitLabUsersUpdateStatusPayloadBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitLabUsersUpdateStatusPayloadBuilder availability(final String availability) {
        this.availability = availability;
        return this;
    }

    public GitLabUsersUpdateStatusPayloadBuilder clearStatusAfter(final GitLabUsersUpdateStatusClearStatusAfter clearStatusAfter) {
        this.clearStatusAfter = clearStatusAfter;
        return this;
    }

    public GitLabUsersUpdateStatusPayload build() {
        return new GitLabUsersUpdateStatusPayload(emoji, message, availability, clearStatusAfter);
    }
}
