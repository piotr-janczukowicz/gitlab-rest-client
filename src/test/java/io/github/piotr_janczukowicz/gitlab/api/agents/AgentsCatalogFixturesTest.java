package io.github.piotr_janczukowicz.gitlab.api.agents;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class AgentsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenClusterAgentTokenIsCopied() {
        final GitLabClusterAgentToken fixture = AgentsCatalogFixtures.clusterAgentToken();

        assertThat(GitLabClusterAgentTokenBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenClusterAgentTokenBasicIsCopied() {
        final GitLabClusterAgentTokenBasic fixture = AgentsCatalogFixtures.clusterAgentTokenBasic();

        assertThat(GitLabClusterAgentTokenBasicBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenClusterAgentTokenWithTokenIsCopied() {
        final GitLabClusterAgentTokenWithToken fixture = AgentsCatalogFixtures.clusterAgentTokenWithToken();

        assertThat(GitLabClusterAgentTokenWithTokenBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenClusterAgentUrlConfigurationIsCopied() {
        final GitLabClusterAgentUrlConfiguration fixture = AgentsCatalogFixtures.clusterAgentUrlConfiguration();

        assertThat(GitLabClusterAgentUrlConfigurationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectAgentsCreatePayloadIsCopied() {
        final GitLabProjectAgentsCreatePayload fixture = AgentsCatalogFixtures.projectAgentsCreatePayload();

        assertThat(GitLabProjectAgentsCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectAgentsCreateTokenPayloadIsCopied() {
        final GitLabProjectAgentsCreateTokenPayload fixture = AgentsCatalogFixtures.projectAgentsCreateTokenPayload();

        assertThat(GitLabProjectAgentsCreateTokenPayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectAgentsCreateUrlConfigurationPayloadIsCopied() {
        final GitLabProjectAgentsCreateUrlConfigurationPayload fixture =
                AgentsCatalogFixtures.projectAgentsCreateUrlConfigurationPayload();

        assertThat(GitLabProjectAgentsCreateUrlConfigurationPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
