package io.github.piotr_janczukowicz.gitlab.api.knowledgegraph;

import java.time.Instant;

public final class KnowledgeGraphCatalogFixtures {

    private KnowledgeGraphCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabAnalyticsKnowledgeGraphEnabledNamespace analyticsKnowledgeGraphEnabledNamespace() {
        return GitLabAnalyticsKnowledgeGraphEnabledNamespaceBuilder.builder()
                .id(3_000_000_000L)
                .rootNamespaceId(3_000_000_000L)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }
}
