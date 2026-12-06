package io.github.piotr_janczukowicz.gitlab.api.featureflags;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitLabFeatureFlagsApi {

    private final LazyValue<GitLabInstanceFeatureFlagsApi> instance;
    private final LazyValue<GitLabProjectFeatureFlagsApi> project;

    public GitLabFeatureFlagsApi(final GitLabCaller caller) {
        requireNonNull(caller, "caller");
        this.instance = new LazyValue<>(() -> new GitLabInstanceFeatureFlagsApi(caller));
        this.project = new LazyValue<>(() -> new GitLabProjectFeatureFlagsApi(caller));
    }

    public GitLabInstanceFeatureFlagsApi instance() {
        return instance.get();
    }

    public GitLabProjectFeatureFlagsApi project() {
        return project.get();
    }
}
