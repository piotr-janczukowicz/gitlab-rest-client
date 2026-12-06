package io.github.piotr_janczukowicz.gitlab.api.runnercontrollertokens;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabCiRunnerControllerTokenWithTokenBuilder {

    private Long id;
    private Long runnerControllerId;
    private String description;
    private Instant lastUsedAt;
    private Instant createdAt;
    private Instant updatedAt;
    private String token;

    private GitLabCiRunnerControllerTokenWithTokenBuilder() {}

    public static GitLabCiRunnerControllerTokenWithTokenBuilder builder() {
        return new GitLabCiRunnerControllerTokenWithTokenBuilder();
    }

    public static GitLabCiRunnerControllerTokenWithTokenBuilder builder(final GitLabCiRunnerControllerTokenWithToken from) {
        return new GitLabCiRunnerControllerTokenWithTokenBuilder()
                .id(from.id())
                .runnerControllerId(from.runnerControllerId())
                .description(from.description())
                .lastUsedAt(from.lastUsedAt())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .token(from.token());
    }

    public GitLabCiRunnerControllerTokenWithTokenBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabCiRunnerControllerTokenWithTokenBuilder runnerControllerId(final Long runnerControllerId) {
        this.runnerControllerId = runnerControllerId;
        return this;
    }

    public GitLabCiRunnerControllerTokenWithTokenBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabCiRunnerControllerTokenWithTokenBuilder lastUsedAt(final Instant lastUsedAt) {
        this.lastUsedAt = lastUsedAt;
        return this;
    }

    public GitLabCiRunnerControllerTokenWithTokenBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabCiRunnerControllerTokenWithTokenBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabCiRunnerControllerTokenWithTokenBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabCiRunnerControllerTokenWithToken build() {
        return new GitLabCiRunnerControllerTokenWithToken(id, runnerControllerId, description, lastUsedAt, createdAt, updatedAt, token);
    }
}
