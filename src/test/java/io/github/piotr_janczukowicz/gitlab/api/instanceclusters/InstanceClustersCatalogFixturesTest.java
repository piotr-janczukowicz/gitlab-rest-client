package io.github.piotr_janczukowicz.gitlab.api.instanceclusters;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class InstanceClustersCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenInstanceClustersAddPayloadIsCopied() {
        final GitLabInstanceClustersAddPayload fixture = InstanceClustersCatalogFixtures.instanceClustersAddPayload();

        assertThat(GitLabInstanceClustersAddPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceClustersAddPlatformKubernetesAttributesIsCopied() {
        final GitLabInstanceClustersAddPlatformKubernetesAttributes fixture =
                InstanceClustersCatalogFixtures.instanceClustersAddPlatformKubernetesAttributes();

        assertThat(GitLabInstanceClustersAddPlatformKubernetesAttributesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceClustersUpdatePayloadIsCopied() {
        final GitLabInstanceClustersUpdatePayload fixture =
                InstanceClustersCatalogFixtures.instanceClustersUpdatePayload();

        assertThat(GitLabInstanceClustersUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceClustersUpdatePlatformKubernetesAttributesIsCopied() {
        final GitLabInstanceClustersUpdatePlatformKubernetesAttributes fixture =
                InstanceClustersCatalogFixtures.instanceClustersUpdatePlatformKubernetesAttributes();

        assertThat(GitLabInstanceClustersUpdatePlatformKubernetesAttributesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
