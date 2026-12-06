package io.github.piotr_janczukowicz.gitlab.api.clusterdiscoverycertificatebaseddeprecated;

import java.util.Map;

public final class ClusterDiscoveryCertificateBasedDeprecatedCatalogFixtures {

    private ClusterDiscoveryCertificateBasedDeprecatedCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabClusterDiscoveryCertificateBasedDeprecatedGetFilter
            clusterDiscoveryCertificateBasedDeprecatedGetFilter() {
        return GitLabClusterDiscoveryCertificateBasedDeprecatedGetFilterBuilder.builder()
                .groupId(3_000_000_000L)
                .build();
    }

    public static GitLabDiscoveredClusters discoveredClusters() {
        return GitLabDiscoveredClustersBuilder.builder()
                .groups(Map.of("key", "value"))
                .projects(Map.of("key", "value"))
                .build();
    }
}
