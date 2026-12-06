package io.github.piotr_janczukowicz.gitlab.api.deploykeys;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitLabDeployKeysApi {

    private final LazyValue<GitLabInstanceDeployKeysApi> instance;
    private final LazyValue<GitLabProjectDeployKeysApi> project;

    public GitLabDeployKeysApi(final GitLabCaller caller) {
        requireNonNull(caller, "caller");
        this.instance = new LazyValue<>(() -> new GitLabInstanceDeployKeysApi(caller));
        this.project = new LazyValue<>(() -> new GitLabProjectDeployKeysApi(caller));
    }

    public GitLabInstanceDeployKeysApi instance() {
        return instance.get();
    }

    public GitLabProjectDeployKeysApi project() {
        return project.get();
    }
}
