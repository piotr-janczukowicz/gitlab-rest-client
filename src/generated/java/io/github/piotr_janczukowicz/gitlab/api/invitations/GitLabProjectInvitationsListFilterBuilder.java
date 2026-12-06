package io.github.piotr_janczukowicz.gitlab.api.invitations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectInvitationsListFilterBuilder {

    private String query;

    private GitLabProjectInvitationsListFilterBuilder() {}

    public static GitLabProjectInvitationsListFilterBuilder builder() {
        return new GitLabProjectInvitationsListFilterBuilder();
    }

    public static GitLabProjectInvitationsListFilterBuilder builder(final GitLabProjectInvitationsListFilter from) {
        return new GitLabProjectInvitationsListFilterBuilder()
                .query(from.query());
    }

    public GitLabProjectInvitationsListFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitLabProjectInvitationsListFilter build() {
        return new GitLabProjectInvitationsListFilter(query);
    }
}
