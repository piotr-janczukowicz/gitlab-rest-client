package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabUsersListMembershipsFilterBuilder {

    private GitLabUsersListMembershipsType type;

    private GitLabUsersListMembershipsFilterBuilder() {}

    public static GitLabUsersListMembershipsFilterBuilder builder() {
        return new GitLabUsersListMembershipsFilterBuilder();
    }

    public static GitLabUsersListMembershipsFilterBuilder builder(final GitLabUsersListMembershipsFilter from) {
        return new GitLabUsersListMembershipsFilterBuilder()
                .type(from.type());
    }

    public GitLabUsersListMembershipsFilterBuilder type(final GitLabUsersListMembershipsType type) {
        this.type = type;
        return this;
    }

    public GitLabUsersListMembershipsFilter build() {
        return new GitLabUsersListMembershipsFilter(type);
    }
}
