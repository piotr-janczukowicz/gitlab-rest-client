package io.github.piotr_janczukowicz.gitlab.api.batchedbackgroundmigrations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BatchedBackgroundMigrationsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenBatchedBackgroundMigrationIsCopied() {
        final GitLabBatchedBackgroundMigration fixture =
                BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundMigration();

        assertThat(GitLabBatchedBackgroundMigrationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBatchedBackgroundMigrationsGetFilterIsCopied() {
        final GitLabBatchedBackgroundMigrationsGetFilter fixture =
                BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundMigrationsGetFilter();

        assertThat(GitLabBatchedBackgroundMigrationsGetFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBatchedBackgroundMigrationsListFilterIsCopied() {
        final GitLabBatchedBackgroundMigrationsListFilter fixture =
                BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundMigrationsListFilter();

        assertThat(GitLabBatchedBackgroundMigrationsListFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBatchedBackgroundMigrationsPausePayloadIsCopied() {
        final GitLabBatchedBackgroundMigrationsPausePayload fixture =
                BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundMigrationsPausePayload();

        assertThat(GitLabBatchedBackgroundMigrationsPausePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBatchedBackgroundMigrationsResumePayloadIsCopied() {
        final GitLabBatchedBackgroundMigrationsResumePayload fixture =
                BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundMigrationsResumePayload();

        assertThat(GitLabBatchedBackgroundMigrationsResumePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBatchedBackgroundOperationIsCopied() {
        final GitLabBatchedBackgroundOperation fixture =
                BatchedBackgroundMigrationsCatalogFixtures.batchedBackgroundOperation();

        assertThat(GitLabBatchedBackgroundOperationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBatchedMigrationGetFilterIsCopied() {
        final GitLabBatchedMigrationGetFilter fixture =
                BatchedBackgroundMigrationsCatalogFixtures.batchedMigrationGetFilter();

        assertThat(GitLabBatchedMigrationGetFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBatchedMigrationListFilterIsCopied() {
        final GitLabBatchedMigrationListFilter fixture =
                BatchedBackgroundMigrationsCatalogFixtures.batchedMigrationListFilter();

        assertThat(GitLabBatchedMigrationListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBatchedMigrationRestartPayloadIsCopied() {
        final GitLabBatchedMigrationRestartPayload fixture =
                BatchedBackgroundMigrationsCatalogFixtures.batchedMigrationRestartPayload();

        assertThat(GitLabBatchedMigrationRestartPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBatchedMigrationStopPayloadIsCopied() {
        final GitLabBatchedMigrationStopPayload fixture =
                BatchedBackgroundMigrationsCatalogFixtures.batchedMigrationStopPayload();

        assertThat(GitLabBatchedMigrationStopPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
