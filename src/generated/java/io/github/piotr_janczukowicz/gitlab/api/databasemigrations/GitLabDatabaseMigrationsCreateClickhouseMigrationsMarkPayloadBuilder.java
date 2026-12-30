package io.github.piotr_janczukowicz.gitlab.api.databasemigrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDatabaseMigrationsCreateClickhouseMigrationsMarkPayloadBuilder {

    private GitLabDatabaseMigrationsCreateClickhouseMigrationsMarkDatabase database;

    private GitLabDatabaseMigrationsCreateClickhouseMigrationsMarkPayloadBuilder() {}

    public static GitLabDatabaseMigrationsCreateClickhouseMigrationsMarkPayloadBuilder builder() {
        return new GitLabDatabaseMigrationsCreateClickhouseMigrationsMarkPayloadBuilder();
    }

    public static GitLabDatabaseMigrationsCreateClickhouseMigrationsMarkPayloadBuilder builder(final GitLabDatabaseMigrationsCreateClickhouseMigrationsMarkPayload from) {
        return new GitLabDatabaseMigrationsCreateClickhouseMigrationsMarkPayloadBuilder()
                .database(from.database());
    }

    public GitLabDatabaseMigrationsCreateClickhouseMigrationsMarkPayloadBuilder database(final GitLabDatabaseMigrationsCreateClickhouseMigrationsMarkDatabase database) {
        this.database = database;
        return this;
    }

    public GitLabDatabaseMigrationsCreateClickhouseMigrationsMarkPayload build() {
        return new GitLabDatabaseMigrationsCreateClickhouseMigrationsMarkPayload(database);
    }
}
