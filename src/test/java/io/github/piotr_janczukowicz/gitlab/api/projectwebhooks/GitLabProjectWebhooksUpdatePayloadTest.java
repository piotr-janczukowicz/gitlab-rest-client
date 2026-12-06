package io.github.piotr_janczukowicz.gitlab.api.projectwebhooks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectWebhooksUpdatePayloadTest {

    @Test
    void constructor_shouldCopyUrlVariables_whenSourceChanges() {
        final List<GitLabProjectWebhooksUpdateUrlVariable> source =
                new ArrayList<>(List.of(ProjectWebhooksCatalogFixtures.projectWebhooksUpdateUrlVariable()));
        final GitLabProjectWebhooksUpdatePayload value = GitLabProjectWebhooksUpdatePayloadBuilder.builder(
                        ProjectWebhooksCatalogFixtures.projectWebhooksUpdatePayload())
                .urlVariables(source)
                .build();

        source.clear();

        assertThat(value.urlVariables())
                .isEqualTo(List.of(ProjectWebhooksCatalogFixtures.projectWebhooksUpdateUrlVariable()));
    }

    @Test
    void constructor_shouldCopyCustomHeaders_whenSourceChanges() {
        final List<GitLabProjectWebhooksUpdateCustomHeader> source =
                new ArrayList<>(List.of(ProjectWebhooksCatalogFixtures.projectWebhooksUpdateCustomHeader()));
        final GitLabProjectWebhooksUpdatePayload value = GitLabProjectWebhooksUpdatePayloadBuilder.builder(
                        ProjectWebhooksCatalogFixtures.projectWebhooksUpdatePayload())
                .customHeaders(source)
                .build();

        source.clear();

        assertThat(value.customHeaders())
                .isEqualTo(List.of(ProjectWebhooksCatalogFixtures.projectWebhooksUpdateCustomHeader()));
    }

    @Test
    void toString_shouldMaskTheValue_whenTokenIsACredential() {
        final GitLabProjectWebhooksUpdatePayload value = GitLabProjectWebhooksUpdatePayloadBuilder.builder(
                        ProjectWebhooksCatalogFixtures.projectWebhooksUpdatePayload())
                .token("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("token=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.token()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toString_shouldMaskTheValue_whenSigningTokenIsACredential() {
        final GitLabProjectWebhooksUpdatePayload value = GitLabProjectWebhooksUpdatePayloadBuilder.builder(
                        ProjectWebhooksCatalogFixtures.projectWebhooksUpdatePayload())
                .signingToken("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("signingToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.signingToken()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
