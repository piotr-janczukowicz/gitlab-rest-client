package io.github.piotr_janczukowicz.gitlab.api.namespaces;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabNamespaceStorageLimitExclusion(
        @Nullable Long id,
        @Nullable Long namespaceId,
        @Nullable String namespaceName,
        @Nullable String reason) {}
