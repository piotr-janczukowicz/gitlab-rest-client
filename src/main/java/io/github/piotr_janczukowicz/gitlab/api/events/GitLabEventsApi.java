package io.github.piotr_janczukowicz.gitlab.api.events;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitLabEventsApi {

    private final LazyValue<GitLabInstanceEventsApi> instance;
    private final LazyValue<GitLabProjectEventsApi> project;

    public GitLabEventsApi(final GitLabCaller caller) {
        requireNonNull(caller, "caller");
        this.instance = new LazyValue<>(() -> new GitLabInstanceEventsApi(caller));
        this.project = new LazyValue<>(() -> new GitLabProjectEventsApi(caller));
    }

    public GitLabInstanceEventsApi instance() {
        return instance.get();
    }

    public GitLabProjectEventsApi project() {
        return project.get();
    }
}
