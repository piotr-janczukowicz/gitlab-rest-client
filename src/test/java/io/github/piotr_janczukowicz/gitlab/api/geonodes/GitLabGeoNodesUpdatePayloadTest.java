package io.github.piotr_janczukowicz.gitlab.api.geonodes;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGeoNodesUpdatePayloadTest {

    @Test
    void constructor_shouldRefuse_whenFilesMaxCapacityIsBelowTheMinimum() {
        final GitLabGeoNodesUpdatePayloadBuilder builder = GitLabGeoNodesUpdatePayloadBuilder.builder(
                        GeoNodesCatalogFixtures.geoNodesUpdatePayload())
                .filesMaxCapacity(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenFilesMaxCapacityIsTheMinimum() {
        final GitLabGeoNodesUpdatePayloadBuilder builder = GitLabGeoNodesUpdatePayloadBuilder.builder(
                        GeoNodesCatalogFixtures.geoNodesUpdatePayload())
                .filesMaxCapacity(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenReposMaxCapacityIsBelowTheMinimum() {
        final GitLabGeoNodesUpdatePayloadBuilder builder = GitLabGeoNodesUpdatePayloadBuilder.builder(
                        GeoNodesCatalogFixtures.geoNodesUpdatePayload())
                .reposMaxCapacity(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenReposMaxCapacityIsTheMinimum() {
        final GitLabGeoNodesUpdatePayloadBuilder builder = GitLabGeoNodesUpdatePayloadBuilder.builder(
                        GeoNodesCatalogFixtures.geoNodesUpdatePayload())
                .reposMaxCapacity(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenVerificationMaxCapacityIsBelowTheMinimum() {
        final GitLabGeoNodesUpdatePayloadBuilder builder = GitLabGeoNodesUpdatePayloadBuilder.builder(
                        GeoNodesCatalogFixtures.geoNodesUpdatePayload())
                .verificationMaxCapacity(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenVerificationMaxCapacityIsTheMinimum() {
        final GitLabGeoNodesUpdatePayloadBuilder builder = GitLabGeoNodesUpdatePayloadBuilder.builder(
                        GeoNodesCatalogFixtures.geoNodesUpdatePayload())
                .verificationMaxCapacity(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenContainerRepositoriesMaxCapacityIsBelowTheMinimum() {
        final GitLabGeoNodesUpdatePayloadBuilder builder = GitLabGeoNodesUpdatePayloadBuilder.builder(
                        GeoNodesCatalogFixtures.geoNodesUpdatePayload())
                .containerRepositoriesMaxCapacity(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenContainerRepositoriesMaxCapacityIsTheMinimum() {
        final GitLabGeoNodesUpdatePayloadBuilder builder = GitLabGeoNodesUpdatePayloadBuilder.builder(
                        GeoNodesCatalogFixtures.geoNodesUpdatePayload())
                .containerRepositoriesMaxCapacity(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldCopySelectiveSyncShards_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabGeoNodesUpdatePayload value = GitLabGeoNodesUpdatePayloadBuilder.builder(
                        GeoNodesCatalogFixtures.geoNodesUpdatePayload())
                .selectiveSyncShards(source)
                .build();

        source.clear();

        assertThat(value.selectiveSyncShards()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopySelectiveSyncNamespaceIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabGeoNodesUpdatePayload value = GitLabGeoNodesUpdatePayloadBuilder.builder(
                        GeoNodesCatalogFixtures.geoNodesUpdatePayload())
                .selectiveSyncNamespaceIds(source)
                .build();

        source.clear();

        assertThat(value.selectiveSyncNamespaceIds()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopySelectiveSyncOrganizationIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabGeoNodesUpdatePayload value = GitLabGeoNodesUpdatePayloadBuilder.builder(
                        GeoNodesCatalogFixtures.geoNodesUpdatePayload())
                .selectiveSyncOrganizationIds(source)
                .build();

        source.clear();

        assertThat(value.selectiveSyncOrganizationIds()).isEqualTo(List.of(1L));
    }
}
