package io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GroupAndProjectMigrationByDirectTransferCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenBulkImportEntityListFilterIsCopied() {
        final GitLabBulkImportEntityListFilter fixture =
                GroupAndProjectMigrationByDirectTransferCatalogFixtures.bulkImportEntityListFilter();

        assertThat(GitLabBulkImportEntityListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBulkImportsEntityIsCopied() {
        final GitLabBulkImportsEntity fixture =
                GroupAndProjectMigrationByDirectTransferCatalogFixtures.bulkImportsEntity();

        assertThat(GitLabBulkImportsEntityBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBulkImportsEntityFailureIsCopied() {
        final GitLabBulkImportsEntityFailure fixture =
                GroupAndProjectMigrationByDirectTransferCatalogFixtures.bulkImportsEntityFailure();

        assertThat(GitLabBulkImportsEntityFailureBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupAndProjectMigrationByDirectTransferCreateConfigurationIsCopied() {
        final GitLabGroupAndProjectMigrationByDirectTransferCreateConfiguration fixture =
                GroupAndProjectMigrationByDirectTransferCatalogFixtures
                        .groupAndProjectMigrationByDirectTransferCreateConfiguration();

        assertThat(GitLabGroupAndProjectMigrationByDirectTransferCreateConfigurationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupAndProjectMigrationByDirectTransferCreateEntityIsCopied() {
        final GitLabGroupAndProjectMigrationByDirectTransferCreateEntity fixture =
                GroupAndProjectMigrationByDirectTransferCatalogFixtures
                        .groupAndProjectMigrationByDirectTransferCreateEntity();

        assertThat(GitLabGroupAndProjectMigrationByDirectTransferCreateEntityBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupAndProjectMigrationByDirectTransferCreatePayloadIsCopied() {
        final GitLabGroupAndProjectMigrationByDirectTransferCreatePayload fixture =
                GroupAndProjectMigrationByDirectTransferCatalogFixtures
                        .groupAndProjectMigrationByDirectTransferCreatePayload();

        assertThat(GitLabGroupAndProjectMigrationByDirectTransferCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupAndProjectMigrationByDirectTransferListEntitiesFilterIsCopied() {
        final GitLabGroupAndProjectMigrationByDirectTransferListEntitiesFilter fixture =
                GroupAndProjectMigrationByDirectTransferCatalogFixtures
                        .groupAndProjectMigrationByDirectTransferListEntitiesFilter();

        assertThat(GitLabGroupAndProjectMigrationByDirectTransferListEntitiesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupAndProjectMigrationByDirectTransferListFilterIsCopied() {
        final GitLabGroupAndProjectMigrationByDirectTransferListFilter fixture =
                GroupAndProjectMigrationByDirectTransferCatalogFixtures
                        .groupAndProjectMigrationByDirectTransferListFilter();

        assertThat(GitLabGroupAndProjectMigrationByDirectTransferListFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
