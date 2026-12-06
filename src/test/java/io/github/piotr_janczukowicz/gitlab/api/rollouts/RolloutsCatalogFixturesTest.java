package io.github.piotr_janczukowicz.gitlab.api.rollouts;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class RolloutsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenCdRolloutIsCopied() {
        final GitLabCdRollout fixture = RolloutsCatalogFixtures.cdRollout();

        assertThat(GitLabCdRolloutBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRolloutsCreateChannelTokenIsCopied() {
        final GitLabRolloutsCreateChannelToken fixture = RolloutsCatalogFixtures.rolloutsCreateChannelToken();

        assertThat(GitLabRolloutsCreateChannelTokenBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRolloutsCreateDataIsCopied() {
        final GitLabRolloutsCreateData fixture = RolloutsCatalogFixtures.rolloutsCreateData();

        assertThat(GitLabRolloutsCreateDataBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenRolloutsCreatePayloadIsCopied() {
        final GitLabRolloutsCreatePayload fixture = RolloutsCatalogFixtures.rolloutsCreatePayload();

        assertThat(GitLabRolloutsCreatePayloadBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
