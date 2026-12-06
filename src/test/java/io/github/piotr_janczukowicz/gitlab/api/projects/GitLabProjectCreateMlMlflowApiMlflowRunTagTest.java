package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectCreateMlMlflowApiMlflowRunTagTest {

    @Test
    void constructor_shouldRefuseNull_whenKeyIsNull() {
        final GitLabProjectCreateMlMlflowApiMlflowRunTagBuilder builder =
                GitLabProjectCreateMlMlflowApiMlflowRunTagBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowRunTag())
                        .key(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("key");
    }

    @Test
    void toString_shouldMaskTheValue_whenValueIsACredential() {
        final GitLabProjectCreateMlMlflowApiMlflowRunTag value =
                GitLabProjectCreateMlMlflowApiMlflowRunTagBuilder.builder(
                                ProjectsCatalogFixtures.projectCreateMlMlflowApiMlflowRunTag())
                        .value("s3cr3t-pr0be")
                        .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("value=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.value()).isEqualTo("s3cr3t-pr0be");
        });
    }
}
