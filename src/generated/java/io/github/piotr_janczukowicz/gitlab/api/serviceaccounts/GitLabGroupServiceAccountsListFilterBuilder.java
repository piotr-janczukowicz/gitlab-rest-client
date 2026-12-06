package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupServiceAccountsListFilterBuilder {

    private GitLabGroupServiceAccountsListOrderBy orderBy;
    private GitLabGroupServiceAccountsListSort sort;

    private GitLabGroupServiceAccountsListFilterBuilder() {}

    public static GitLabGroupServiceAccountsListFilterBuilder builder() {
        return new GitLabGroupServiceAccountsListFilterBuilder();
    }

    public static GitLabGroupServiceAccountsListFilterBuilder builder(final GitLabGroupServiceAccountsListFilter from) {
        return new GitLabGroupServiceAccountsListFilterBuilder()
                .orderBy(from.orderBy())
                .sort(from.sort());
    }

    public GitLabGroupServiceAccountsListFilterBuilder orderBy(final GitLabGroupServiceAccountsListOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabGroupServiceAccountsListFilterBuilder sort(final GitLabGroupServiceAccountsListSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupServiceAccountsListFilter build() {
        return new GitLabGroupServiceAccountsListFilter(orderBy, sort);
    }
}
