package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectIntegrationsBuildkiteServicePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectUrlIsNull() {
        final GitLabProjectIntegrationsBuildkiteServicePayloadBuilder builder =
                GitLabProjectIntegrationsBuildkiteServicePayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsBuildkiteServicePayload())
                        .projectUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectUrl");
    }

    @Test
    void constructor_shouldRefuseNull_whenTokenIsNull() {
        final GitLabProjectIntegrationsBuildkiteServicePayloadBuilder builder =
                GitLabProjectIntegrationsBuildkiteServicePayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsBuildkiteServicePayload())
                        .token(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("token");
    }

    @Test
    void toString_shouldMaskTheValue_whenTokenIsACredential() {
        final GitLabProjectIntegrationsBuildkiteServicePayload value =
                GitLabProjectIntegrationsBuildkiteServicePayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsBuildkiteServicePayload())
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
