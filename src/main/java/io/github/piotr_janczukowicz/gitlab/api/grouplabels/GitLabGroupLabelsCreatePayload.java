package io.github.piotr_janczukowicz.gitlab.api.grouplabels;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupLabelsCreatePayload(
        String name,
        String color,
        @Nullable String description,
        @Nullable Boolean archived) {
    public GitLabGroupLabelsCreatePayload {
        requireNonNull(name, "name");
        requireNonNull(color, "color");
    }
}
