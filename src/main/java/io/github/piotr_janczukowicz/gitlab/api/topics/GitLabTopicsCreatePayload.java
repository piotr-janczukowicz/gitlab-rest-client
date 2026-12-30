package io.github.piotr_janczukowicz.gitlab.api.topics;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabTopicsCreatePayload(
        String name,
        String title,
        @Nullable String description,
        @Nullable Long organizationId) {
    public GitLabTopicsCreatePayload {
        requireNonNull(name, "name");
        requireNonNull(title, "title");
    }
}
