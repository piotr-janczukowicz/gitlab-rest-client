package io.github.piotr_janczukowicz.gitlab.api.projectwebhooks;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class ProjectWebhooksCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenProjectHookIsCopied() {
        final GitLabProjectHook fixture = ProjectWebhooksCatalogFixtures.projectHook();

        assertThat(GitLabProjectHookBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWebhooksCreateCustomHeaderIsCopied() {
        final GitLabProjectWebhooksCreateCustomHeader fixture =
                ProjectWebhooksCatalogFixtures.projectWebhooksCreateCustomHeader();

        assertThat(GitLabProjectWebhooksCreateCustomHeaderBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWebhooksCreatePayloadIsCopied() {
        final GitLabProjectWebhooksCreatePayload fixture =
                ProjectWebhooksCatalogFixtures.projectWebhooksCreatePayload();

        assertThat(GitLabProjectWebhooksCreatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWebhooksCreateUrlVariableIsCopied() {
        final GitLabProjectWebhooksCreateUrlVariable fixture =
                ProjectWebhooksCatalogFixtures.projectWebhooksCreateUrlVariable();

        assertThat(GitLabProjectWebhooksCreateUrlVariableBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWebhooksListEventsFilterIsCopied() {
        final GitLabProjectWebhooksListEventsFilter fixture =
                ProjectWebhooksCatalogFixtures.projectWebhooksListEventsFilter();

        assertThat(GitLabProjectWebhooksListEventsFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWebhooksUpdateCustomHeaderIsCopied() {
        final GitLabProjectWebhooksUpdateCustomHeader fixture =
                ProjectWebhooksCatalogFixtures.projectWebhooksUpdateCustomHeader();

        assertThat(GitLabProjectWebhooksUpdateCustomHeaderBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWebhooksUpdateCustomHeaderPayloadIsCopied() {
        final GitLabProjectWebhooksUpdateCustomHeaderPayload fixture =
                ProjectWebhooksCatalogFixtures.projectWebhooksUpdateCustomHeaderPayload();

        assertThat(GitLabProjectWebhooksUpdateCustomHeaderPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWebhooksUpdatePayloadIsCopied() {
        final GitLabProjectWebhooksUpdatePayload fixture =
                ProjectWebhooksCatalogFixtures.projectWebhooksUpdatePayload();

        assertThat(GitLabProjectWebhooksUpdatePayloadBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWebhooksUpdateUrlVariableIsCopied() {
        final GitLabProjectWebhooksUpdateUrlVariable fixture =
                ProjectWebhooksCatalogFixtures.projectWebhooksUpdateUrlVariable();

        assertThat(GitLabProjectWebhooksUpdateUrlVariableBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWebhooksUpdateUrlVariablePayloadIsCopied() {
        final GitLabProjectWebhooksUpdateUrlVariablePayload fixture =
                ProjectWebhooksCatalogFixtures.projectWebhooksUpdateUrlVariablePayload();

        assertThat(GitLabProjectWebhooksUpdateUrlVariablePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }
}
