package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupIntegrationsBuildkitePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenProjectUrlIsNull() {
        final GitLabGroupIntegrationsBuildkitePayloadBuilder builder =
                GitLabGroupIntegrationsBuildkitePayloadBuilder.builder(
                                GroupIntegrationsCatalogFixtures.groupIntegrationsBuildkitePayload())
                        .projectUrl(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("projectUrl");
    }

    @Test
    void constructor_shouldRefuseNull_whenTokenIsNull() {
        final GitLabGroupIntegrationsBuildkitePayloadBuilder builder =
                GitLabGroupIntegrationsBuildkitePayloadBuilder.builder(
                                GroupIntegrationsCatalogFixtures.groupIntegrationsBuildkitePayload())
                        .token(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("token");
    }

    @Test
    void toString_shouldMaskTheValue_whenTokenIsACredential() {
        final GitLabGroupIntegrationsBuildkitePayload value = GitLabGroupIntegrationsBuildkitePayloadBuilder.builder(
                        GroupIntegrationsCatalogFixtures.groupIntegrationsBuildkitePayload())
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
