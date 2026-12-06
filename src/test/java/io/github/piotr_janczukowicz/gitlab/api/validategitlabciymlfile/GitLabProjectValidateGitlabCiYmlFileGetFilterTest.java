package io.github.piotr_janczukowicz.gitlab.api.validategitlabciymlfile;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectValidateGitlabCiYmlFileGetFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectValidateGitlabCiYmlFileGetFilter filter =
                GitLabProjectValidateGitlabCiYmlFileGetFilterBuilder.builder()
                        .sha("sha")
                        .contentRef("content_ref")
                        .dryRun(true)
                        .includeJobs(true)
                        .ref("ref")
                        .dryRunRef("dry_run_ref")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("sha", "sha"),
                        Map.entry("content_ref", "content_ref"),
                        Map.entry("dry_run", "true"),
                        Map.entry("include_jobs", "true"),
                        Map.entry("ref", "ref"),
                        Map.entry("dry_run_ref", "dry_run_ref"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectValidateGitlabCiYmlFileGetFilter filter =
                GitLabProjectValidateGitlabCiYmlFileGetFilterBuilder.builder()
                        .sha("sha")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("sha", "sha"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectValidateGitlabCiYmlFileGetFilter filter =
                GitLabProjectValidateGitlabCiYmlFileGetFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
