package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitLabWorkItemsApi {

    private final LazyValue<GitLabInstanceWorkItemsApi> instance;
    private final LazyValue<GitLabGroupWorkItemsApi> group;
    private final LazyValue<GitLabProjectWorkItemsApi> project;

    public GitLabWorkItemsApi(final GitLabCaller caller) {
        requireNonNull(caller, "caller");
        this.instance = new LazyValue<>(() -> new GitLabInstanceWorkItemsApi(caller));
        this.group = new LazyValue<>(() -> new GitLabGroupWorkItemsApi(caller));
        this.project = new LazyValue<>(() -> new GitLabProjectWorkItemsApi(caller));
    }

    public GitLabInstanceWorkItemsApi instance() {
        return instance.get();
    }

    public GitLabGroupWorkItemsApi group() {
        return group.get();
    }

    public GitLabProjectWorkItemsApi project() {
        return project.get();
    }
}
