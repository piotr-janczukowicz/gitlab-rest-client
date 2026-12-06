package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupIntegrationsDatadogPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenApiKeyIsNull() {
        final GitLabGroupIntegrationsDatadogPayloadBuilder builder =
                GitLabGroupIntegrationsDatadogPayloadBuilder.builder(
                                GroupIntegrationsCatalogFixtures.groupIntegrationsDatadogPayload())
                        .apiKey(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("apiKey");
    }

    @Test
    void toString_shouldMaskTheValue_whenApiKeyIsACredential() {
        final GitLabGroupIntegrationsDatadogPayload value = GitLabGroupIntegrationsDatadogPayloadBuilder.builder(
                        GroupIntegrationsCatalogFixtures.groupIntegrationsDatadogPayload())
                .apiKey("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("apiKey=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.apiKey()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
