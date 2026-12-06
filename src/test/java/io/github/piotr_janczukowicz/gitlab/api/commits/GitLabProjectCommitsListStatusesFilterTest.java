package io.github.piotr_janczukowicz.gitlab.api.commits;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectCommitsListStatusesFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectCommitsListStatusesFilter filter = GitLabProjectCommitsListStatusesFilterBuilder.builder()
                .ref("ref")
                .stage("stage")
                .name("name")
                .pipelineId(3_000_000_000L)
                .all(true)
                .orderBy(GitLabProjectCommitsListStatusesOrderBy.ID)
                .sort(GitLabProjectCommitsListStatusesSort.ASC)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("ref", "ref"),
                        Map.entry("stage", "stage"),
                        Map.entry("name", "name"),
                        Map.entry("pipeline_id", "3000000000"),
                        Map.entry("all", "true"),
                        Map.entry("order_by", "id"),
                        Map.entry("sort", "asc"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectCommitsListStatusesFilter filter = GitLabProjectCommitsListStatusesFilterBuilder.builder()
                .ref("ref")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("ref", "ref"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectCommitsListStatusesFilter filter = GitLabProjectCommitsListStatusesFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
