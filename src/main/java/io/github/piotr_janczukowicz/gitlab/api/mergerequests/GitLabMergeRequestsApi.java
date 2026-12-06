package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitLabMergeRequestsApi {

    private final LazyValue<GitLabInstanceMergeRequestsApi> instance;
    private final LazyValue<GitLabGroupMergeRequestsApi> group;
    private final LazyValue<GitLabProjectMergeRequestsApi> project;

    public GitLabMergeRequestsApi(final GitLabCaller caller) {
        requireNonNull(caller, "caller");
        this.instance = new LazyValue<>(() -> new GitLabInstanceMergeRequestsApi(caller));
        this.group = new LazyValue<>(() -> new GitLabGroupMergeRequestsApi(caller));
        this.project = new LazyValue<>(() -> new GitLabProjectMergeRequestsApi(caller));
    }

    public GitLabInstanceMergeRequestsApi instance() {
        return instance.get();
    }

    public GitLabGroupMergeRequestsApi group() {
        return group.get();
    }

    public GitLabProjectMergeRequestsApi project() {
        return project.get();
    }
}
