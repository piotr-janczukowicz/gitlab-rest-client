package io.github.piotr_janczukowicz.gitlab.api.notes;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitLabNotesApi {

    private final LazyValue<GitLabGroupNotesApi> group;
    private final LazyValue<GitLabProjectNotesApi> project;

    public GitLabNotesApi(final GitLabCaller caller) {
        requireNonNull(caller, "caller");
        this.group = new LazyValue<>(() -> new GitLabGroupNotesApi(caller));
        this.project = new LazyValue<>(() -> new GitLabProjectNotesApi(caller));
    }

    public GitLabGroupNotesApi group() {
        return group.get();
    }

    public GitLabProjectNotesApi project() {
        return project.get();
    }
}
