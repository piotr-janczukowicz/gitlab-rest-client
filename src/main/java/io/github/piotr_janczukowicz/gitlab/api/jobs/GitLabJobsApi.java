package io.github.piotr_janczukowicz.gitlab.api.jobs;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitLabJobsApi {

    private final LazyValue<GitLabInstanceJobsApi> instance;
    private final LazyValue<GitLabProjectJobsApi> project;

    public GitLabJobsApi(final GitLabCaller caller) {
        requireNonNull(caller, "caller");
        this.instance = new LazyValue<>(() -> new GitLabInstanceJobsApi(caller));
        this.project = new LazyValue<>(() -> new GitLabProjectJobsApi(caller));
    }

    public GitLabInstanceJobsApi instance() {
        return instance.get();
    }

    public GitLabProjectJobsApi project() {
        return project.get();
    }
}
