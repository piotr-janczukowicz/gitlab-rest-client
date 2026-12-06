package io.github.piotr_janczukowicz.gitlab.api.migrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMigrationsCallPendingFilterBuilder {

    private GitLabMigrationsCallPendingDatabase database;

    private GitLabMigrationsCallPendingFilterBuilder() {}

    public static GitLabMigrationsCallPendingFilterBuilder builder() {
        return new GitLabMigrationsCallPendingFilterBuilder();
    }

    public static GitLabMigrationsCallPendingFilterBuilder builder(final GitLabMigrationsCallPendingFilter from) {
        return new GitLabMigrationsCallPendingFilterBuilder()
                .database(from.database());
    }

    public GitLabMigrationsCallPendingFilterBuilder database(final GitLabMigrationsCallPendingDatabase database) {
        this.database = database;
        return this;
    }

    public GitLabMigrationsCallPendingFilter build() {
        return new GitLabMigrationsCallPendingFilter(database);
    }
}
