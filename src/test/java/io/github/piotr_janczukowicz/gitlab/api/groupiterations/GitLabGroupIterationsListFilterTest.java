package io.github.piotr_janczukowicz.gitlab.api.groupiterations;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupIterationsListFilterTest {

    @Test
    void constructor_shouldCopyIn_whenSourceChanges() {
        final List<GitLabGroupIterationsListIn> source = new ArrayList<>(List.of(GitLabGroupIterationsListIn.TITLE));
        final GitLabGroupIterationsListFilter value = GitLabGroupIterationsListFilterBuilder.builder(
                        GitLabGroupIterationsListFilterBuilder.builder()
                                .state(GitLabGroupIterationsListState.OPENED)
                                .search("search")
                                .in(List.of(GitLabGroupIterationsListIn.TITLE))
                                .includeAncestors(true)
                                .includeDescendants(true)
                                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                .build())
                .in(source)
                .build();

        source.clear();

        assertThat(value.in()).isEqualTo(List.of(GitLabGroupIterationsListIn.TITLE));
    }

    @Test
    void toQueryValues_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabGroupIterationsListFilter filter = GitLabGroupIterationsListFilterBuilder.builder()
                .state(GitLabGroupIterationsListState.OPENED)
                .search("search")
                .in(List.of(GitLabGroupIterationsListIn.TITLE))
                .includeAncestors(true)
                .includeDescendants(true)
                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query)
                .containsExactly(
                        Map.entry("state", List.of("opened")),
                        Map.entry("search", List.of("search")),
                        Map.entry("in[]", List.of("title")),
                        Map.entry("include_ancestors", List.of("true")),
                        Map.entry("include_descendants", List.of("true")),
                        Map.entry("updated_before", List.of("2026-01-01T00:00:00Z")),
                        Map.entry("updated_after", List.of("2026-01-01T00:00:00Z")));
    }

    @Test
    void toQueryValues_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabGroupIterationsListFilter filter = GitLabGroupIterationsListFilterBuilder.builder()
                .state(GitLabGroupIterationsListState.OPENED)
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsExactly(Map.entry("state", List.of("opened")));
    }

    @Test
    void toQueryValues_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabGroupIterationsListFilter filter = GitLabGroupIterationsListFilter.empty();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).isEmpty();
    }
}
