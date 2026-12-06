package io.github.piotr_janczukowicz.gitlab.api.activecontext;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ActiveContextCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenActiveContextActivateConnectionPayloadIsCopied() {
        final GitLabActiveContextActivateConnectionPayload fixture =
                ActiveContextCatalogFixtures.activeContextActivateConnectionPayload();

        assertThat(GitLabActiveContextActivateConnectionPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActiveContextDeactivateConnectionPayloadIsCopied() {
        final GitLabActiveContextDeactivateConnectionPayload fixture =
                ActiveContextCatalogFixtures.activeContextDeactivateConnectionPayload();

        assertThat(GitLabActiveContextDeactivateConnectionPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActiveContextReplayDeadQueuePayloadIsCopied() {
        final GitLabActiveContextReplayDeadQueuePayload fixture =
                ActiveContextCatalogFixtures.activeContextReplayDeadQueuePayload();

        assertThat(GitLabActiveContextReplayDeadQueuePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActiveContextUpdateCodeEnabledNamespacePayloadIsCopied() {
        final GitLabActiveContextUpdateCodeEnabledNamespacePayload fixture =
                ActiveContextCatalogFixtures.activeContextUpdateCodeEnabledNamespacePayload();

        assertThat(GitLabActiveContextUpdateCodeEnabledNamespacePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenActiveContextUpdateCollectionPayloadIsCopied() {
        final GitLabActiveContextUpdateCollectionPayload fixture =
                ActiveContextCatalogFixtures.activeContextUpdateCollectionPayload();

        assertThat(GitLabActiveContextUpdateCollectionPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiActiveContextCodeEnabledNamespaceIsCopied() {
        final GitLabAiActiveContextCodeEnabledNamespace fixture =
                ActiveContextCatalogFixtures.aiActiveContextCodeEnabledNamespace();

        assertThat(GitLabAiActiveContextCodeEnabledNamespaceBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiActiveContextCollectionIsCopied() {
        final GitLabAiActiveContextCollection fixture = ActiveContextCatalogFixtures.aiActiveContextCollection();

        assertThat(GitLabAiActiveContextCollectionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenAiActiveContextConnectionIsCopied() {
        final GitLabAiActiveContextConnection fixture = ActiveContextCatalogFixtures.aiActiveContextConnection();

        assertThat(GitLabAiActiveContextConnectionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }
}
