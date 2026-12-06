package io.github.piotr_janczukowicz.gitlab.api.groupwebhooks;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GroupWebhooksCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupHookIsCopied() {
        final GitLabGroupHook fixture = GroupWebhooksCatalogFixtures.groupHook();

        assertThat(GitLabGroupHookBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWebhooksCreateCustomHeaderIsCopied() {
        final GitLabGroupWebhooksCreateCustomHeader fixture =
                GroupWebhooksCatalogFixtures.groupWebhooksCreateCustomHeader();

        assertThat(GitLabGroupWebhooksCreateCustomHeaderBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWebhooksCreatePayloadIsCopied() {
        final GitLabGroupWebhooksCreatePayload fixture = GroupWebhooksCatalogFixtures.groupWebhooksCreatePayload();

        assertThat(GitLabGroupWebhooksCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWebhooksCreateUrlVariableIsCopied() {
        final GitLabGroupWebhooksCreateUrlVariable fixture =
                GroupWebhooksCatalogFixtures.groupWebhooksCreateUrlVariable();

        assertThat(GitLabGroupWebhooksCreateUrlVariableBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWebhooksListEventsFilterIsCopied() {
        final GitLabGroupWebhooksListEventsFilter fixture =
                GroupWebhooksCatalogFixtures.groupWebhooksListEventsFilter();

        assertThat(GitLabGroupWebhooksListEventsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWebhooksUpdateCustomHeaderIsCopied() {
        final GitLabGroupWebhooksUpdateCustomHeader fixture =
                GroupWebhooksCatalogFixtures.groupWebhooksUpdateCustomHeader();

        assertThat(GitLabGroupWebhooksUpdateCustomHeaderBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWebhooksUpdateCustomHeaderPayloadIsCopied() {
        final GitLabGroupWebhooksUpdateCustomHeaderPayload fixture =
                GroupWebhooksCatalogFixtures.groupWebhooksUpdateCustomHeaderPayload();

        assertThat(GitLabGroupWebhooksUpdateCustomHeaderPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWebhooksUpdatePayloadIsCopied() {
        final GitLabGroupWebhooksUpdatePayload fixture = GroupWebhooksCatalogFixtures.groupWebhooksUpdatePayload();

        assertThat(GitLabGroupWebhooksUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWebhooksUpdateUrlVariableIsCopied() {
        final GitLabGroupWebhooksUpdateUrlVariable fixture =
                GroupWebhooksCatalogFixtures.groupWebhooksUpdateUrlVariable();

        assertThat(GitLabGroupWebhooksUpdateUrlVariableBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWebhooksUpdateUrlVariablePayloadIsCopied() {
        final GitLabGroupWebhooksUpdateUrlVariablePayload fixture =
                GroupWebhooksCatalogFixtures.groupWebhooksUpdateUrlVariablePayload();

        assertThat(GitLabGroupWebhooksUpdateUrlVariablePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
