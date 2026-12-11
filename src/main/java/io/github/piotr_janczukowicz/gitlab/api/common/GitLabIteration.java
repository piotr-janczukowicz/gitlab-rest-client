package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.time.LocalDate;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabIteration(
        @Nullable Long id,
        @Nullable Long iid,
        @Nullable Integer sequence,
        @Nullable Long groupId,
        @Nullable String title,
        @Nullable String description,
        @Nullable GitLabIterationState state,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable LocalDate startDate,
        @Nullable LocalDate dueDate,
        @Nullable String webUrl) {}
