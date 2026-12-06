package io.github.piotr_janczukowicz.gitlab.api.labels;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectLabelsUpdateByNamePayload(
        @Nullable String newName,
        @Nullable String color,
        @Nullable String description,
        @Nullable Boolean archived,
        @Nullable Integer priority) {
    public GitLabProjectLabelsUpdateByNamePayload {
        if (newName == null && color == null && description == null && archived == null && priority == null) {
            throw new IllegalArgumentException(
                    "at least one of newName, color, description, archived or priority is required");
        }
    }
}
