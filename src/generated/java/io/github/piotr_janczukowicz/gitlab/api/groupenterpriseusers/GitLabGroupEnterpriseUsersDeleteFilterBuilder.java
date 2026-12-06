package io.github.piotr_janczukowicz.gitlab.api.groupenterpriseusers;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupEnterpriseUsersDeleteFilterBuilder {

    private Boolean hardDelete;

    private GitLabGroupEnterpriseUsersDeleteFilterBuilder() {}

    public static GitLabGroupEnterpriseUsersDeleteFilterBuilder builder() {
        return new GitLabGroupEnterpriseUsersDeleteFilterBuilder();
    }

    public static GitLabGroupEnterpriseUsersDeleteFilterBuilder builder(final GitLabGroupEnterpriseUsersDeleteFilter from) {
        return new GitLabGroupEnterpriseUsersDeleteFilterBuilder()
                .hardDelete(from.hardDelete());
    }

    public GitLabGroupEnterpriseUsersDeleteFilterBuilder hardDelete(final Boolean hardDelete) {
        this.hardDelete = hardDelete;
        return this;
    }

    public GitLabGroupEnterpriseUsersDeleteFilter build() {
        return new GitLabGroupEnterpriseUsersDeleteFilter(hardDelete);
    }
}
