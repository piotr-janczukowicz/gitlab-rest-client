package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabNamespaceTransferStatusBuilder {

    private GitLabNamespaceTransferStatusStatus status;
    private Instant scheduledAt;
    private String error;

    private GitLabNamespaceTransferStatusBuilder() {}

    public static GitLabNamespaceTransferStatusBuilder builder() {
        return new GitLabNamespaceTransferStatusBuilder();
    }

    public static GitLabNamespaceTransferStatusBuilder builder(final GitLabNamespaceTransferStatus from) {
        return new GitLabNamespaceTransferStatusBuilder()
                .status(from.status())
                .scheduledAt(from.scheduledAt())
                .error(from.error());
    }

    public GitLabNamespaceTransferStatusBuilder status(final GitLabNamespaceTransferStatusStatus status) {
        this.status = status;
        return this;
    }

    public GitLabNamespaceTransferStatusBuilder scheduledAt(final Instant scheduledAt) {
        this.scheduledAt = scheduledAt;
        return this;
    }

    public GitLabNamespaceTransferStatusBuilder error(final String error) {
        this.error = error;
        return this;
    }

    public GitLabNamespaceTransferStatus build() {
        return new GitLabNamespaceTransferStatus(status, scheduledAt, error);
    }
}
