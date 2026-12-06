package io.github.piotr_janczukowicz.gitlab.api.databasemigrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDatabaseMigrationsCreatePayloadBuilder {

    private GitLabDatabaseMigrationsCreateDatabase database;

    private GitLabDatabaseMigrationsCreatePayloadBuilder() {}

    public static GitLabDatabaseMigrationsCreatePayloadBuilder builder() {
        return new GitLabDatabaseMigrationsCreatePayloadBuilder();
    }

    public static GitLabDatabaseMigrationsCreatePayloadBuilder builder(final GitLabDatabaseMigrationsCreatePayload from) {
        return new GitLabDatabaseMigrationsCreatePayloadBuilder()
                .database(from.database());
    }

    public GitLabDatabaseMigrationsCreatePayloadBuilder database(final GitLabDatabaseMigrationsCreateDatabase database) {
        this.database = database;
        return this;
    }

    public GitLabDatabaseMigrationsCreatePayload build() {
        return new GitLabDatabaseMigrationsCreatePayload(database);
    }
}
