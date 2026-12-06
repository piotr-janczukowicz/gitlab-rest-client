package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabUserStatusBuilder {

    private String emoji;
    private String message;
    private String availability;
    private String messageHtml;
    private Instant clearStatusAt;

    private GitLabUserStatusBuilder() {}

    public static GitLabUserStatusBuilder builder() {
        return new GitLabUserStatusBuilder();
    }

    public static GitLabUserStatusBuilder builder(final GitLabUserStatus from) {
        return new GitLabUserStatusBuilder()
                .emoji(from.emoji())
                .message(from.message())
                .availability(from.availability())
                .messageHtml(from.messageHtml())
                .clearStatusAt(from.clearStatusAt());
    }

    public GitLabUserStatusBuilder emoji(final String emoji) {
        this.emoji = emoji;
        return this;
    }

    public GitLabUserStatusBuilder message(final String message) {
        this.message = message;
        return this;
    }

    public GitLabUserStatusBuilder availability(final String availability) {
        this.availability = availability;
        return this;
    }

    public GitLabUserStatusBuilder messageHtml(final String messageHtml) {
        this.messageHtml = messageHtml;
        return this;
    }

    public GitLabUserStatusBuilder clearStatusAt(final Instant clearStatusAt) {
        this.clearStatusAt = clearStatusAt;
        return this;
    }

    public GitLabUserStatus build() {
        return new GitLabUserStatus(emoji, message, availability, messageHtml, clearStatusAt);
    }
}
