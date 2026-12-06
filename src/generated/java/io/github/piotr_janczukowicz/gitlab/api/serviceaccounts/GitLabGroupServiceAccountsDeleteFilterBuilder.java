package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupServiceAccountsDeleteFilterBuilder {

    private Boolean hardDelete;

    private GitLabGroupServiceAccountsDeleteFilterBuilder() {}

    public static GitLabGroupServiceAccountsDeleteFilterBuilder builder() {
        return new GitLabGroupServiceAccountsDeleteFilterBuilder();
    }

    public static GitLabGroupServiceAccountsDeleteFilterBuilder builder(final GitLabGroupServiceAccountsDeleteFilter from) {
        return new GitLabGroupServiceAccountsDeleteFilterBuilder()
                .hardDelete(from.hardDelete());
    }

    public GitLabGroupServiceAccountsDeleteFilterBuilder hardDelete(final Boolean hardDelete) {
        this.hardDelete = hardDelete;
        return this;
    }

    public GitLabGroupServiceAccountsDeleteFilter build() {
        return new GitLabGroupServiceAccountsDeleteFilter(hardDelete);
    }
}
