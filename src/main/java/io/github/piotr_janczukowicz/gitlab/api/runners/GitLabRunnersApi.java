package io.github.piotr_janczukowicz.gitlab.api.runners;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitLabRunnersApi {

    private final LazyValue<GitLabInstanceRunnersApi> instance;
    private final LazyValue<GitLabProjectRunnersApi> project;

    public GitLabRunnersApi(final GitLabCaller caller) {
        requireNonNull(caller, "caller");
        this.instance = new LazyValue<>(() -> new GitLabInstanceRunnersApi(caller));
        this.project = new LazyValue<>(() -> new GitLabProjectRunnersApi(caller));
    }

    public GitLabInstanceRunnersApi instance() {
        return instance.get();
    }

    public GitLabProjectRunnersApi project() {
        return project.get();
    }
}
