package io.github.piotr_janczukowicz.gitlab.api.grouplabels;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
@Deprecated
public record GitLabGroupLabelsUpdatePayload(
        @Nullable Long labelId,
        @Nullable String name,
        @Nullable String newName,
        @Nullable String color,
        @Nullable String description,
        @Nullable Boolean archived) {
    public GitLabGroupLabelsUpdatePayload {
        if (newName == null && color == null && description == null && archived == null) {
            throw new IllegalArgumentException("at least one of newName, color, description or archived is required");
        }
        if ((labelId == null && name == null) || (labelId != null && name != null)) {
            throw new IllegalArgumentException("exactly one of labelId or name is required");
        }
    }
}
