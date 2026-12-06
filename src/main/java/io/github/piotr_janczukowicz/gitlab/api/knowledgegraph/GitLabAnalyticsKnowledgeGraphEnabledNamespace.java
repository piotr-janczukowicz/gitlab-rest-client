package io.github.piotr_janczukowicz.gitlab.api.knowledgegraph;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabAnalyticsKnowledgeGraphEnabledNamespace(
        @Nullable Long id,
        @Nullable Long rootNamespaceId,
        @Nullable Instant createdAt) {}
