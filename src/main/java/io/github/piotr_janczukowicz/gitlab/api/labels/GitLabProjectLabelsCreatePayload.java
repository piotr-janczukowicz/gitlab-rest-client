package io.github.piotr_janczukowicz.gitlab.api.labels;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectLabelsCreatePayload(
        String name,
        String color,
        @Nullable String description,
        @Nullable Boolean archived,
        @Nullable Integer priority) {
    public GitLabProjectLabelsCreatePayload {
        requireNonNull(name, "name");
        requireNonNull(color, "color");
    }
}
