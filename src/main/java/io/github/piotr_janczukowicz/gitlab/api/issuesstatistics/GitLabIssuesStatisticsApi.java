package io.github.piotr_janczukowicz.gitlab.api.issuesstatistics;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitLabIssuesStatisticsApi {

    private final LazyValue<GitLabGroupIssuesStatisticsApi> group;
    private final LazyValue<GitLabProjectIssuesStatisticsApi> project;

    public GitLabIssuesStatisticsApi(final GitLabCaller caller) {
        requireNonNull(caller, "caller");
        this.group = new LazyValue<>(() -> new GitLabGroupIssuesStatisticsApi(caller));
        this.project = new LazyValue<>(() -> new GitLabProjectIssuesStatisticsApi(caller));
    }

    public GitLabGroupIssuesStatisticsApi group() {
        return group.get();
    }

    public GitLabProjectIssuesStatisticsApi project() {
        return project.get();
    }
}
