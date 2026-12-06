package io.github.piotr_janczukowicz.gitlab.api.members;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitLabMembersApi {

    private final LazyValue<GitLabGroupMembersApi> group;
    private final LazyValue<GitLabProjectMembersApi> project;

    public GitLabMembersApi(final GitLabCaller caller) {
        requireNonNull(caller, "caller");
        this.group = new LazyValue<>(() -> new GitLabGroupMembersApi(caller));
        this.project = new LazyValue<>(() -> new GitLabProjectMembersApi(caller));
    }

    public GitLabGroupMembersApi group() {
        return group.get();
    }

    public GitLabProjectMembersApi project() {
        return project.get();
    }
}
