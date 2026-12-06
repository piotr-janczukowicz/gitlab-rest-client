package io.github.piotr_janczukowicz.gitlab.api.groupwebhooks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupWebhooksUpdatePayloadTest {

    @Test
    void constructor_shouldCopyUrlVariables_whenSourceChanges() {
        final List<GitLabGroupWebhooksUpdateUrlVariable> source =
                new ArrayList<>(List.of(GroupWebhooksCatalogFixtures.groupWebhooksUpdateUrlVariable()));
        final GitLabGroupWebhooksUpdatePayload value = GitLabGroupWebhooksUpdatePayloadBuilder.builder(
                        GroupWebhooksCatalogFixtures.groupWebhooksUpdatePayload())
                .urlVariables(source)
                .build();

        source.clear();

        assertThat(value.urlVariables())
                .isEqualTo(List.of(GroupWebhooksCatalogFixtures.groupWebhooksUpdateUrlVariable()));
    }

    @Test
    void constructor_shouldCopyCustomHeaders_whenSourceChanges() {
        final List<GitLabGroupWebhooksUpdateCustomHeader> source =
                new ArrayList<>(List.of(GroupWebhooksCatalogFixtures.groupWebhooksUpdateCustomHeader()));
        final GitLabGroupWebhooksUpdatePayload value = GitLabGroupWebhooksUpdatePayloadBuilder.builder(
                        GroupWebhooksCatalogFixtures.groupWebhooksUpdatePayload())
                .customHeaders(source)
                .build();

        source.clear();

        assertThat(value.customHeaders())
                .isEqualTo(List.of(GroupWebhooksCatalogFixtures.groupWebhooksUpdateCustomHeader()));
    }

    @Test
    void toString_shouldMaskTheValue_whenTokenIsACredential() {
        final GitLabGroupWebhooksUpdatePayload value = GitLabGroupWebhooksUpdatePayloadBuilder.builder(
                        GroupWebhooksCatalogFixtures.groupWebhooksUpdatePayload())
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
        final GitLabGroupWebhooksUpdatePayload value = GitLabGroupWebhooksUpdatePayloadBuilder.builder(
                        GroupWebhooksCatalogFixtures.groupWebhooksUpdatePayload())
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
