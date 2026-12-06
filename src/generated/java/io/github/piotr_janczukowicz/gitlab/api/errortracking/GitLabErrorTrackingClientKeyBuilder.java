package io.github.piotr_janczukowicz.gitlab.api.errortracking;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabErrorTrackingClientKeyBuilder {

    private Long id;
    private Boolean active;
    private String publicKey;
    private String sentryDsn;

    private GitLabErrorTrackingClientKeyBuilder() {}

    public static GitLabErrorTrackingClientKeyBuilder builder() {
        return new GitLabErrorTrackingClientKeyBuilder();
    }

    public static GitLabErrorTrackingClientKeyBuilder builder(final GitLabErrorTrackingClientKey from) {
        return new GitLabErrorTrackingClientKeyBuilder()
                .id(from.id())
                .active(from.active())
                .publicKey(from.publicKey())
                .sentryDsn(from.sentryDsn());
    }

    public GitLabErrorTrackingClientKeyBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabErrorTrackingClientKeyBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabErrorTrackingClientKeyBuilder publicKey(final String publicKey) {
        this.publicKey = publicKey;
        return this;
    }

    public GitLabErrorTrackingClientKeyBuilder sentryDsn(final String sentryDsn) {
        this.sentryDsn = sentryDsn;
        return this;
    }

    public GitLabErrorTrackingClientKey build() {
        return new GitLabErrorTrackingClientKey(id, active, publicKey, sentryDsn);
    }
}
