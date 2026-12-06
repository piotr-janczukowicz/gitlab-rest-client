package io.github.piotr_janczukowicz.gitlab.api.runnercontrollers;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabCiRunnerControllerInstanceLevelScopingBuilder {

    private Instant createdAt;
    private Instant updatedAt;

    private GitLabCiRunnerControllerInstanceLevelScopingBuilder() {}

    public static GitLabCiRunnerControllerInstanceLevelScopingBuilder builder() {
        return new GitLabCiRunnerControllerInstanceLevelScopingBuilder();
    }

    public static GitLabCiRunnerControllerInstanceLevelScopingBuilder builder(final GitLabCiRunnerControllerInstanceLevelScoping from) {
        return new GitLabCiRunnerControllerInstanceLevelScopingBuilder()
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt());
    }

    public GitLabCiRunnerControllerInstanceLevelScopingBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabCiRunnerControllerInstanceLevelScopingBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabCiRunnerControllerInstanceLevelScoping build() {
        return new GitLabCiRunnerControllerInstanceLevelScoping(createdAt, updatedAt);
    }
}
