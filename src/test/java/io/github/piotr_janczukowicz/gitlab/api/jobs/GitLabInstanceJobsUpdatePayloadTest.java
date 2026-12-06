package io.github.piotr_janczukowicz.gitlab.api.jobs;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabInstanceJobsUpdatePayloadTest {

    @Test
    void constructor_shouldRefuseNull_whenTokenIsNull() {
        final GitLabInstanceJobsUpdatePayloadBuilder builder = GitLabInstanceJobsUpdatePayloadBuilder.builder(
                        JobsCatalogFixtures.instanceJobsUpdatePayload())
                .token(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("token");
    }

    @Test
    void constructor_shouldRefuse_whenRuntimeEnvironmentKeyIsTooLong() {
        final GitLabInstanceJobsUpdatePayloadBuilder builder = GitLabInstanceJobsUpdatePayloadBuilder.builder(
                        JobsCatalogFixtures.instanceJobsUpdatePayload())
                .runtimeEnvironmentKey("x".repeat(513));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenRuntimeEnvironmentKeyHasTheMaximumLength() {
        final GitLabInstanceJobsUpdatePayloadBuilder builder = GitLabInstanceJobsUpdatePayloadBuilder.builder(
                        JobsCatalogFixtures.instanceJobsUpdatePayload())
                .runtimeEnvironmentKey("x".repeat(512));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toString_shouldMaskTheValue_whenTokenIsACredential() {
        final GitLabInstanceJobsUpdatePayload value = GitLabInstanceJobsUpdatePayloadBuilder.builder(
                        JobsCatalogFixtures.instanceJobsUpdatePayload())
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
