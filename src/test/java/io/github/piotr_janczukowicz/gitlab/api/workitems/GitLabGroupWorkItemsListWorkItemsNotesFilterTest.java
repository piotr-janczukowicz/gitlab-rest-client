package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupWorkItemsListWorkItemsNotesFilterTest {

    @Test
    void constructor_shouldRefuse_whenCursorIsTooLong() {
        final GitLabGroupWorkItemsListWorkItemsNotesFilterBuilder builder =
                GitLabGroupWorkItemsListWorkItemsNotesFilterBuilder.builder(
                                GitLabGroupWorkItemsListWorkItemsNotesFilterBuilder.builder()
                                        .orderBy(GitLabGroupWorkItemsListWorkItemsNotesOrderBy.CREATED_AT)
                                        .sort(GitLabGroupWorkItemsListWorkItemsNotesSort.ASC)
                                        .activityFilter(GitLabGroupWorkItemsListWorkItemsNotesActivityFilter.ALL_NOTES)
                                        .cursor("cursor")
                                        .build())
                        .cursor("x".repeat(1025));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenCursorHasTheMaximumLength() {
        final GitLabGroupWorkItemsListWorkItemsNotesFilterBuilder builder =
                GitLabGroupWorkItemsListWorkItemsNotesFilterBuilder.builder(
                                GitLabGroupWorkItemsListWorkItemsNotesFilterBuilder.builder()
                                        .orderBy(GitLabGroupWorkItemsListWorkItemsNotesOrderBy.CREATED_AT)
                                        .sort(GitLabGroupWorkItemsListWorkItemsNotesSort.ASC)
                                        .activityFilter(GitLabGroupWorkItemsListWorkItemsNotesActivityFilter.ALL_NOTES)
                                        .cursor("cursor")
                                        .build())
                        .cursor("x".repeat(1024));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabGroupWorkItemsListWorkItemsNotesFilter filter =
                GitLabGroupWorkItemsListWorkItemsNotesFilterBuilder.builder()
                        .orderBy(GitLabGroupWorkItemsListWorkItemsNotesOrderBy.CREATED_AT)
                        .sort(GitLabGroupWorkItemsListWorkItemsNotesSort.ASC)
                        .activityFilter(GitLabGroupWorkItemsListWorkItemsNotesActivityFilter.ALL_NOTES)
                        .cursor("cursor")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("order_by", "created_at"),
                        Map.entry("sort", "asc"),
                        Map.entry("activity_filter", "all_notes"),
                        Map.entry("cursor", "cursor"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabGroupWorkItemsListWorkItemsNotesFilter filter =
                GitLabGroupWorkItemsListWorkItemsNotesFilterBuilder.builder()
                        .orderBy(GitLabGroupWorkItemsListWorkItemsNotesOrderBy.CREATED_AT)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("order_by", "created_at"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabGroupWorkItemsListWorkItemsNotesFilter filter =
                GitLabGroupWorkItemsListWorkItemsNotesFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
