package io.github.piotr_janczukowicz.gitlab.api.activecontext;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabAiActiveContextCodeEnabledNamespace(
        @Nullable Long id,
        @Nullable Long namespaceId,
        @Nullable Long connectionId,
        @Nullable String state,

        @Nullable Instant createdAt,
        @Nullable Instant updatedAt) {}
