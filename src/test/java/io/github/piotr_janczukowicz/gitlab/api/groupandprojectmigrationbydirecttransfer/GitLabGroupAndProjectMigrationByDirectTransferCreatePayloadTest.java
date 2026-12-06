package io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupAndProjectMigrationByDirectTransferCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenConfigurationIsNull() {
        final GitLabGroupAndProjectMigrationByDirectTransferCreatePayloadBuilder builder =
                GitLabGroupAndProjectMigrationByDirectTransferCreatePayloadBuilder.builder(
                                GroupAndProjectMigrationByDirectTransferCatalogFixtures
                                        .groupAndProjectMigrationByDirectTransferCreatePayload())
                        .configuration(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("configuration");
    }

    @Test
    void constructor_shouldRefuseNull_whenEntitiesIsNull() {
        final GitLabGroupAndProjectMigrationByDirectTransferCreatePayloadBuilder builder =
                GitLabGroupAndProjectMigrationByDirectTransferCreatePayloadBuilder.builder(
                                GroupAndProjectMigrationByDirectTransferCatalogFixtures
                                        .groupAndProjectMigrationByDirectTransferCreatePayload())
                        .entities(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("entities");
    }

    @Test
    void constructor_shouldCopyEntities_whenSourceChanges() {
        final List<GitLabGroupAndProjectMigrationByDirectTransferCreateEntity> source = new ArrayList<>(List.of(
                GroupAndProjectMigrationByDirectTransferCatalogFixtures
                        .groupAndProjectMigrationByDirectTransferCreateEntity()));
        final GitLabGroupAndProjectMigrationByDirectTransferCreatePayload value =
                GitLabGroupAndProjectMigrationByDirectTransferCreatePayloadBuilder.builder(
                                GroupAndProjectMigrationByDirectTransferCatalogFixtures
                                        .groupAndProjectMigrationByDirectTransferCreatePayload())
                        .entities(source)
                        .build();

        source.clear();

        assertThat(value.entities())
                .isEqualTo(List.of(
                        GroupAndProjectMigrationByDirectTransferCatalogFixtures
                                .groupAndProjectMigrationByDirectTransferCreateEntity()));
    }
}
