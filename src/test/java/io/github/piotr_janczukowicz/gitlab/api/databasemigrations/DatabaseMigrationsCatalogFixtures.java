package io.github.piotr_janczukowicz.gitlab.api.databasemigrations;

public final class DatabaseMigrationsCatalogFixtures {

    private DatabaseMigrationsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabDatabaseMigrationsCreateAdminMigrationsMarkPayload
            databaseMigrationsCreateAdminMigrationsMarkPayload() {
        return GitLabDatabaseMigrationsCreateAdminMigrationsMarkPayloadBuilder.builder()
                .database(GitLabDatabaseMigrationsCreateAdminMigrationsMarkDatabase.CI)
                .build();
    }

    public static GitLabDatabaseMigrationsCreateClickhouseMigrationsMarkPayload
            databaseMigrationsCreateClickhouseMigrationsMarkPayload() {
        return GitLabDatabaseMigrationsCreateClickhouseMigrationsMarkPayloadBuilder.builder()
                .database(GitLabDatabaseMigrationsCreateClickhouseMigrationsMarkDatabase.MAIN)
                .build();
    }
}
