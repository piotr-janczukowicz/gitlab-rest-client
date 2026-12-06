package io.github.piotr_janczukowicz.gitlab.api.batchedbackgroundmigrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabBatchedBackgroundMigrationsGetFilterBuilder {

    private GitLabBatchedBackgroundMigrationsGetDatabase database;

    private GitLabBatchedBackgroundMigrationsGetFilterBuilder() {}

    public static GitLabBatchedBackgroundMigrationsGetFilterBuilder builder() {
        return new GitLabBatchedBackgroundMigrationsGetFilterBuilder();
    }

    public static GitLabBatchedBackgroundMigrationsGetFilterBuilder builder(final GitLabBatchedBackgroundMigrationsGetFilter from) {
        return new GitLabBatchedBackgroundMigrationsGetFilterBuilder()
                .database(from.database());
    }

    public GitLabBatchedBackgroundMigrationsGetFilterBuilder database(final GitLabBatchedBackgroundMigrationsGetDatabase database) {
        this.database = database;
        return this;
    }

    public GitLabBatchedBackgroundMigrationsGetFilter build() {
        return new GitLabBatchedBackgroundMigrationsGetFilter(database);
    }
}
