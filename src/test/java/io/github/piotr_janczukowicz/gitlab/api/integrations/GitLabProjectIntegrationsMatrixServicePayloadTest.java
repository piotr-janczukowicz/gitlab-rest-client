package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectIntegrationsMatrixServicePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenTokenIsNull() {
        final GitLabProjectIntegrationsMatrixServicePayloadBuilder builder =
                GitLabProjectIntegrationsMatrixServicePayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsMatrixServicePayload())
                        .token(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("token");
    }

    @Test
    void constructor_shouldRefuseNull_whenRoomIsNull() {
        final GitLabProjectIntegrationsMatrixServicePayloadBuilder builder =
                GitLabProjectIntegrationsMatrixServicePayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsMatrixServicePayload())
                        .room(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("room");
    }

    @Test
    void toString_shouldMaskTheValue_whenTokenIsACredential() {
        final GitLabProjectIntegrationsMatrixServicePayload value =
                GitLabProjectIntegrationsMatrixServicePayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsMatrixServicePayload())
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
