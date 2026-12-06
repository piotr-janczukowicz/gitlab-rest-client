package io.github.piotr_janczukowicz.gitlab.api.notes;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectNotesListRequestsNotesFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectNotesListRequestsNotesFilter filter =
                GitLabProjectNotesListRequestsNotesFilterBuilder.builder()
                        .orderBy(GitLabProjectNotesListRequestsNotesOrderBy.CREATED_AT)
                        .sort(GitLabProjectNotesListRequestsNotesSort.ASC)
                        .activityFilter(GitLabProjectNotesListRequestsNotesActivityFilter.ALL_NOTES)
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
        final GitLabProjectNotesListRequestsNotesFilter filter =
                GitLabProjectNotesListRequestsNotesFilterBuilder.builder()
                        .orderBy(GitLabProjectNotesListRequestsNotesOrderBy.CREATED_AT)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("order_by", "created_at"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectNotesListRequestsNotesFilter filter = GitLabProjectNotesListRequestsNotesFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
