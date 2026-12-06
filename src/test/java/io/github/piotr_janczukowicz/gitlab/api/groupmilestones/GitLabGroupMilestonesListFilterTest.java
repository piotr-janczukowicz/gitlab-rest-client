package io.github.piotr_janczukowicz.gitlab.api.groupmilestones;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupMilestonesListFilterTest {

    @Test
    void constructor_shouldCopyIids_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabGroupMilestonesListFilter value = GitLabGroupMilestonesListFilterBuilder.builder(
                        GitLabGroupMilestonesListFilterBuilder.builder()
                                .state(GitLabGroupMilestonesListState.ACTIVE)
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
                                .sort(GitLabGroupMilestonesListSort.DUE_DATE_ASC)
                                .includeDescendants(true)
                                .build())
                .iids(source)
                .build();

        source.clear();

        assertThat(value.iids()).isEqualTo(List.of(1L));
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabGroupMilestonesListFilter filter = GitLabGroupMilestonesListFilterBuilder.builder()
                .state(GitLabGroupMilestonesListState.ACTIVE)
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
                .sort(GitLabGroupMilestonesListSort.DUE_DATE_ASC)
                .includeDescendants(true)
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
                        Map.entry("sort", "due_date_asc"),
                        Map.entry("include_descendants", "true"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabGroupMilestonesListFilter filter = GitLabGroupMilestonesListFilterBuilder.builder()
                .state(GitLabGroupMilestonesListState.ACTIVE)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("state", "active"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabGroupMilestonesListFilter filter = GitLabGroupMilestonesListFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }

    @Test
    void toQueryParameters_shouldJoinTheValues_whenIidsHasTwo() {
        final GitLabGroupMilestonesListFilter filter = GitLabGroupMilestonesListFilterBuilder.builder(
                        GitLabGroupMilestonesListFilter.empty())
                .iids(List.of(1L, 2L))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsEntry("iids", "1,2");
    }
}
