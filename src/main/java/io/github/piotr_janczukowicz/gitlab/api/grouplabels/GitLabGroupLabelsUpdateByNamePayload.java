package io.github.piotr_janczukowicz.gitlab.api.grouplabels;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupLabelsUpdateByNamePayload(
        @Nullable String newName,
        @Nullable String color,
        @Nullable String description,
        @Nullable Boolean archived) {
    public GitLabGroupLabelsUpdateByNamePayload {
        if (newName == null && color == null && description == null && archived == null) {
            throw new IllegalArgumentException("at least one of newName, color, description or archived is required");
        }
    }
}
