package io.github.piotr_janczukowicz.gitlab.api.geosites;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGeoSitesUpdatePayloadTest {

    @Test
    void constructor_shouldRefuse_whenFilesMaxCapacityIsBelowTheMinimum() {
        final GitLabGeoSitesUpdatePayloadBuilder builder = GitLabGeoSitesUpdatePayloadBuilder.builder(
                        GeoSitesCatalogFixtures.geoSitesUpdatePayload())
                .filesMaxCapacity(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenFilesMaxCapacityIsTheMinimum() {
        final GitLabGeoSitesUpdatePayloadBuilder builder = GitLabGeoSitesUpdatePayloadBuilder.builder(
                        GeoSitesCatalogFixtures.geoSitesUpdatePayload())
                .filesMaxCapacity(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenReposMaxCapacityIsBelowTheMinimum() {
        final GitLabGeoSitesUpdatePayloadBuilder builder = GitLabGeoSitesUpdatePayloadBuilder.builder(
                        GeoSitesCatalogFixtures.geoSitesUpdatePayload())
                .reposMaxCapacity(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenReposMaxCapacityIsTheMinimum() {
        final GitLabGeoSitesUpdatePayloadBuilder builder = GitLabGeoSitesUpdatePayloadBuilder.builder(
                        GeoSitesCatalogFixtures.geoSitesUpdatePayload())
                .reposMaxCapacity(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenVerificationMaxCapacityIsBelowTheMinimum() {
        final GitLabGeoSitesUpdatePayloadBuilder builder = GitLabGeoSitesUpdatePayloadBuilder.builder(
                        GeoSitesCatalogFixtures.geoSitesUpdatePayload())
                .verificationMaxCapacity(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenVerificationMaxCapacityIsTheMinimum() {
        final GitLabGeoSitesUpdatePayloadBuilder builder = GitLabGeoSitesUpdatePayloadBuilder.builder(
                        GeoSitesCatalogFixtures.geoSitesUpdatePayload())
                .verificationMaxCapacity(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenContainerRepositoriesMaxCapacityIsBelowTheMinimum() {
        final GitLabGeoSitesUpdatePayloadBuilder builder = GitLabGeoSitesUpdatePayloadBuilder.builder(
                        GeoSitesCatalogFixtures.geoSitesUpdatePayload())
                .containerRepositoriesMaxCapacity(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenContainerRepositoriesMaxCapacityIsTheMinimum() {
        final GitLabGeoSitesUpdatePayloadBuilder builder = GitLabGeoSitesUpdatePayloadBuilder.builder(
                        GeoSitesCatalogFixtures.geoSitesUpdatePayload())
                .containerRepositoriesMaxCapacity(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldCopySelectiveSyncShards_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabGeoSitesUpdatePayload value = GitLabGeoSitesUpdatePayloadBuilder.builder(
                        GeoSitesCatalogFixtures.geoSitesUpdatePayload())
                .selectiveSyncShards(source)
                .build();

        source.clear();

        assertThat(value.selectiveSyncShards()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopySelectiveSyncNamespaceIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabGeoSitesUpdatePayload value = GitLabGeoSitesUpdatePayloadBuilder.builder(
                        GeoSitesCatalogFixtures.geoSitesUpdatePayload())
                .selectiveSyncNamespaceIds(source)
                .build();

        source.clear();

        assertThat(value.selectiveSyncNamespaceIds()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopySelectiveSyncOrganizationIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabGeoSitesUpdatePayload value = GitLabGeoSitesUpdatePayloadBuilder.builder(
                        GeoSitesCatalogFixtures.geoSitesUpdatePayload())
                .selectiveSyncOrganizationIds(source)
                .build();

        source.clear();

        assertThat(value.selectiveSyncOrganizationIds()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldRefuse_whenBlobDownloadTimeoutIsBelowTheMinimum() {
        final GitLabGeoSitesUpdatePayloadBuilder builder = GitLabGeoSitesUpdatePayloadBuilder.builder(
                        GeoSitesCatalogFixtures.geoSitesUpdatePayload())
                .blobDownloadTimeout(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenBlobDownloadTimeoutIsTheMinimum() {
        final GitLabGeoSitesUpdatePayloadBuilder builder = GitLabGeoSitesUpdatePayloadBuilder.builder(
                        GeoSitesCatalogFixtures.geoSitesUpdatePayload())
                .blobDownloadTimeout(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenBlobDownloadTimeoutIsAboveTheMaximum() {
        final GitLabGeoSitesUpdatePayloadBuilder builder = GitLabGeoSitesUpdatePayloadBuilder.builder(
                        GeoSitesCatalogFixtures.geoSitesUpdatePayload())
                .blobDownloadTimeout(86_401);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenBlobDownloadTimeoutIsTheMaximum() {
        final GitLabGeoSitesUpdatePayloadBuilder builder = GitLabGeoSitesUpdatePayloadBuilder.builder(
                        GeoSitesCatalogFixtures.geoSitesUpdatePayload())
                .blobDownloadTimeout(86_400);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
