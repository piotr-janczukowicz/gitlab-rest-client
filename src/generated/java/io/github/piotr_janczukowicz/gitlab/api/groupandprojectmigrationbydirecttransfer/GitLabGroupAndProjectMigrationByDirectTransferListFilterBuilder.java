package io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupAndProjectMigrationByDirectTransferListFilterBuilder {

    private GitLabGroupAndProjectMigrationByDirectTransferListSort sort;
    private GitLabGroupAndProjectMigrationByDirectTransferListStatus status;

    private GitLabGroupAndProjectMigrationByDirectTransferListFilterBuilder() {}

    public static GitLabGroupAndProjectMigrationByDirectTransferListFilterBuilder builder() {
        return new GitLabGroupAndProjectMigrationByDirectTransferListFilterBuilder();
    }

    public static GitLabGroupAndProjectMigrationByDirectTransferListFilterBuilder builder(final GitLabGroupAndProjectMigrationByDirectTransferListFilter from) {
        return new GitLabGroupAndProjectMigrationByDirectTransferListFilterBuilder()
                .sort(from.sort())
                .status(from.status());
    }

    public GitLabGroupAndProjectMigrationByDirectTransferListFilterBuilder sort(final GitLabGroupAndProjectMigrationByDirectTransferListSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupAndProjectMigrationByDirectTransferListFilterBuilder status(final GitLabGroupAndProjectMigrationByDirectTransferListStatus status) {
        this.status = status;
        return this;
    }

    public GitLabGroupAndProjectMigrationByDirectTransferListFilter build() {
        return new GitLabGroupAndProjectMigrationByDirectTransferListFilter(sort, status);
    }
}
