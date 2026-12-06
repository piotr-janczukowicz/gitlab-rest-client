package io.github.piotr_janczukowicz.gitlab.api.iterations;

import java.time.Instant;
import java.util.List;

public final class IterationsCatalogFixtures {

    private IterationsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectIterationsListFilter projectIterationsListFilter() {
        return GitLabProjectIterationsListFilterBuilder.builder()
                .state(GitLabProjectIterationsListState.OPENED)
                .search("search")
                .in(List.of(GitLabProjectIterationsListIn.TITLE))
                .includeAncestors(true)
                .includeDescendants(true)
                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }
}
