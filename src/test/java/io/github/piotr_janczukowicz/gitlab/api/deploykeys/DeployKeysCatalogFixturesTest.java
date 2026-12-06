package io.github.piotr_janczukowicz.gitlab.api.deploykeys;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DeployKeysCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenDeployKeysProjectIsCopied() {
        final GitLabDeployKeysProject fixture = DeployKeysCatalogFixtures.deployKeysProject();

        assertThat(GitLabDeployKeysProjectBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceDeployKeysCreatePayloadIsCopied() {
        final GitLabInstanceDeployKeysCreatePayload fixture =
                DeployKeysCatalogFixtures.instanceDeployKeysCreatePayload();

        assertThat(GitLabInstanceDeployKeysCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceDeployKeysListFilterIsCopied() {
        final GitLabInstanceDeployKeysListFilter fixture = DeployKeysCatalogFixtures.instanceDeployKeysListFilter();

        assertThat(GitLabInstanceDeployKeysListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDeployKeysCreatePayloadIsCopied() {
        final GitLabProjectDeployKeysCreatePayload fixture = DeployKeysCatalogFixtures.projectDeployKeysCreatePayload();

        assertThat(GitLabProjectDeployKeysCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDeployKeysUpdatePayloadIsCopied() {
        final GitLabProjectDeployKeysUpdatePayload fixture = DeployKeysCatalogFixtures.projectDeployKeysUpdatePayload();

        assertThat(GitLabProjectDeployKeysUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
