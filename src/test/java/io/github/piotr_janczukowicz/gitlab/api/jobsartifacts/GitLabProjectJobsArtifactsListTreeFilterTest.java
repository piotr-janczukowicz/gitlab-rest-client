package io.github.piotr_janczukowicz.gitlab.api.jobsartifacts;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectJobsArtifactsListTreeFilterTest {

    @Test
    void toString_shouldMaskTheValue_whenJobTokenIsACredential() {
        final GitLabProjectJobsArtifactsListTreeFilter value = GitLabProjectJobsArtifactsListTreeFilterBuilder.builder(
                        GitLabProjectJobsArtifactsListTreeFilterBuilder.builder()
                                .path("path")
                                .recursive(true)
                                .jobToken("job_token")
                                .build())
                .jobToken("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("jobToken=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.jobToken()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectJobsArtifactsListTreeFilter filter =
                GitLabProjectJobsArtifactsListTreeFilterBuilder.builder()
                        .path("path")
                        .recursive(true)
                        .jobToken("job_token")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("path", "path"), Map.entry("recursive", "true"), Map.entry("job_token", "job_token"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectJobsArtifactsListTreeFilter filter =
                GitLabProjectJobsArtifactsListTreeFilterBuilder.builder()
                        .path("path")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("path", "path"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectJobsArtifactsListTreeFilter filter = GitLabProjectJobsArtifactsListTreeFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
