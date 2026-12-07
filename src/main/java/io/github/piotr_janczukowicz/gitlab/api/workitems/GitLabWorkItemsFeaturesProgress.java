package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWorkItemsFeaturesProgress(
        @Nullable Integer progress,
        @Nullable Instant updatedAt,
        @Nullable Integer currentValue,
        @Nullable Integer startValue,
        @Nullable Integer endValue) {}
