package io.github.piotr_janczukowicz.gitlab.api.resourcelabelevents;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitLabResourceLabelEventsApi {

    private final LazyValue<GitLabGroupResourceLabelEventsApi> group;
    private final LazyValue<GitLabProjectResourceLabelEventsApi> project;

    public GitLabResourceLabelEventsApi(final GitLabCaller caller) {
        requireNonNull(caller, "caller");
        this.group = new LazyValue<>(() -> new GitLabGroupResourceLabelEventsApi(caller));
        this.project = new LazyValue<>(() -> new GitLabProjectResourceLabelEventsApi(caller));
    }

    public GitLabGroupResourceLabelEventsApi group() {
        return group.get();
    }

    public GitLabProjectResourceLabelEventsApi project() {
        return project.get();
    }
}
