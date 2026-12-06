package io.github.piotr_janczukowicz.gitlab.api.organizations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabOrganizationsListUsersFilterBuilder {

    private String cursor;
    private GitLabOrganizationsListUsersOrderBy orderBy;
    private GitLabOrganizationsListUsersSort sort;

    private GitLabOrganizationsListUsersFilterBuilder() {}

    public static GitLabOrganizationsListUsersFilterBuilder builder() {
        return new GitLabOrganizationsListUsersFilterBuilder();
    }

    public static GitLabOrganizationsListUsersFilterBuilder builder(final GitLabOrganizationsListUsersFilter from) {
        return new GitLabOrganizationsListUsersFilterBuilder()
                .cursor(from.cursor())
                .orderBy(from.orderBy())
                .sort(from.sort());
    }

    public GitLabOrganizationsListUsersFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabOrganizationsListUsersFilterBuilder orderBy(final GitLabOrganizationsListUsersOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabOrganizationsListUsersFilterBuilder sort(final GitLabOrganizationsListUsersSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabOrganizationsListUsersFilter build() {
        return new GitLabOrganizationsListUsersFilter(cursor, orderBy, sort);
    }
}
