package io.github.piotr_janczukowicz.gitlab.api.geo;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GeoCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGeoCreateFailureIsCopied() {
        final GitLabGeoCreateFailure fixture = GeoCatalogFixtures.geoCreateFailure();

        assertThat(GitLabGeoCreateFailureBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoCreateFailuresPayloadIsCopied() {
        final GitLabGeoCreateFailuresPayload fixture = GeoCatalogFixtures.geoCreateFailuresPayload();

        assertThat(GitLabGeoCreateFailuresPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoCreateStatusDataIsCopied() {
        final GitLabGeoCreateStatusData fixture = GeoCatalogFixtures.geoCreateStatusData();

        assertThat(GitLabGeoCreateStatusDataBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoCreateStatusDataStatusIsCopied() {
        final GitLabGeoCreateStatusDataStatus fixture = GeoCatalogFixtures.geoCreateStatusDataStatus();

        assertThat(GitLabGeoCreateStatusDataStatusBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoCreateStatusPayloadIsCopied() {
        final GitLabGeoCreateStatusPayload fixture = GeoCatalogFixtures.geoCreateStatusPayload();

        assertThat(GitLabGeoCreateStatusPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoInfoRefsReceivePackDataIsCopied() {
        final GitLabGeoInfoRefsReceivePackData fixture = GeoCatalogFixtures.geoInfoRefsReceivePackData();

        assertThat(GitLabGeoInfoRefsReceivePackDataBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoInfoRefsReceivePackPayloadIsCopied() {
        final GitLabGeoInfoRefsReceivePackPayload fixture = GeoCatalogFixtures.geoInfoRefsReceivePackPayload();

        assertThat(GitLabGeoInfoRefsReceivePackPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoInfoRefsUploadPackDataIsCopied() {
        final GitLabGeoInfoRefsUploadPackData fixture = GeoCatalogFixtures.geoInfoRefsUploadPackData();

        assertThat(GitLabGeoInfoRefsUploadPackDataBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoInfoRefsUploadPackPayloadIsCopied() {
        final GitLabGeoInfoRefsUploadPackPayload fixture = GeoCatalogFixtures.geoInfoRefsUploadPackPayload();

        assertThat(GitLabGeoInfoRefsUploadPackPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoPipelineRefsIsCopied() {
        final GitLabGeoPipelineRefs fixture = GeoCatalogFixtures.geoPipelineRefs();

        assertThat(GitLabGeoPipelineRefsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoReceivePackDataIsCopied() {
        final GitLabGeoReceivePackData fixture = GeoCatalogFixtures.geoReceivePackData();

        assertThat(GitLabGeoReceivePackDataBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoReceivePackPayloadIsCopied() {
        final GitLabGeoReceivePackPayload fixture = GeoCatalogFixtures.geoReceivePackPayload();

        assertThat(GitLabGeoReceivePackPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoUploadPackDataIsCopied() {
        final GitLabGeoUploadPackData fixture = GeoCatalogFixtures.geoUploadPackData();

        assertThat(GitLabGeoUploadPackDataBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoUploadPackPayloadIsCopied() {
        final GitLabGeoUploadPackPayload fixture = GeoCatalogFixtures.geoUploadPackPayload();

        assertThat(GitLabGeoUploadPackPayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
