package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupIntegrationsJenkinsPayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenJenkinsUrlIsNull() {
        final GitLabGroupIntegrationsJenkinsPayloadBuilder builder =
                GitLabGroupIntegrationsJenkinsPayloadBuilder.builder(
                                GroupIntegrationsCatalogFixtures.groupIntegrationsJenkinsPayload())
                        .jenkinsUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("jenkinsUrl");
    }

    @Test
    void constructor_shouldRefuseNull_whenProjectNameIsNull() {
        final GitLabGroupIntegrationsJenkinsPayloadBuilder builder =
                GitLabGroupIntegrationsJenkinsPayloadBuilder.builder(
                                GroupIntegrationsCatalogFixtures.groupIntegrationsJenkinsPayload())
                        .projectName(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectName");
    }

    @Test
    void toString_shouldMaskTheValue_whenPasswordIsACredential() {
        final GitLabGroupIntegrationsJenkinsPayload value = GitLabGroupIntegrationsJenkinsPayloadBuilder.builder(
                        GroupIntegrationsCatalogFixtures.groupIntegrationsJenkinsPayload())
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
