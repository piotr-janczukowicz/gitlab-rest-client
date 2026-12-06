package io.github.piotr_janczukowicz.gitlab.api.projectclusters;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectClustersCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenClusterProjectIsCopied() {
        final GitLabClusterProject fixture = ProjectClustersCatalogFixtures.clusterProject();

        assertThat(GitLabClusterProjectBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectClusterUserCreatePayloadIsCopied() {
        final GitLabProjectClusterUserCreatePayload fixture =
                ProjectClustersCatalogFixtures.projectClusterUserCreatePayload();

        assertThat(GitLabProjectClusterUserCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectClusterUserCreatePlatformKubernetesAttributesIsCopied() {
        final GitLabProjectClusterUserCreatePlatformKubernetesAttributes fixture =
                ProjectClustersCatalogFixtures.projectClusterUserCreatePlatformKubernetesAttributes();

        assertThat(GitLabProjectClusterUserCreatePlatformKubernetesAttributesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectClustersUpdatePayloadIsCopied() {
        final GitLabProjectClustersUpdatePayload fixture =
                ProjectClustersCatalogFixtures.projectClustersUpdatePayload();

        assertThat(GitLabProjectClustersUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectClustersUpdatePlatformKubernetesAttributesIsCopied() {
        final GitLabProjectClustersUpdatePlatformKubernetesAttributes fixture =
                ProjectClustersCatalogFixtures.projectClustersUpdatePlatformKubernetesAttributes();

        assertThat(GitLabProjectClustersUpdatePlatformKubernetesAttributesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
