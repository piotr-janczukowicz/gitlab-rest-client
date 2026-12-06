package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectIntegrationsJenkinsPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenJenkinsUrlIsNull() {
        final GitLabProjectIntegrationsJenkinsPayloadBuilder builder =
                GitLabProjectIntegrationsJenkinsPayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsJenkinsPayload())
                        .jenkinsUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("jenkinsUrl");
    }

    @Test
    void constructor_shouldRefuseNull_whenProjectNameIsNull() {
        final GitLabProjectIntegrationsJenkinsPayloadBuilder builder =
                GitLabProjectIntegrationsJenkinsPayloadBuilder.builder(
                                IntegrationsCatalogFixtures.projectIntegrationsJenkinsPayload())
                        .projectName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectName");
    }

    @Test
    void toString_shouldMaskTheValue_whenPasswordIsACredential() {
        final GitLabProjectIntegrationsJenkinsPayload value = GitLabProjectIntegrationsJenkinsPayloadBuilder.builder(
                        IntegrationsCatalogFixtures.projectIntegrationsJenkinsPayload())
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
