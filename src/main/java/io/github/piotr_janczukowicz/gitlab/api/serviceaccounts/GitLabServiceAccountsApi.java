package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitLabServiceAccountsApi {

    private final LazyValue<GitLabInstanceServiceAccountsApi> instance;
    private final LazyValue<GitLabGroupServiceAccountsApi> group;
    private final LazyValue<GitLabProjectServiceAccountsApi> project;

    public GitLabServiceAccountsApi(final GitLabCaller caller) {
        requireNonNull(caller, "caller");
        this.instance = new LazyValue<>(() -> new GitLabInstanceServiceAccountsApi(caller));
        this.group = new LazyValue<>(() -> new GitLabGroupServiceAccountsApi(caller));
        this.project = new LazyValue<>(() -> new GitLabProjectServiceAccountsApi(caller));
    }

    public GitLabInstanceServiceAccountsApi instance() {
        return instance.get();
    }

    public GitLabGroupServiceAccountsApi group() {
        return group.get();
    }

    public GitLabProjectServiceAccountsApi project() {
        return project.get();
    }
}
