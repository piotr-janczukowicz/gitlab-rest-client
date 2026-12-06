package io.github.piotr_janczukowicz.gitlab.api.issues;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitLabIssuesApi {

    private final LazyValue<GitLabInstanceIssuesApi> instance;
    private final LazyValue<GitLabGroupIssuesApi> group;
    private final LazyValue<GitLabProjectIssuesApi> project;

    public GitLabIssuesApi(final GitLabCaller caller) {
        requireNonNull(caller, "caller");
        this.instance = new LazyValue<>(() -> new GitLabInstanceIssuesApi(caller));
        this.group = new LazyValue<>(() -> new GitLabGroupIssuesApi(caller));
        this.project = new LazyValue<>(() -> new GitLabProjectIssuesApi(caller));
    }

    public GitLabInstanceIssuesApi instance() {
        return instance.get();
    }

    public GitLabGroupIssuesApi group() {
        return group.get();
    }

    public GitLabProjectIssuesApi project() {
        return project.get();
    }
}
