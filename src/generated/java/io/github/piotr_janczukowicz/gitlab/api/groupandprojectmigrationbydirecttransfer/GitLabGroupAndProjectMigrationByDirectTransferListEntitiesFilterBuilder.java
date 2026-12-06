package io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupAndProjectMigrationByDirectTransferListEntitiesFilterBuilder {

    private GitLabGroupAndProjectMigrationByDirectTransferListEntitiesSort sort;
    private GitLabGroupAndProjectMigrationByDirectTransferListEntitiesStatus status;

    private GitLabGroupAndProjectMigrationByDirectTransferListEntitiesFilterBuilder() {}

    public static GitLabGroupAndProjectMigrationByDirectTransferListEntitiesFilterBuilder builder() {
        return new GitLabGroupAndProjectMigrationByDirectTransferListEntitiesFilterBuilder();
    }

    public static GitLabGroupAndProjectMigrationByDirectTransferListEntitiesFilterBuilder builder(final GitLabGroupAndProjectMigrationByDirectTransferListEntitiesFilter from) {
        return new GitLabGroupAndProjectMigrationByDirectTransferListEntitiesFilterBuilder()
                .sort(from.sort())
                .status(from.status());
    }

    public GitLabGroupAndProjectMigrationByDirectTransferListEntitiesFilterBuilder sort(final GitLabGroupAndProjectMigrationByDirectTransferListEntitiesSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupAndProjectMigrationByDirectTransferListEntitiesFilterBuilder status(final GitLabGroupAndProjectMigrationByDirectTransferListEntitiesStatus status) {
        this.status = status;
        return this;
    }

    public GitLabGroupAndProjectMigrationByDirectTransferListEntitiesFilter build() {
        return new GitLabGroupAndProjectMigrationByDirectTransferListEntitiesFilter(sort, status);
    }
}
