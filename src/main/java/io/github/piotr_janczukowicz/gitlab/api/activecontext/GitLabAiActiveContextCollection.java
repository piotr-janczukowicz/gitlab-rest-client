package io.github.piotr_janczukowicz.gitlab.api.activecontext;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabAiActiveContextCollection(
        @Nullable Long id,
        @Nullable String name,
        @Nullable Long connectionId,

        @Nullable Map<String, Object> options,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt) {}
