package io.github.piotr_janczukowicz.gitlab.api.customattributes;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitLabCustomAttributesApi {

    private final LazyValue<GitLabInstanceCustomAttributesApi> instance;
    private final LazyValue<GitLabGroupCustomAttributesApi> group;
    private final LazyValue<GitLabProjectCustomAttributesApi> project;

    public GitLabCustomAttributesApi(final GitLabCaller caller) {
        requireNonNull(caller, "caller");
        this.instance = new LazyValue<>(() -> new GitLabInstanceCustomAttributesApi(caller));
        this.group = new LazyValue<>(() -> new GitLabGroupCustomAttributesApi(caller));
        this.project = new LazyValue<>(() -> new GitLabProjectCustomAttributesApi(caller));
    }

    public GitLabInstanceCustomAttributesApi instance() {
        return instance.get();
    }

    public GitLabGroupCustomAttributesApi group() {
        return group.get();
    }

    public GitLabProjectCustomAttributesApi project() {
        return project.get();
    }
}
