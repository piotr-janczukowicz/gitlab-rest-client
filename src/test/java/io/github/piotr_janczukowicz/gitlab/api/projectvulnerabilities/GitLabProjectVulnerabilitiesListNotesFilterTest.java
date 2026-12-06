package io.github.piotr_janczukowicz.gitlab.api.projectvulnerabilities;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectVulnerabilitiesListNotesFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectVulnerabilitiesListNotesFilter filter =
                GitLabProjectVulnerabilitiesListNotesFilterBuilder.builder()
                        .orderBy(GitLabProjectVulnerabilitiesListNotesOrderBy.CREATED_AT)
                        .sort(GitLabProjectVulnerabilitiesListNotesSort.ASC)
                        .activityFilter(GitLabProjectVulnerabilitiesListNotesActivityFilter.ALL_NOTES)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("order_by", "created_at"),
                        Map.entry("sort", "asc"),
                        Map.entry("activity_filter", "all_notes"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectVulnerabilitiesListNotesFilter filter =
                GitLabProjectVulnerabilitiesListNotesFilterBuilder.builder()
                        .orderBy(GitLabProjectVulnerabilitiesListNotesOrderBy.CREATED_AT)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("order_by", "created_at"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectVulnerabilitiesListNotesFilter filter = GitLabProjectVulnerabilitiesListNotesFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
