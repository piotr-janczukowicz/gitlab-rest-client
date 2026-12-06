package io.github.piotr_janczukowicz.gitlab.api.knowledgegraph;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabAnalyticsKnowledgeGraphEnabledNamespaceBuilder {

    private Long id;
    private Long rootNamespaceId;
    private Instant createdAt;

    private GitLabAnalyticsKnowledgeGraphEnabledNamespaceBuilder() {}

    public static GitLabAnalyticsKnowledgeGraphEnabledNamespaceBuilder builder() {
        return new GitLabAnalyticsKnowledgeGraphEnabledNamespaceBuilder();
    }

    public static GitLabAnalyticsKnowledgeGraphEnabledNamespaceBuilder builder(final GitLabAnalyticsKnowledgeGraphEnabledNamespace from) {
        return new GitLabAnalyticsKnowledgeGraphEnabledNamespaceBuilder()
                .id(from.id())
                .rootNamespaceId(from.rootNamespaceId())
                .createdAt(from.createdAt());
    }

    public GitLabAnalyticsKnowledgeGraphEnabledNamespaceBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabAnalyticsKnowledgeGraphEnabledNamespaceBuilder rootNamespaceId(final Long rootNamespaceId) {
        this.rootNamespaceId = rootNamespaceId;
        return this;
    }

    public GitLabAnalyticsKnowledgeGraphEnabledNamespaceBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabAnalyticsKnowledgeGraphEnabledNamespace build() {
        return new GitLabAnalyticsKnowledgeGraphEnabledNamespace(id, rootNamespaceId, createdAt);
    }
}
