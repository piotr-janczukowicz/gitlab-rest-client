package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectServiceAccountsListFilterBuilder {

    private GitLabProjectServiceAccountsListOrderBy orderBy;
    private GitLabProjectServiceAccountsListSort sort;

    private GitLabProjectServiceAccountsListFilterBuilder() {}

    public static GitLabProjectServiceAccountsListFilterBuilder builder() {
        return new GitLabProjectServiceAccountsListFilterBuilder();
    }

    public static GitLabProjectServiceAccountsListFilterBuilder builder(final GitLabProjectServiceAccountsListFilter from) {
        return new GitLabProjectServiceAccountsListFilterBuilder()
                .orderBy(from.orderBy())
                .sort(from.sort());
    }

    public GitLabProjectServiceAccountsListFilterBuilder orderBy(final GitLabProjectServiceAccountsListOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabProjectServiceAccountsListFilterBuilder sort(final GitLabProjectServiceAccountsListSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectServiceAccountsListFilter build() {
        return new GitLabProjectServiceAccountsListFilter(orderBy, sort);
    }
}
