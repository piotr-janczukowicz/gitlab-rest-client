package io.github.piotr_janczukowicz.gitlab.api.batchedbackgroundmigrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBatchedMigrationListFilterBuilder {

    private GitLabBatchedMigrationListDatabase database;
    private String jobClassName;

    private GitLabBatchedMigrationListFilterBuilder() {}

    public static GitLabBatchedMigrationListFilterBuilder builder() {
        return new GitLabBatchedMigrationListFilterBuilder();
    }

    public static GitLabBatchedMigrationListFilterBuilder builder(final GitLabBatchedMigrationListFilter from) {
        return new GitLabBatchedMigrationListFilterBuilder()
                .database(from.database())
                .jobClassName(from.jobClassName());
    }

    public GitLabBatchedMigrationListFilterBuilder database(final GitLabBatchedMigrationListDatabase database) {
        this.database = database;
        return this;
    }

    public GitLabBatchedMigrationListFilterBuilder jobClassName(final String jobClassName) {
        this.jobClassName = jobClassName;
        return this;
    }

    public GitLabBatchedMigrationListFilter build() {
        return new GitLabBatchedMigrationListFilter(database, jobClassName);
    }
}
