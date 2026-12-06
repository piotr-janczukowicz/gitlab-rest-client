package io.github.piotr_janczukowicz.gitlab.api.tags;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectTagsCreatePayload(
        String tagName, String ref, @Nullable String message) {
    public GitLabProjectTagsCreatePayload {
        requireNonNull(tagName, "tagName");
        requireNonNull(ref, "ref");
    }
}
