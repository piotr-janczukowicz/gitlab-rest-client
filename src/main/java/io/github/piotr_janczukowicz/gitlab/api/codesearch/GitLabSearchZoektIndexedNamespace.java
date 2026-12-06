package io.github.piotr_janczukowicz.gitlab.api.codesearch;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSearchZoektIndexedNamespace(
        @Nullable Long id,
        @Nullable Long zoektShardId,
        @Nullable Long zoektNodeId,
        @Nullable Long namespaceId,
        @Nullable Integer numberOfReplicasOverride) {}
