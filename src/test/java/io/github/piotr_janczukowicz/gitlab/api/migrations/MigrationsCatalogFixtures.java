package io.github.piotr_janczukowicz.gitlab.api.migrations;

public final class MigrationsCatalogFixtures {

    private MigrationsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabMigrationsCallPendingFilter migrationsCallPendingFilter() {
        return GitLabMigrationsCallPendingFilterBuilder.builder()
                .database(GitLabMigrationsCallPendingDatabase.MAIN)
                .build();
    }
}
