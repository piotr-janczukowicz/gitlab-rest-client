package io.github.piotr_janczukowicz.gitlab.api.projects;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitLabProjectsApi {

    private final LazyValue<GitLabInstanceProjectsApi> instance;
    private final LazyValue<GitLabProjectApi> project;

    public GitLabProjectsApi(final GitLabCaller caller) {
        requireNonNull(caller, "caller");
        this.instance = new LazyValue<>(() -> new GitLabInstanceProjectsApi(caller));
        this.project = new LazyValue<>(() -> new GitLabProjectApi(caller));
    }

    public GitLabInstanceProjectsApi instance() {
        return instance.get();
    }

    public GitLabProjectApi project() {
        return project.get();
    }
}
