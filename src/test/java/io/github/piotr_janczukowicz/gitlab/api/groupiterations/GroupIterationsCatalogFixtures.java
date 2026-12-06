package io.github.piotr_janczukowicz.gitlab.api.groupiterations;

import java.time.Instant;
import java.util.List;

public final class GroupIterationsCatalogFixtures {

    private GroupIterationsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupIterationsListFilter groupIterationsListFilter() {
        return GitLabGroupIterationsListFilterBuilder.builder()
                .state(GitLabGroupIterationsListState.OPENED)
                .search("search")
                .in(List.of(GitLabGroupIterationsListIn.TITLE))
                .includeAncestors(true)
                .includeDescendants(true)
                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }
}
