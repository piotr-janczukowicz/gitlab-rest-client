package io.github.piotr_janczukowicz.gitlab.api.jobs;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectJobsCallArtifactsRawFilterTest {

    @Test
    void constructor_shouldRefuseNull_whenJobIsNull() {
        final GitLabProjectJobsCallArtifactsRawFilterBuilder builder =
                GitLabProjectJobsCallArtifactsRawFilterBuilder.builder(
                                GitLabProjectJobsCallArtifactsRawFilterBuilder.builder()
                                        .job("job")
                                        .jobToken("job_token")
                                        .searchRecentSuccessfulPipelines(true)
                                        .build())
                        .job(null);

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("job");
    }

    @Test
    void constructor_shouldRefuseBlank_whenJobIsBlank() {
        final GitLabProjectJobsCallArtifactsRawFilterBuilder builder =
                GitLabProjectJobsCallArtifactsRawFilterBuilder.builder(
                                GitLabProjectJobsCallArtifactsRawFilterBuilder.builder()
                                        .job("job")
                                        .jobToken("job_token")
                                        .searchRecentSuccessfulPipelines(true)
                                        .build())
                        .job(" ");

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("job");
    }

    @Test
    void toString_shouldMaskTheValue_whenJobTokenIsACredential() {
        final GitLabProjectJobsCallArtifactsRawFilter value = GitLabProjectJobsCallArtifactsRawFilterBuilder.builder(
                        GitLabProjectJobsCallArtifactsRawFilterBuilder.builder()
                                .job("job")
                                .jobToken("job_token")
                                .searchRecentSuccessfulPipelines(true)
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
        final GitLabProjectJobsCallArtifactsRawFilter filter = GitLabProjectJobsCallArtifactsRawFilterBuilder.builder()
                .job("job")
                .jobToken("job_token")
                .searchRecentSuccessfulPipelines(true)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("job", "job"),
                        Map.entry("job_token", "job_token"),
                        Map.entry("search_recent_successful_pipelines", "true"));
    }

    @Test
    void toQueryParameters_shouldHoldOnlyTheRequiredParameters_whenBuiltWithOf() {
        final GitLabProjectJobsCallArtifactsRawFilter filter = GitLabProjectJobsCallArtifactsRawFilter.of("job");

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("job", "job"));
    }
}
