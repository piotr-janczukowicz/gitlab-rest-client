package io.github.piotr_janczukowicz.gitlab.api.databasemigrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDatabaseMigrationsCreateAdminMigrationsMarkPayloadBuilder {

    private GitLabDatabaseMigrationsCreateAdminMigrationsMarkDatabase database;

    private GitLabDatabaseMigrationsCreateAdminMigrationsMarkPayloadBuilder() {}

    public static GitLabDatabaseMigrationsCreateAdminMigrationsMarkPayloadBuilder builder() {
        return new GitLabDatabaseMigrationsCreateAdminMigrationsMarkPayloadBuilder();
    }

    public static GitLabDatabaseMigrationsCreateAdminMigrationsMarkPayloadBuilder builder(final GitLabDatabaseMigrationsCreateAdminMigrationsMarkPayload from) {
        return new GitLabDatabaseMigrationsCreateAdminMigrationsMarkPayloadBuilder()
                .database(from.database());
    }

    public GitLabDatabaseMigrationsCreateAdminMigrationsMarkPayloadBuilder database(final GitLabDatabaseMigrationsCreateAdminMigrationsMarkDatabase database) {
        this.database = database;
        return this;
    }

    public GitLabDatabaseMigrationsCreateAdminMigrationsMarkPayload build() {
        return new GitLabDatabaseMigrationsCreateAdminMigrationsMarkPayload(database);
    }
}
