package io.github.piotr_janczukowicz.gitlab.api.geosites;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGeoSitesCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenNameIsNull() {
        final GitLabGeoSitesCreatePayloadBuilder builder = GitLabGeoSitesCreatePayloadBuilder.builder(
                        GeoSitesCatalogFixtures.geoSitesCreatePayload())
                .name(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("name");
    }

    @Test
    void constructor_shouldRefuseNull_whenUrlIsNull() {
        final GitLabGeoSitesCreatePayloadBuilder builder = GitLabGeoSitesCreatePayloadBuilder.builder(
                        GeoSitesCatalogFixtures.geoSitesCreatePayload())
                .url(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("url");
    }

    @Test
    void constructor_shouldRefuse_whenFilesMaxCapacityIsBelowTheMinimum() {
        final GitLabGeoSitesCreatePayloadBuilder builder = GitLabGeoSitesCreatePayloadBuilder.builder(
                        GeoSitesCatalogFixtures.geoSitesCreatePayload())
                .filesMaxCapacity(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenFilesMaxCapacityIsTheMinimum() {
        final GitLabGeoSitesCreatePayloadBuilder builder = GitLabGeoSitesCreatePayloadBuilder.builder(
                        GeoSitesCatalogFixtures.geoSitesCreatePayload())
                .filesMaxCapacity(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenReposMaxCapacityIsBelowTheMinimum() {
        final GitLabGeoSitesCreatePayloadBuilder builder = GitLabGeoSitesCreatePayloadBuilder.builder(
                        GeoSitesCatalogFixtures.geoSitesCreatePayload())
                .reposMaxCapacity(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenReposMaxCapacityIsTheMinimum() {
        final GitLabGeoSitesCreatePayloadBuilder builder = GitLabGeoSitesCreatePayloadBuilder.builder(
                        GeoSitesCatalogFixtures.geoSitesCreatePayload())
                .reposMaxCapacity(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenVerificationMaxCapacityIsBelowTheMinimum() {
        final GitLabGeoSitesCreatePayloadBuilder builder = GitLabGeoSitesCreatePayloadBuilder.builder(
                        GeoSitesCatalogFixtures.geoSitesCreatePayload())
                .verificationMaxCapacity(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenVerificationMaxCapacityIsTheMinimum() {
        final GitLabGeoSitesCreatePayloadBuilder builder = GitLabGeoSitesCreatePayloadBuilder.builder(
                        GeoSitesCatalogFixtures.geoSitesCreatePayload())
                .verificationMaxCapacity(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenContainerRepositoriesMaxCapacityIsBelowTheMinimum() {
        final GitLabGeoSitesCreatePayloadBuilder builder = GitLabGeoSitesCreatePayloadBuilder.builder(
                        GeoSitesCatalogFixtures.geoSitesCreatePayload())
                .containerRepositoriesMaxCapacity(-1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenContainerRepositoriesMaxCapacityIsTheMinimum() {
        final GitLabGeoSitesCreatePayloadBuilder builder = GitLabGeoSitesCreatePayloadBuilder.builder(
                        GeoSitesCatalogFixtures.geoSitesCreatePayload())
                .containerRepositoriesMaxCapacity(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldCopySelectiveSyncShards_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabGeoSitesCreatePayload value = GitLabGeoSitesCreatePayloadBuilder.builder(
                        GeoSitesCatalogFixtures.geoSitesCreatePayload())
                .selectiveSyncShards(source)
                .build();

        source.clear();

        assertThat(value.selectiveSyncShards()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopySelectiveSyncNamespaceIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabGeoSitesCreatePayload value = GitLabGeoSitesCreatePayloadBuilder.builder(
                        GeoSitesCatalogFixtures.geoSitesCreatePayload())
                .selectiveSyncNamespaceIds(source)
                .build();

        source.clear();

        assertThat(value.selectiveSyncNamespaceIds()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopySelectiveSyncOrganizationIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabGeoSitesCreatePayload value = GitLabGeoSitesCreatePayloadBuilder.builder(
                        GeoSitesCatalogFixtures.geoSitesCreatePayload())
                .selectiveSyncOrganizationIds(source)
                .build();

        source.clear();

        assertThat(value.selectiveSyncOrganizationIds()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldRefuse_whenBlobDownloadTimeoutIsBelowTheMinimum() {
        final GitLabGeoSitesCreatePayloadBuilder builder = GitLabGeoSitesCreatePayloadBuilder.builder(
                        GeoSitesCatalogFixtures.geoSitesCreatePayload())
                .blobDownloadTimeout(0);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenBlobDownloadTimeoutIsTheMinimum() {
        final GitLabGeoSitesCreatePayloadBuilder builder = GitLabGeoSitesCreatePayloadBuilder.builder(
                        GeoSitesCatalogFixtures.geoSitesCreatePayload())
                .blobDownloadTimeout(1);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void constructor_shouldRefuse_whenBlobDownloadTimeoutIsAboveTheMaximum() {
        final GitLabGeoSitesCreatePayloadBuilder builder = GitLabGeoSitesCreatePayloadBuilder.builder(
                        GeoSitesCatalogFixtures.geoSitesCreatePayload())
                .blobDownloadTimeout(86_401);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenBlobDownloadTimeoutIsTheMaximum() {
        final GitLabGeoSitesCreatePayloadBuilder builder = GitLabGeoSitesCreatePayloadBuilder.builder(
                        GeoSitesCatalogFixtures.geoSitesCreatePayload())
                .blobDownloadTimeout(86_400);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }
}
