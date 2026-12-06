package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabEpicBaseEntity(
        @Nullable Long id,
        @Nullable Long iid,
        @Nullable String title,
        @Nullable String url,
        @Nullable Long groupId,
        @Nullable String humanReadableEndDate,
        @Nullable String humanReadableTimestamp) {}
