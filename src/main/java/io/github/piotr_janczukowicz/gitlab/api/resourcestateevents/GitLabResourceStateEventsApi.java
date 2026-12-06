package io.github.piotr_janczukowicz.gitlab.api.resourcestateevents;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitLabResourceStateEventsApi {

    private final LazyValue<GitLabGroupResourceStateEventsApi> group;
    private final LazyValue<GitLabProjectResourceStateEventsApi> project;

    public GitLabResourceStateEventsApi(final GitLabCaller caller) {
        requireNonNull(caller, "caller");
        this.group = new LazyValue<>(() -> new GitLabGroupResourceStateEventsApi(caller));
        this.project = new LazyValue<>(() -> new GitLabProjectResourceStateEventsApi(caller));
    }

    public GitLabGroupResourceStateEventsApi group() {
        return group.get();
    }

    public GitLabProjectResourceStateEventsApi project() {
        return project.get();
    }
}
