package io.github.piotr_janczukowicz.gitlab.api.databasemigrations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DatabaseMigrationsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenDatabaseMigrationsCreatePayloadIsCopied() {
        final GitLabDatabaseMigrationsCreatePayload fixture =
                DatabaseMigrationsCatalogFixtures.databaseMigrationsCreatePayload();

        assertThat(GitLabDatabaseMigrationsCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
