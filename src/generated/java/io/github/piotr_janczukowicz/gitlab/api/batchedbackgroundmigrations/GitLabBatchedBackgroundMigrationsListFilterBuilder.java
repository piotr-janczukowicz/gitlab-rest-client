package io.github.piotr_janczukowicz.gitlab.api.batchedbackgroundmigrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBatchedBackgroundMigrationsListFilterBuilder {

    private GitLabBatchedBackgroundMigrationsListDatabase database;
    private String jobClassName;

    private GitLabBatchedBackgroundMigrationsListFilterBuilder() {}

    public static GitLabBatchedBackgroundMigrationsListFilterBuilder builder() {
        return new GitLabBatchedBackgroundMigrationsListFilterBuilder();
    }

    public static GitLabBatchedBackgroundMigrationsListFilterBuilder builder(final GitLabBatchedBackgroundMigrationsListFilter from) {
        return new GitLabBatchedBackgroundMigrationsListFilterBuilder()
                .database(from.database())
                .jobClassName(from.jobClassName());
    }

    public GitLabBatchedBackgroundMigrationsListFilterBuilder database(final GitLabBatchedBackgroundMigrationsListDatabase database) {
        this.database = database;
        return this;
    }

    public GitLabBatchedBackgroundMigrationsListFilterBuilder jobClassName(final String jobClassName) {
        this.jobClassName = jobClassName;
        return this;
    }

    public GitLabBatchedBackgroundMigrationsListFilter build() {
        return new GitLabBatchedBackgroundMigrationsListFilter(database, jobClassName);
    }
}
