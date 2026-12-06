package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabUserSupportPinBuilder {

    private String pin;
    private Instant expiresAt;

    private GitLabUserSupportPinBuilder() {}

    public static GitLabUserSupportPinBuilder builder() {
        return new GitLabUserSupportPinBuilder();
    }

    public static GitLabUserSupportPinBuilder builder(final GitLabUserSupportPin from) {
        return new GitLabUserSupportPinBuilder()
                .pin(from.pin())
                .expiresAt(from.expiresAt());
    }

    public GitLabUserSupportPinBuilder pin(final String pin) {
        this.pin = pin;
        return this;
    }

    public GitLabUserSupportPinBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabUserSupportPin build() {
        return new GitLabUserSupportPin(pin, expiresAt);
    }
}
