package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectWorkItemsListWorkItemsDiscussionsFilterTest {

    @Test
    void constructor_shouldRefuse_whenCursorIsTooLong() {
        final GitLabProjectWorkItemsListWorkItemsDiscussionsFilterBuilder builder =
                GitLabProjectWorkItemsListWorkItemsDiscussionsFilterBuilder.builder(
                                GitLabProjectWorkItemsListWorkItemsDiscussionsFilterBuilder.builder()
                                        .sort(GitLabProjectWorkItemsListWorkItemsDiscussionsSort.ASC)
                                        .activityFilter(
                                                GitLabProjectWorkItemsListWorkItemsDiscussionsActivityFilter.ALL_NOTES)
                                        .cursor("cursor")
                                        .build())
                        .cursor("x".repeat(1025));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void constructor_shouldAccept_whenCursorHasTheMaximumLength() {
        final GitLabProjectWorkItemsListWorkItemsDiscussionsFilterBuilder builder =
                GitLabProjectWorkItemsListWorkItemsDiscussionsFilterBuilder.builder(
                                GitLabProjectWorkItemsListWorkItemsDiscussionsFilterBuilder.builder()
                                        .sort(GitLabProjectWorkItemsListWorkItemsDiscussionsSort.ASC)
                                        .activityFilter(
                                                GitLabProjectWorkItemsListWorkItemsDiscussionsActivityFilter.ALL_NOTES)
                                        .cursor("cursor")
                                        .build())
                        .cursor("x".repeat(1024));

        final Throwable thrown = catchThrowable(builder::build);

        assertThat(thrown).isNull();
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectWorkItemsListWorkItemsDiscussionsFilter filter =
                GitLabProjectWorkItemsListWorkItemsDiscussionsFilterBuilder.builder()
                        .sort(GitLabProjectWorkItemsListWorkItemsDiscussionsSort.ASC)
                        .activityFilter(GitLabProjectWorkItemsListWorkItemsDiscussionsActivityFilter.ALL_NOTES)
                        .cursor("cursor")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("sort", "asc"),
                        Map.entry("activity_filter", "all_notes"),
                        Map.entry("cursor", "cursor"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectWorkItemsListWorkItemsDiscussionsFilter filter =
                GitLabProjectWorkItemsListWorkItemsDiscussionsFilterBuilder.builder()
                        .sort(GitLabProjectWorkItemsListWorkItemsDiscussionsSort.ASC)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("sort", "asc"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectWorkItemsListWorkItemsDiscussionsFilter filter =
                GitLabProjectWorkItemsListWorkItemsDiscussionsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
