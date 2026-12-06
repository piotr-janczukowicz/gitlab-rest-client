package io.github.piotr_janczukowicz.gitlab.api.broadcastmessages;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class BroadcastMessagesCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenBroadcastMessagesCreatePayloadIsCopied() {
        final GitLabBroadcastMessagesCreatePayload fixture =
                BroadcastMessagesCatalogFixtures.broadcastMessagesCreatePayload();

        assertThat(GitLabBroadcastMessagesCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenBroadcastMessagesUpdatePayloadIsCopied() {
        final GitLabBroadcastMessagesUpdatePayload fixture =
                BroadcastMessagesCatalogFixtures.broadcastMessagesUpdatePayload();

        assertThat(GitLabBroadcastMessagesUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenSystemBroadcastMessageIsCopied() {
        final GitLabSystemBroadcastMessage fixture = BroadcastMessagesCatalogFixtures.systemBroadcastMessage();

        assertThat(GitLabSystemBroadcastMessageBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
