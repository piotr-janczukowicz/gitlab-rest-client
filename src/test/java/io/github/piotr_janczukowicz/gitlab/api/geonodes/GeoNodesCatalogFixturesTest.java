package io.github.piotr_janczukowicz.gitlab.api.geonodes;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GeoNodesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeIsCopied() {
        final GitLabGeoNode fixture = GeoNodesCatalogFixtures.geoNode();

        assertThat(GitLabGeoNodeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodeLinksIsCopied() {
        final GitLabGeoNodeLinks fixture = GeoNodesCatalogFixtures.geoNodeLinks();

        assertThat(GitLabGeoNodeLinksBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodesCreatePayloadIsCopied() {
        final GitLabGeoNodesCreatePayload fixture = GeoNodesCatalogFixtures.geoNodesCreatePayload();

        assertThat(GitLabGeoNodesCreatePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodesGetStatusFilterIsCopied() {
        final GitLabGeoNodesGetStatusFilter fixture = GeoNodesCatalogFixtures.geoNodesGetStatusFilter();

        assertThat(GitLabGeoNodesGetStatusFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGeoNodesUpdatePayloadIsCopied() {
        final GitLabGeoNodesUpdatePayload fixture = GeoNodesCatalogFixtures.geoNodesUpdatePayload();

        assertThat(GitLabGeoNodesUpdatePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
