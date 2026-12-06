package io.github.piotr_janczukowicz.gitlab.api.discussions;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitLabDiscussionsApi {

    private final LazyValue<GitLabGroupDiscussionsApi> group;
    private final LazyValue<GitLabProjectDiscussionsApi> project;

    public GitLabDiscussionsApi(final GitLabCaller caller) {
        requireNonNull(caller, "caller");
        this.group = new LazyValue<>(() -> new GitLabGroupDiscussionsApi(caller));
        this.project = new LazyValue<>(() -> new GitLabProjectDiscussionsApi(caller));
    }

    public GitLabGroupDiscussionsApi group() {
        return group.get();
    }

    public GitLabProjectDiscussionsApi project() {
        return project.get();
    }
}
