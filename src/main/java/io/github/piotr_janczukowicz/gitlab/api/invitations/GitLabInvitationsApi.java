package io.github.piotr_janczukowicz.gitlab.api.invitations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import io.github.piotr_janczukowicz.gitlab.client.GitLabCaller;
import io.github.piotr_janczukowicz.util.LazyValue;

public final class GitLabInvitationsApi {

    private final LazyValue<GitLabGroupInvitationsApi> group;
    private final LazyValue<GitLabProjectInvitationsApi> project;

    public GitLabInvitationsApi(final GitLabCaller caller) {
        requireNonNull(caller, "caller");
        this.group = new LazyValue<>(() -> new GitLabGroupInvitationsApi(caller));
        this.project = new LazyValue<>(() -> new GitLabProjectInvitationsApi(caller));
    }

    public GitLabGroupInvitationsApi group() {
        return group.get();
    }

    public GitLabProjectInvitationsApi project() {
        return project.get();
    }
}
