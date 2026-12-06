package io.github.piotr_janczukowicz.gitlab.api.deploytokens;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DeployTokensCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenDeployTokenIsCopied() {
        final GitLabDeployToken fixture = DeployTokensCatalogFixtures.deployToken();

        assertThat(GitLabDeployTokenBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDeployTokenWithTokenIsCopied() {
        final GitLabDeployTokenWithToken fixture = DeployTokensCatalogFixtures.deployTokenWithToken();

        assertThat(GitLabDeployTokenWithTokenBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupDeployTokensCreatePayloadIsCopied() {
        final GitLabGroupDeployTokensCreatePayload fixture =
                DeployTokensCatalogFixtures.groupDeployTokensCreatePayload();

        assertThat(GitLabGroupDeployTokensCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupDeployTokensListFilterIsCopied() {
        final GitLabGroupDeployTokensListFilter fixture = DeployTokensCatalogFixtures.groupDeployTokensListFilter();

        assertThat(GitLabGroupDeployTokensListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceDeployTokensListFilterIsCopied() {
        final GitLabInstanceDeployTokensListFilter fixture =
                DeployTokensCatalogFixtures.instanceDeployTokensListFilter();

        assertThat(GitLabInstanceDeployTokensListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDeployTokensCreatePayloadIsCopied() {
        final GitLabProjectDeployTokensCreatePayload fixture =
                DeployTokensCatalogFixtures.projectDeployTokensCreatePayload();

        assertThat(GitLabProjectDeployTokensCreatePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectDeployTokensListFilterIsCopied() {
        final GitLabProjectDeployTokensListFilter fixture = DeployTokensCatalogFixtures.projectDeployTokensListFilter();

        assertThat(GitLabProjectDeployTokensListFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
