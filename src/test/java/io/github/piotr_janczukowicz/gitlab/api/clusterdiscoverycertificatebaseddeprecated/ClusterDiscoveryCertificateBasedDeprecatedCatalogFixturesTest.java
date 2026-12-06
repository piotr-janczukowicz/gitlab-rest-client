package io.github.piotr_janczukowicz.gitlab.api.clusterdiscoverycertificatebaseddeprecated;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ClusterDiscoveryCertificateBasedDeprecatedCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenClusterDiscoveryCertificateBasedDeprecatedGetFilterIsCopied() {
        final GitLabClusterDiscoveryCertificateBasedDeprecatedGetFilter fixture =
                ClusterDiscoveryCertificateBasedDeprecatedCatalogFixtures
                        .clusterDiscoveryCertificateBasedDeprecatedGetFilter();

        assertThat(GitLabClusterDiscoveryCertificateBasedDeprecatedGetFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDiscoveredClustersIsCopied() {
        final GitLabDiscoveredClusters fixture =
                ClusterDiscoveryCertificateBasedDeprecatedCatalogFixtures.discoveredClusters();

        assertThat(GitLabDiscoveredClustersBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
