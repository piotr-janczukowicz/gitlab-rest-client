package io.github.piotr_janczukowicz.gitlab.api.databasemigrations;

public final class DatabaseMigrationsCatalogFixtures {

    private DatabaseMigrationsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabDatabaseMigrationsCreatePayload databaseMigrationsCreatePayload() {
        return GitLabDatabaseMigrationsCreatePayloadBuilder.builder()
                .database(GitLabDatabaseMigrationsCreateDatabase.MAIN)
                .build();
    }
}
