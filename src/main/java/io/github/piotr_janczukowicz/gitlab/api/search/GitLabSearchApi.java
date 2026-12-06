package io.github.piotr_janczukowicz.gitlab.api.search;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitLabSearchApi {

    private final LazyValue<GitLabInstanceSearchApi> instance;
    private final LazyValue<GitLabGroupSearchApi> group;
    private final LazyValue<GitLabProjectSearchApi> project;

    public GitLabSearchApi(final GitLabCaller caller) {
        requireNonNull(caller, "caller");
        this.instance = new LazyValue<>(() -> new GitLabInstanceSearchApi(caller));
        this.group = new LazyValue<>(() -> new GitLabGroupSearchApi(caller));
        this.project = new LazyValue<>(() -> new GitLabProjectSearchApi(caller));
    }

    public GitLabInstanceSearchApi instance() {
        return instance.get();
    }

    public GitLabGroupSearchApi group() {
        return group.get();
    }

    public GitLabProjectSearchApi project() {
        return project.get();
    }
}
