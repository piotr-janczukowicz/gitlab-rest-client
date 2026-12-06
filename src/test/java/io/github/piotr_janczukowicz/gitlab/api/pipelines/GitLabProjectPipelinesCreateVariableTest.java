package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectPipelinesCreateVariableTest {

    @Test
    void toString_shouldMaskTheValue_whenValueIsACredential() {
        final GitLabProjectPipelinesCreateVariable value = GitLabProjectPipelinesCreateVariableBuilder.builder(
                        PipelinesCatalogFixtures.projectPipelinesCreateVariable())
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
