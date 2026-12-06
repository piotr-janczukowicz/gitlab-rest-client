package io.github.piotr_janczukowicz.gitlab.api.batchedbackgroundmigrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBatchedMigrationGetFilterBuilder {

    private GitLabBatchedMigrationGetDatabase database;

    private GitLabBatchedMigrationGetFilterBuilder() {}

    public static GitLabBatchedMigrationGetFilterBuilder builder() {
        return new GitLabBatchedMigrationGetFilterBuilder();
    }

    public static GitLabBatchedMigrationGetFilterBuilder builder(final GitLabBatchedMigrationGetFilter from) {
        return new GitLabBatchedMigrationGetFilterBuilder()
                .database(from.database());
    }

    public GitLabBatchedMigrationGetFilterBuilder database(final GitLabBatchedMigrationGetDatabase database) {
        this.database = database;
        return this;
    }

    public GitLabBatchedMigrationGetFilter build() {
        return new GitLabBatchedMigrationGetFilter(database);
    }
}
