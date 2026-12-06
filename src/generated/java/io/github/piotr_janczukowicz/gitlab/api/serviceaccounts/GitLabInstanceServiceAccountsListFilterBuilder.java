package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabInstanceServiceAccountsListFilterBuilder {

    private GitLabInstanceServiceAccountsListOrderBy orderBy;
    private GitLabInstanceServiceAccountsListSort sort;

    private GitLabInstanceServiceAccountsListFilterBuilder() {}

    public static GitLabInstanceServiceAccountsListFilterBuilder builder() {
        return new GitLabInstanceServiceAccountsListFilterBuilder();
    }

    public static GitLabInstanceServiceAccountsListFilterBuilder builder(final GitLabInstanceServiceAccountsListFilter from) {
        return new GitLabInstanceServiceAccountsListFilterBuilder()
                .orderBy(from.orderBy())
                .sort(from.sort());
    }

    public GitLabInstanceServiceAccountsListFilterBuilder orderBy(final GitLabInstanceServiceAccountsListOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabInstanceServiceAccountsListFilterBuilder sort(final GitLabInstanceServiceAccountsListSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabInstanceServiceAccountsListFilter build() {
        return new GitLabInstanceServiceAccountsListFilter(orderBy, sort);
    }
}
