package io.github.piotr_janczukowicz.gitlab.api.migrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMigrationsGetAdminClickhouseMigrationsPendingFilterBuilder {

    private GitLabMigrationsGetAdminClickhouseMigrationsPendingDatabase database;

    private GitLabMigrationsGetAdminClickhouseMigrationsPendingFilterBuilder() {}

    public static GitLabMigrationsGetAdminClickhouseMigrationsPendingFilterBuilder builder() {
        return new GitLabMigrationsGetAdminClickhouseMigrationsPendingFilterBuilder();
    }

    public static GitLabMigrationsGetAdminClickhouseMigrationsPendingFilterBuilder builder(final GitLabMigrationsGetAdminClickhouseMigrationsPendingFilter from) {
        return new GitLabMigrationsGetAdminClickhouseMigrationsPendingFilterBuilder()
                .database(from.database());
    }

    public GitLabMigrationsGetAdminClickhouseMigrationsPendingFilterBuilder database(final GitLabMigrationsGetAdminClickhouseMigrationsPendingDatabase database) {
        this.database = database;
        return this;
    }

    public GitLabMigrationsGetAdminClickhouseMigrationsPendingFilter build() {
        return new GitLabMigrationsGetAdminClickhouseMigrationsPendingFilter(database);
    }
}
