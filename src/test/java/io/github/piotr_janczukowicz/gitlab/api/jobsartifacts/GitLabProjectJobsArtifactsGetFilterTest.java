package io.github.piotr_janczukowicz.gitlab.api.jobsartifacts;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectJobsArtifactsGetFilterTest {

    @Test
    void toString_shouldMaskTheValue_whenJobTokenIsACredential() {
        final GitLabProjectJobsArtifactsGetFilter value = GitLabProjectJobsArtifactsGetFilterBuilder.builder(
                        GitLabProjectJobsArtifactsGetFilterBuilder.builder()
                                .fileType(GitLabProjectJobsArtifactsGetFileType.ACCESSIBILITY)
                                .jobToken("job_token")
                                .downloadMode(GitLabProjectJobsArtifactsGetDownloadMode.PROXY)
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
        final GitLabProjectJobsArtifactsGetFilter filter = GitLabProjectJobsArtifactsGetFilterBuilder.builder()
                .fileType(GitLabProjectJobsArtifactsGetFileType.ACCESSIBILITY)
                .jobToken("job_token")
                .downloadMode(GitLabProjectJobsArtifactsGetDownloadMode.PROXY)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("file_type", "accessibility"),
                        Map.entry("job_token", "job_token"),
                        Map.entry("download_mode", "proxy"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectJobsArtifactsGetFilter filter = GitLabProjectJobsArtifactsGetFilterBuilder.builder()
                .fileType(GitLabProjectJobsArtifactsGetFileType.ACCESSIBILITY)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("file_type", "accessibility"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectJobsArtifactsGetFilter filter = GitLabProjectJobsArtifactsGetFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
