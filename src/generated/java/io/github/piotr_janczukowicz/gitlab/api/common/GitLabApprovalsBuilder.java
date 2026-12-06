package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabApprovalsBuilder {

    private GitLabUserBasic user;
    private Instant approvedAt;

    private GitLabApprovalsBuilder() {}

    public static GitLabApprovalsBuilder builder() {
        return new GitLabApprovalsBuilder();
    }

    public static GitLabApprovalsBuilder builder(final GitLabApprovals from) {
        return new GitLabApprovalsBuilder()
                .user(from.user())
                .approvedAt(from.approvedAt());
    }

    public GitLabApprovalsBuilder user(final GitLabUserBasic user) {
        this.user = user;
        return this;
    }

    public GitLabApprovalsBuilder approvedAt(final Instant approvedAt) {
        this.approvedAt = approvedAt;
        return this;
    }

    public GitLabApprovals build() {
        return new GitLabApprovals(user, approvedAt);
    }
}
