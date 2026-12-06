package io.github.piotr_janczukowicz.gitlab.api.serviceaccounts;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectServiceAccountsDeleteFilterBuilder {

    private Boolean hardDelete;

    private GitLabProjectServiceAccountsDeleteFilterBuilder() {}

    public static GitLabProjectServiceAccountsDeleteFilterBuilder builder() {
        return new GitLabProjectServiceAccountsDeleteFilterBuilder();
    }

    public static GitLabProjectServiceAccountsDeleteFilterBuilder builder(final GitLabProjectServiceAccountsDeleteFilter from) {
        return new GitLabProjectServiceAccountsDeleteFilterBuilder()
                .hardDelete(from.hardDelete());
    }

    public GitLabProjectServiceAccountsDeleteFilterBuilder hardDelete(final Boolean hardDelete) {
        this.hardDelete = hardDelete;
        return this;
    }

    public GitLabProjectServiceAccountsDeleteFilter build() {
        return new GitLabProjectServiceAccountsDeleteFilter(hardDelete);
    }
}
