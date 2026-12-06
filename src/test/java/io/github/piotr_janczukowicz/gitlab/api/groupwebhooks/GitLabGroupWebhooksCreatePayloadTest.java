package io.github.piotr_janczukowicz.gitlab.api.groupwebhooks;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupWebhooksCreatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenUrlIsNull() {
        final GitLabGroupWebhooksCreatePayloadBuilder builder = GitLabGroupWebhooksCreatePayloadBuilder.builder(
                        GroupWebhooksCatalogFixtures.groupWebhooksCreatePayload())
                .url(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("url");
    }

    @Test
    void constructor_shouldCopyUrlVariables_whenSourceChanges() {
        final List<GitLabGroupWebhooksCreateUrlVariable> source =
                new ArrayList<>(List.of(GroupWebhooksCatalogFixtures.groupWebhooksCreateUrlVariable()));
        final GitLabGroupWebhooksCreatePayload value = GitLabGroupWebhooksCreatePayloadBuilder.builder(
                        GroupWebhooksCatalogFixtures.groupWebhooksCreatePayload())
                .urlVariables(source)
                .build();

        source.clear();

        assertThat(value.urlVariables())
                .isEqualTo(List.of(GroupWebhooksCatalogFixtures.groupWebhooksCreateUrlVariable()));
    }

    @Test
    void constructor_shouldCopyCustomHeaders_whenSourceChanges() {
        final List<GitLabGroupWebhooksCreateCustomHeader> source =
                new ArrayList<>(List.of(GroupWebhooksCatalogFixtures.groupWebhooksCreateCustomHeader()));
        final GitLabGroupWebhooksCreatePayload value = GitLabGroupWebhooksCreatePayloadBuilder.builder(
                        GroupWebhooksCatalogFixtures.groupWebhooksCreatePayload())
                .customHeaders(source)
                .build();

        source.clear();

        assertThat(value.customHeaders())
                .isEqualTo(List.of(GroupWebhooksCatalogFixtures.groupWebhooksCreateCustomHeader()));
    }

    @Test
    void toString_shouldMaskTheValue_whenTokenIsACredential() {
        final GitLabGroupWebhooksCreatePayload value = GitLabGroupWebhooksCreatePayloadBuilder.builder(
                        GroupWebhooksCatalogFixtures.groupWebhooksCreatePayload())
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
        final GitLabGroupWebhooksCreatePayload value = GitLabGroupWebhooksCreatePayloadBuilder.builder(
                        GroupWebhooksCatalogFixtures.groupWebhooksCreatePayload())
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
