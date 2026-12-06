package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectIntegrationsJenkinsServicePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenJenkinsUrlIsNull() {
        final GitLabProjectIntegrationsJenkinsServicePayloadBuilder builder =
                GitLabProjectIntegrationsJenkinsServicePayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsJenkinsServicePayload())
                        .jenkinsUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("jenkinsUrl");
    }

    @Test
    void constructor_shouldRefuseNull_whenProjectNameIsNull() {
        final GitLabProjectIntegrationsJenkinsServicePayloadBuilder builder =
                GitLabProjectIntegrationsJenkinsServicePayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsJenkinsServicePayload())
                        .projectName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectName");
    }

    @Test
    void toString_shouldMaskTheValue_whenPasswordIsACredential() {
        final GitLabProjectIntegrationsJenkinsServicePayload value =
                GitLabProjectIntegrationsJenkinsServicePayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsJenkinsServicePayload())
                        .password("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("password=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.password()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
