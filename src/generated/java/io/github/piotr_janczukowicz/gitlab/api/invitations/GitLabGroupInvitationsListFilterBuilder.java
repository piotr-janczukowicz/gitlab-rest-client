package io.github.piotr_janczukowicz.gitlab.api.invitations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupInvitationsListFilterBuilder {

    private String query;

    private GitLabGroupInvitationsListFilterBuilder() {}

    public static GitLabGroupInvitationsListFilterBuilder builder() {
        return new GitLabGroupInvitationsListFilterBuilder();
    }

    public static GitLabGroupInvitationsListFilterBuilder builder(final GitLabGroupInvitationsListFilter from) {
        return new GitLabGroupInvitationsListFilterBuilder()
                .query(from.query());
    }

    public GitLabGroupInvitationsListFilterBuilder query(final String query) {
        this.query = query;
        return this;
    }

    public GitLabGroupInvitationsListFilter build() {
        return new GitLabGroupInvitationsListFilter(query);
    }
}
