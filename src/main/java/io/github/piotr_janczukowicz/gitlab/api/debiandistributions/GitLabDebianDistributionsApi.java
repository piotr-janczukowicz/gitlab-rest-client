package io.github.piotr_janczukowicz.gitlab.api.debiandistributions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitLabDebianDistributionsApi {

    private final LazyValue<GitLabGroupDebianDistributionsApi> group;
    private final LazyValue<GitLabProjectDebianDistributionsApi> project;

    public GitLabDebianDistributionsApi(final GitLabCaller caller) {
        requireNonNull(caller, "caller");
        this.group = new LazyValue<>(() -> new GitLabGroupDebianDistributionsApi(caller));
        this.project = new LazyValue<>(() -> new GitLabProjectDebianDistributionsApi(caller));
    }

    public GitLabGroupDebianDistributionsApi group() {
        return group.get();
    }

    public GitLabProjectDebianDistributionsApi project() {
        return project.get();
    }
}
