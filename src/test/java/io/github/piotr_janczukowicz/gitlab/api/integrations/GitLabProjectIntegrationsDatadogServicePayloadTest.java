package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectIntegrationsDatadogServicePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenApiKeyIsNull() {
        final GitLabProjectIntegrationsDatadogServicePayloadBuilder builder =
                GitLabProjectIntegrationsDatadogServicePayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsDatadogServicePayload())
                        .apiKey(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("apiKey");
    }

    @Test
    void toString_shouldMaskTheValue_whenApiKeyIsACredential() {
        final GitLabProjectIntegrationsDatadogServicePayload value =
                GitLabProjectIntegrationsDatadogServicePayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsDatadogServicePayload())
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
