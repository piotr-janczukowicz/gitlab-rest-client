package io.github.piotr_janczukowicz.gitlab.api.geonodes;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGeoNodesCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabGeoNodesCreatePayloadBuilder builder = GitLabGeoNodesCreatePayloadBuilder.builder(
                        GeoNodesCatalogFixtures.geoNodesCreatePayload())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenUrlIsNull() {
        final GitLabGeoNodesCreatePayloadBuilder builder = GitLabGeoNodesCreatePayloadBuilder.builder(
                        GeoNodesCatalogFixtures.geoNodesCreatePayload())
                .url(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("url");
    }

    @Test
    void constructor_shouldRefuse_whenFilesMaxCapacityIsBelowTheMinimum() {
        final GitLabGeoNodesCreatePayloadBuilder builder = GitLabGeoNodesCreatePayloadBuilder.builder(
                        GeoNodesCatalogFixtures.geoNodesCreatePayload())
                .filesMaxCapacity(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenFilesMaxCapacityIsTheMinimum() {
        final GitLabGeoNodesCreatePayloadBuilder builder = GitLabGeoNodesCreatePayloadBuilder.builder(
                        GeoNodesCatalogFixtures.geoNodesCreatePayload())
                .filesMaxCapacity(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenReposMaxCapacityIsBelowTheMinimum() {
        final GitLabGeoNodesCreatePayloadBuilder builder = GitLabGeoNodesCreatePayloadBuilder.builder(
                        GeoNodesCatalogFixtures.geoNodesCreatePayload())
                .reposMaxCapacity(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenReposMaxCapacityIsTheMinimum() {
        final GitLabGeoNodesCreatePayloadBuilder builder = GitLabGeoNodesCreatePayloadBuilder.builder(
                        GeoNodesCatalogFixtures.geoNodesCreatePayload())
                .reposMaxCapacity(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenVerificationMaxCapacityIsBelowTheMinimum() {
        final GitLabGeoNodesCreatePayloadBuilder builder = GitLabGeoNodesCreatePayloadBuilder.builder(
                        GeoNodesCatalogFixtures.geoNodesCreatePayload())
                .verificationMaxCapacity(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenVerificationMaxCapacityIsTheMinimum() {
        final GitLabGeoNodesCreatePayloadBuilder builder = GitLabGeoNodesCreatePayloadBuilder.builder(
                        GeoNodesCatalogFixtures.geoNodesCreatePayload())
                .verificationMaxCapacity(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenContainerRepositoriesMaxCapacityIsBelowTheMinimum() {
        final GitLabGeoNodesCreatePayloadBuilder builder = GitLabGeoNodesCreatePayloadBuilder.builder(
                        GeoNodesCatalogFixtures.geoNodesCreatePayload())
                .containerRepositoriesMaxCapacity(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenContainerRepositoriesMaxCapacityIsTheMinimum() {
        final GitLabGeoNodesCreatePayloadBuilder builder = GitLabGeoNodesCreatePayloadBuilder.builder(
                        GeoNodesCatalogFixtures.geoNodesCreatePayload())
                .containerRepositoriesMaxCapacity(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldCopySelectiveSyncShards_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabGeoNodesCreatePayload value = GitLabGeoNodesCreatePayloadBuilder.builder(
                        GeoNodesCatalogFixtures.geoNodesCreatePayload())
                .selectiveSyncShards(source)
                .build();

        source.clear();

        assertThat(value.selectiveSyncShards()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopySelectiveSyncNamespaceIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabGeoNodesCreatePayload value = GitLabGeoNodesCreatePayloadBuilder.builder(
                        GeoNodesCatalogFixtures.geoNodesCreatePayload())
                .selectiveSyncNamespaceIds(source)
                .build();

        source.clear();

        assertThat(value.selectiveSyncNamespaceIds()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopySelectiveSyncOrganizationIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabGeoNodesCreatePayload value = GitLabGeoNodesCreatePayloadBuilder.builder(
                        GeoNodesCatalogFixtures.geoNodesCreatePayload())
                .selectiveSyncOrganizationIds(source)
                .build();

        source.clear();

        assertThat(value.selectiveSyncOrganizationIds()).isEqualTo(List.of(1L));
    }
}
