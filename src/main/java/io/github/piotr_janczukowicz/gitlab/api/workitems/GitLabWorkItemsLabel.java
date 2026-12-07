package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWorkItemsLabel(
        @Nullable Long id,
        @Nullable String title,
        @Nullable String description,
        @Nullable String color,
        @Nullable String textColor) {}
