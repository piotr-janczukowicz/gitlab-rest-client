package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabCiRunnerControllerBuilder {

    private Long id;
    private String description;
    private String state;
    private Instant createdAt;
    private Instant updatedAt;

    private GitLabCiRunnerControllerBuilder() {}

    public static GitLabCiRunnerControllerBuilder builder() {
        return new GitLabCiRunnerControllerBuilder();
    }

    public static GitLabCiRunnerControllerBuilder builder(final GitLabCiRunnerController from) {
        return new GitLabCiRunnerControllerBuilder()
                .id(from.id())
                .description(from.description())
                .state(from.state())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitLabCiRunnerControllerBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabCiRunnerControllerBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabCiRunnerControllerBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabCiRunnerControllerBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabCiRunnerControllerBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabCiRunnerController build() {
        return new GitLabCiRunnerController(id, description, state, createdAt, updatedAt);
    }
}
