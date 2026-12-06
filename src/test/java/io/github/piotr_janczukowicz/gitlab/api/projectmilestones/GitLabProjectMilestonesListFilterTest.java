package io.github.piotr_janczukowicz.gitlab.api.projectmilestones;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectMilestonesListFilterTest {

    @Test
    void constructor_shouldCopyIids_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabProjectMilestonesListFilter value = GitLabProjectMilestonesListFilterBuilder.builder(
                        GitLabProjectMilestonesListFilterBuilder.builder()
                                .state(GitLabProjectMilestonesListState.ACTIVE)
                                .iids(List.of(3_000_000_000L))
                                .title("title")
                                .search("search")
                                .searchTitle("search_title")
                                .includeParentMilestones(true)
                                .includeAncestors(true)
                                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                .containingDate(Instant.parse("2026-01-01T00:00:00Z"))
                                .startDate(Instant.parse("2026-01-01T00:00:00Z"))
                                .endDate(Instant.parse("2026-01-01T00:00:00Z"))
                                .sort(GitLabProjectMilestonesListSort.DUE_DATE_ASC)
                                .build())
                .iids(source)
                .build();

        source.clear();

        assertThat(value.iids()).isEqualTo(List.of(1L));
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectMilestonesListFilter filter = GitLabProjectMilestonesListFilterBuilder.builder()
                .state(GitLabProjectMilestonesListState.ACTIVE)
                .iids(List.of(3_000_000_000L))
                .title("title")
                .search("search")
                .searchTitle("search_title")
                .includeParentMilestones(true)
                .includeAncestors(true)
                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .containingDate(Instant.parse("2026-01-01T00:00:00Z"))
                .startDate(Instant.parse("2026-01-01T00:00:00Z"))
                .endDate(Instant.parse("2026-01-01T00:00:00Z"))
                .sort(GitLabProjectMilestonesListSort.DUE_DATE_ASC)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("state", "active"),
                        Map.entry("iids", "3000000000"),
                        Map.entry("title", "title"),
                        Map.entry("search", "search"),
                        Map.entry("search_title", "search_title"),
                        Map.entry("include_parent_milestones", "true"),
                        Map.entry("include_ancestors", "true"),
                        Map.entry("updated_before", "2026-01-01T00:00:00Z"),
                        Map.entry("updated_after", "2026-01-01T00:00:00Z"),
                        Map.entry("containing_date", "2026-01-01T00:00:00Z"),
                        Map.entry("start_date", "2026-01-01T00:00:00Z"),
                        Map.entry("end_date", "2026-01-01T00:00:00Z"),
                        Map.entry("sort", "due_date_asc"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectMilestonesListFilter filter = GitLabProjectMilestonesListFilterBuilder.builder()
                .state(GitLabProjectMilestonesListState.ACTIVE)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("state", "active"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectMilestonesListFilter filter = GitLabProjectMilestonesListFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }

    @Test
    void toQueryParameters_shouldJoinTheValues_whenIidsHasTwo() {
        final GitLabProjectMilestonesListFilter filter = GitLabProjectMilestonesListFilterBuilder.builder(
                        GitLabProjectMilestonesListFilter.empty())
                .iids(List.of(1L, 2L))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsEntry("iids", "1,2");
    }
}
