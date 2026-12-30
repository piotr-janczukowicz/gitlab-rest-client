package io.github.piotr_janczukowicz.gitlab.api.migrations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class MigrationsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenClickHouseMigrationSupportApiEntitiesMigrationIsCopied() {
        final GitLabClickHouseMigrationSupportApiEntitiesMigration fixture =
                MigrationsCatalogFixtures.clickHouseMigrationSupportApiEntitiesMigration();

        assertThat(GitLabClickHouseMigrationSupportApiEntitiesMigrationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenClickHouseMigrationSupportApiEntitiesPendingMigrationsIsCopied() {
        final GitLabClickHouseMigrationSupportApiEntitiesPendingMigrations fixture =
                MigrationsCatalogFixtures.clickHouseMigrationSupportApiEntitiesPendingMigrations();

        assertThat(GitLabClickHouseMigrationSupportApiEntitiesPendingMigrationsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMigrationsCallPendingFilterIsCopied() {
        final GitLabMigrationsCallPendingFilter fixture = MigrationsCatalogFixtures.migrationsCallPendingFilter();

        assertThat(GitLabMigrationsCallPendingFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenMigrationsGetAdminClickhouseMigrationsPendingFilterIsCopied() {
        final GitLabMigrationsGetAdminClickhouseMigrationsPendingFilter fixture =
                MigrationsCatalogFixtures.migrationsGetAdminClickhouseMigrationsPendingFilter();

        assertThat(GitLabMigrationsGetAdminClickhouseMigrationsPendingFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
