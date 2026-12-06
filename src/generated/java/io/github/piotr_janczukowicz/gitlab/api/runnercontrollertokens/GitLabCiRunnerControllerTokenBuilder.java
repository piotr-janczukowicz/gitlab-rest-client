package io.github.piotr_janczukowicz.gitlab.api.runnercontrollertokens;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabCiRunnerControllerTokenBuilder {

    private Long id;
    private Long runnerControllerId;
    private String description;
    private Instant lastUsedAt;
    private Instant createdAt;
    private Instant updatedAt;

    private GitLabCiRunnerControllerTokenBuilder() {}

    public static GitLabCiRunnerControllerTokenBuilder builder() {
        return new GitLabCiRunnerControllerTokenBuilder();
    }

    public static GitLabCiRunnerControllerTokenBuilder builder(final GitLabCiRunnerControllerToken from) {
        return new GitLabCiRunnerControllerTokenBuilder()
                .id(from.id())
                .runnerControllerId(from.runnerControllerId())
                .description(from.description())
                .lastUsedAt(from.lastUsedAt())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitLabCiRunnerControllerTokenBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabCiRunnerControllerTokenBuilder runnerControllerId(final Long runnerControllerId) {
        this.runnerControllerId = runnerControllerId;
        return this;
    }

    public GitLabCiRunnerControllerTokenBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabCiRunnerControllerTokenBuilder lastUsedAt(final Instant lastUsedAt) {
        this.lastUsedAt = lastUsedAt;
        return this;
    }

    public GitLabCiRunnerControllerTokenBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabCiRunnerControllerTokenBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabCiRunnerControllerToken build() {
        return new GitLabCiRunnerControllerToken(id, runnerControllerId, description, lastUsedAt, createdAt, updatedAt);
    }
}
