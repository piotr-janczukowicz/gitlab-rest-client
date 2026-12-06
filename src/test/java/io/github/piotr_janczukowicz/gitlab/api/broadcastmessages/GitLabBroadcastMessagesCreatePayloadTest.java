package io.github.piotr_janczukowicz.gitlab.api.broadcastmessages;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabBroadcastMessagesCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenMessageIsNull() {
        final GitLabBroadcastMessagesCreatePayloadBuilder builder = GitLabBroadcastMessagesCreatePayloadBuilder.builder(
                        BroadcastMessagesCatalogFixtures.broadcastMessagesCreatePayload())
                .message(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("message");
    }

    @Test
    void constructor_shouldCopyTargetAccessLevels_whenSourceChanges() {
        final List<GitLabBroadcastMessagesCreateTargetAccessLevel> source =
                new ArrayList<>(List.of(GitLabBroadcastMessagesCreateTargetAccessLevel.GUEST));
        final GitLabBroadcastMessagesCreatePayload value = GitLabBroadcastMessagesCreatePayloadBuilder.builder(
                        BroadcastMessagesCatalogFixtures.broadcastMessagesCreatePayload())
                .targetAccessLevels(source)
                .build();

        source.clear();

        assertThat(value.targetAccessLevels()).isEqualTo(List.of(GitLabBroadcastMessagesCreateTargetAccessLevel.GUEST));
    }
}
