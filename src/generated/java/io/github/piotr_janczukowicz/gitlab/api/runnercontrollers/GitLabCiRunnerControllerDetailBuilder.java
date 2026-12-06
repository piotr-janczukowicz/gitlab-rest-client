package io.github.piotr_janczukowicz.gitlab.api.runnercontrollers;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabCiRunnerControllerDetailBuilder {

    private Long id;
    private String description;
    private String state;
    private Instant createdAt;
    private Instant updatedAt;
    private Boolean connected;

    private GitLabCiRunnerControllerDetailBuilder() {}

    public static GitLabCiRunnerControllerDetailBuilder builder() {
        return new GitLabCiRunnerControllerDetailBuilder();
    }

    public static GitLabCiRunnerControllerDetailBuilder builder(final GitLabCiRunnerControllerDetail from) {
        return new GitLabCiRunnerControllerDetailBuilder()
                .id(from.id())
                .description(from.description())
                .state(from.state())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .connected(from.connected());
    }

    public GitLabCiRunnerControllerDetailBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabCiRunnerControllerDetailBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabCiRunnerControllerDetailBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabCiRunnerControllerDetailBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabCiRunnerControllerDetailBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabCiRunnerControllerDetailBuilder connected(final Boolean connected) {
        this.connected = connected;
        return this;
    }

    public GitLabCiRunnerControllerDetail build() {
        return new GitLabCiRunnerControllerDetail(id, description, state, createdAt, updatedAt, connected);
    }
}
