package io.github.piotr_janczukowicz.gitlab.api.deploytokens;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitLabDeployTokensApi {

    private final LazyValue<GitLabInstanceDeployTokensApi> instance;
    private final LazyValue<GitLabGroupDeployTokensApi> group;
    private final LazyValue<GitLabProjectDeployTokensApi> project;

    public GitLabDeployTokensApi(final GitLabCaller caller) {
        requireNonNull(caller, "caller");
        this.instance = new LazyValue<>(() -> new GitLabInstanceDeployTokensApi(caller));
        this.group = new LazyValue<>(() -> new GitLabGroupDeployTokensApi(caller));
        this.project = new LazyValue<>(() -> new GitLabProjectDeployTokensApi(caller));
    }

    public GitLabInstanceDeployTokensApi instance() {
        return instance.get();
    }

    public GitLabGroupDeployTokensApi group() {
        return group.get();
    }

    public GitLabProjectDeployTokensApi project() {
        return project.get();
    }
}
