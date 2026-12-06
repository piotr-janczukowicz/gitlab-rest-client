package io.github.piotr_janczukowicz.gitlab.api.activecontext;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabAiActiveContextConnection(
        @Nullable Long id,
        @Nullable String name,
        @Nullable String adapterClass,
        @Nullable String prefix,
        @Nullable Boolean active,

        @Nullable Instant createdAt,
        @Nullable Instant updatedAt) {}
