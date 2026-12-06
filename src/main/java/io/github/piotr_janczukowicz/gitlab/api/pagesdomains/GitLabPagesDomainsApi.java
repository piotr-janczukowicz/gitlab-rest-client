package io.github.piotr_janczukowicz.gitlab.api.pagesdomains;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitLabPagesDomainsApi {

    private final LazyValue<GitLabInstancePagesDomainsApi> instance;
    private final LazyValue<GitLabProjectPagesDomainsApi> project;

    public GitLabPagesDomainsApi(final GitLabCaller caller) {
        requireNonNull(caller, "caller");
        this.instance = new LazyValue<>(() -> new GitLabInstancePagesDomainsApi(caller));
        this.project = new LazyValue<>(() -> new GitLabProjectPagesDomainsApi(caller));
    }

    public GitLabInstancePagesDomainsApi instance() {
        return instance.get();
    }

    public GitLabProjectPagesDomainsApi project() {
        return project.get();
    }
}
