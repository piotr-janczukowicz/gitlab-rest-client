package io.github.piotr_janczukowicz.gitlab.api.migrations;

import java.util.List;

public final class MigrationsCatalogFixtures {

    private MigrationsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabClickHouseMigrationSupportApiEntitiesMigration
            clickHouseMigrationSupportApiEntitiesMigration() {
        return GitLabClickHouseMigrationSupportApiEntitiesMigrationBuilder.builder()
                .version(1)
                .name("RebuildAgentPlatformSessionsWithTraversalPathV2")
                .filename("20261203102740_rebuild_agent_platform_sessions_with_traversal_path_v2.rb")
                .build();
    }

    public static GitLabClickHouseMigrationSupportApiEntitiesPendingMigrations
            clickHouseMigrationSupportApiEntitiesPendingMigrations() {
        return GitLabClickHouseMigrationSupportApiEntitiesPendingMigrationsBuilder.builder()
                .pendingMigrations(List.of(clickHouseMigrationSupportApiEntitiesMigration()))
                .database("main")
                .totalPending(1)
                .build();
    }

    public static GitLabMigrationsCallPendingFilter migrationsCallPendingFilter() {
        return GitLabMigrationsCallPendingFilterBuilder.builder()
                .database(GitLabMigrationsCallPendingDatabase.CI)
                .build();
    }

    public static GitLabMigrationsGetAdminClickhouseMigrationsPendingFilter
            migrationsGetAdminClickhouseMigrationsPendingFilter() {
        return GitLabMigrationsGetAdminClickhouseMigrationsPendingFilterBuilder.builder()
                .database(GitLabMigrationsGetAdminClickhouseMigrationsPendingDatabase.MAIN)
                .build();
    }
}
