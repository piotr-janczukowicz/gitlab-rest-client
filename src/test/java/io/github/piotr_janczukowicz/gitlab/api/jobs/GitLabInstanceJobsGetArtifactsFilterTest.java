package io.github.piotr_janczukowicz.gitlab.api.jobs;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.SoftAssertions.assertSoftly;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabInstanceJobsGetArtifactsFilterTest {

    @Test
    void toString_shouldMaskTheValue_whenTokenIsACredential() {
        final GitLabInstanceJobsGetArtifactsFilter value = GitLabInstanceJobsGetArtifactsFilterBuilder.builder(
                        GitLabInstanceJobsGetArtifactsFilterBuilder.builder()
                                .token("token")
                                .directDownload(true)
                                .downloadMode(GitLabInstanceJobsGetArtifactsDownloadMode.PROXY)
                                .build())
                .token("s3cr3t-pr0be")
                .build();

        final String text = value.toString();

        assertSoftly(softly -> {
            softly.assertThat(text).contains("token=<redacted>");
            softly.assertThat(text).doesNotContain("s3cr3t-pr0be");
            softly.assertThat(value.token()).isEqualTo("s3cr3t-pr0be");
        });
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabInstanceJobsGetArtifactsFilter filter = GitLabInstanceJobsGetArtifactsFilterBuilder.builder()
                .token("token")
                .directDownload(true)
                .downloadMode(GitLabInstanceJobsGetArtifactsDownloadMode.PROXY)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("token", "token"),
                        Map.entry("direct_download", "true"),
                        Map.entry("download_mode", "proxy"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabInstanceJobsGetArtifactsFilter filter = GitLabInstanceJobsGetArtifactsFilterBuilder.builder()
                .token("token")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("token", "token"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabInstanceJobsGetArtifactsFilter filter = GitLabInstanceJobsGetArtifactsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
