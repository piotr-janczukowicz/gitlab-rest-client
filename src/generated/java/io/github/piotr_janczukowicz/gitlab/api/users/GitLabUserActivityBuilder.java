package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.LocalDate;

@Generated
public final class GitLabUserActivityBuilder {

    private String username;
    private LocalDate lastActivityOn;
    private LocalDate lastActivityAt;

    private GitLabUserActivityBuilder() {}

    public static GitLabUserActivityBuilder builder() {
        return new GitLabUserActivityBuilder();
    }

    public static GitLabUserActivityBuilder builder(final GitLabUserActivity from) {
        return new GitLabUserActivityBuilder()
                .username(from.username())
                .lastActivityOn(from.lastActivityOn())
                .lastActivityAt(from.lastActivityAt());
    }

    public GitLabUserActivityBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabUserActivityBuilder lastActivityOn(final LocalDate lastActivityOn) {
        this.lastActivityOn = lastActivityOn;
        return this;
    }

    public GitLabUserActivityBuilder lastActivityAt(final LocalDate lastActivityAt) {
        this.lastActivityAt = lastActivityAt;
        return this;
    }

    public GitLabUserActivity build() {
        return new GitLabUserActivity(username, lastActivityOn, lastActivityAt);
    }
}
