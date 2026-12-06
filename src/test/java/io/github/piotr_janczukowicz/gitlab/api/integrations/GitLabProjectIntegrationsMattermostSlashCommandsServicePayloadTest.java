package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectIntegrationsMattermostSlashCommandsServicePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenTokenIsNull() {
        final GitLabProjectIntegrationsMattermostSlashCommandsServicePayloadBuilder builder =
                GitLabProjectIntegrationsMattermostSlashCommandsServicePayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsMattermostSlashCommandsServicePayload())
                        .token(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("token");
    }

    @Test
    void toString_shouldMaskTheValue_whenTokenIsACredential() {
        final GitLabProjectIntegrationsMattermostSlashCommandsServicePayload value =
                GitLabProjectIntegrationsMattermostSlashCommandsServicePayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsMattermostSlashCommandsServicePayload())
                        .token("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("token=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.token()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
