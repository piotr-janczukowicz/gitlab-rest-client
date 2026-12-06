package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWorkItemsStatus(
        @Nullable Long id,
        @Nullable String name,
        @Nullable GitLabWorkItemsStatusIconName iconName,
        @Nullable String color,
        @Nullable Integer position,
        @Nullable String description,
        @Nullable GitLabWorkItemsStatusCategory category) {}
