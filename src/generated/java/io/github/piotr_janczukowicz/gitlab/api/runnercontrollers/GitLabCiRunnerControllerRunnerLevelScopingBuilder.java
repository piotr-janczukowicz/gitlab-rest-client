package io.github.piotr_janczukowicz.gitlab.api.runnercontrollers;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabCiRunnerControllerRunnerLevelScopingBuilder {

    private Long runnerId;
    private Instant createdAt;
    private Instant updatedAt;

    private GitLabCiRunnerControllerRunnerLevelScopingBuilder() {}

    public static GitLabCiRunnerControllerRunnerLevelScopingBuilder builder() {
        return new GitLabCiRunnerControllerRunnerLevelScopingBuilder();
    }

    public static GitLabCiRunnerControllerRunnerLevelScopingBuilder builder(final GitLabCiRunnerControllerRunnerLevelScoping from) {
        return new GitLabCiRunnerControllerRunnerLevelScopingBuilder()
                .runnerId(from.runnerId())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitLabCiRunnerControllerRunnerLevelScopingBuilder runnerId(final Long runnerId) {
        this.runnerId = runnerId;
        return this;
    }

    public GitLabCiRunnerControllerRunnerLevelScopingBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabCiRunnerControllerRunnerLevelScopingBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabCiRunnerControllerRunnerLevelScoping build() {
        return new GitLabCiRunnerControllerRunnerLevelScoping(runnerId, createdAt, updatedAt);
    }
}
