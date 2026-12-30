package io.github.piotr_janczukowicz.gitlab.api.databasemigrations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DatabaseMigrationsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenDatabaseMigrationsCreateAdminMigrationsMarkPayloadIsCopied() {
        final GitLabDatabaseMigrationsCreateAdminMigrationsMarkPayload fixture =
                DatabaseMigrationsCatalogFixtures.databaseMigrationsCreateAdminMigrationsMarkPayload();

        assertThat(GitLabDatabaseMigrationsCreateAdminMigrationsMarkPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDatabaseMigrationsCreateClickhouseMigrationsMarkPayloadIsCopied() {
        final GitLabDatabaseMigrationsCreateClickhouseMigrationsMarkPayload fixture =
                DatabaseMigrationsCatalogFixtures.databaseMigrationsCreateClickhouseMigrationsMarkPayload();

        assertThat(GitLabDatabaseMigrationsCreateClickhouseMigrationsMarkPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
