package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabCiRuntimeEnvironmentKeyBuilder {

    private String runtimeEnvironmentKey;

    private GitLabCiRuntimeEnvironmentKeyBuilder() {}

    public static GitLabCiRuntimeEnvironmentKeyBuilder builder() {
        return new GitLabCiRuntimeEnvironmentKeyBuilder();
    }

    public static GitLabCiRuntimeEnvironmentKeyBuilder builder(final GitLabCiRuntimeEnvironmentKey from) {
        return new GitLabCiRuntimeEnvironmentKeyBuilder()
                .runtimeEnvironmentKey(from.runtimeEnvironmentKey());
    }

    public GitLabCiRuntimeEnvironmentKeyBuilder runtimeEnvironmentKey(final String runtimeEnvironmentKey) {
        this.runtimeEnvironmentKey = runtimeEnvironmentKey;
        return this;
    }

    public GitLabCiRuntimeEnvironmentKey build() {
        return new GitLabCiRuntimeEnvironmentKey(runtimeEnvironmentKey);
    }
}
