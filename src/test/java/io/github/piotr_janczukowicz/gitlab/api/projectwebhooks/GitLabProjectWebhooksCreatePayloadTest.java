package io.github.piotr_janczukowicz.gitlab.api.projectwebhooks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectWebhooksCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenUrlIsNull() {
        final GitLabProjectWebhooksCreatePayloadBuilder builder = GitLabProjectWebhooksCreatePayloadBuilder.builder(
                        ProjectWebhooksCatalogFixtures.projectWebhooksCreatePayload())
                .url(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("url");
    }

    @Test
    void constructor_shouldCopyUrlVariables_whenSourceChanges() {
        final List<GitLabProjectWebhooksCreateUrlVariable> source =
                new ArrayList<>(List.of(ProjectWebhooksCatalogFixtures.projectWebhooksCreateUrlVariable()));
        final GitLabProjectWebhooksCreatePayload value = GitLabProjectWebhooksCreatePayloadBuilder.builder(
                        ProjectWebhooksCatalogFixtures.projectWebhooksCreatePayload())
                .urlVariables(source)
                .build();

        source.clear();

        assertThat(value.urlVariables())
                .isEqualTo(List.of(ProjectWebhooksCatalogFixtures.projectWebhooksCreateUrlVariable()));
    }

    @Test
    void constructor_shouldCopyCustomHeaders_whenSourceChanges() {
        final List<GitLabProjectWebhooksCreateCustomHeader> source =
                new ArrayList<>(List.of(ProjectWebhooksCatalogFixtures.projectWebhooksCreateCustomHeader()));
        final GitLabProjectWebhooksCreatePayload value = GitLabProjectWebhooksCreatePayloadBuilder.builder(
                        ProjectWebhooksCatalogFixtures.projectWebhooksCreatePayload())
                .customHeaders(source)
                .build();

        source.clear();

        assertThat(value.customHeaders())
                .isEqualTo(List.of(ProjectWebhooksCatalogFixtures.projectWebhooksCreateCustomHeader()));
    }

    @Test
    void toString_shouldMaskTheValue_whenTokenIsACredential() {
        final GitLabProjectWebhooksCreatePayload value = GitLabProjectWebhooksCreatePayloadBuilder.builder(
                        ProjectWebhooksCatalogFixtures.projectWebhooksCreatePayload())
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
        final GitLabProjectWebhooksCreatePayload value = GitLabProjectWebhooksCreatePayloadBuilder.builder(
                        ProjectWebhooksCatalogFixtures.projectWebhooksCreatePayload())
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
