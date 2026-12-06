package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabEmailBuilder {

    private Long id;
    private String email;
    private Instant confirmedAt;

    private GitLabEmailBuilder() {}

    public static GitLabEmailBuilder builder() {
        return new GitLabEmailBuilder();
    }

    public static GitLabEmailBuilder builder(final GitLabEmail from) {
        return new GitLabEmailBuilder()
                .id(from.id())
                .email(from.email())
                .confirmedAt(from.confirmedAt());
    }

    public GitLabEmailBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabEmailBuilder email(final String email) {
        this.email = email;
        return this;
    }

    public GitLabEmailBuilder confirmedAt(final Instant confirmedAt) {
        this.confirmedAt = confirmedAt;
        return this;
    }

    public GitLabEmail build() {
        return new GitLabEmail(id, email, confirmedAt);
    }
}
