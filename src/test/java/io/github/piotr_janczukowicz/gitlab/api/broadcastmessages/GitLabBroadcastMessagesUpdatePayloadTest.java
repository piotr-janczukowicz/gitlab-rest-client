package io.github.piotr_janczukowicz.gitlab.api.broadcastmessages;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabBroadcastMessagesUpdatePayloadTest {

    @Test
    void constructor_shouldCopyTargetAccessLevels_whenSourceChanges() {
        final List<GitLabBroadcastMessagesUpdateTargetAccessLevel> source =
                new ArrayList<>(List.of(GitLabBroadcastMessagesUpdateTargetAccessLevel.GUEST));
        final GitLabBroadcastMessagesUpdatePayload value = GitLabBroadcastMessagesUpdatePayloadBuilder.builder(
                        BroadcastMessagesCatalogFixtures.broadcastMessagesUpdatePayload())
                .targetAccessLevels(source)
                .build();

        source.clear();

        assertThat(value.targetAccessLevels()).isEqualTo(List.of(GitLabBroadcastMessagesUpdateTargetAccessLevel.GUEST));
    }
}
