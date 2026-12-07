package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWorkItemsFeaturesStatusStatusObject(
        @Nullable String id,
        @Nullable String name,
        @Nullable GitLabWorkItemsFeaturesStatusStatusObjectIconName iconName,
        @Nullable String color,
        @Nullable Integer position,
        @Nullable String description,
        @Nullable GitLabWorkItemsFeaturesStatusStatusObjectCategory category) {}
