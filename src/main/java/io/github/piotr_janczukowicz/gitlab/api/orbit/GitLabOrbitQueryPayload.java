package io.github.piotr_janczukowicz.gitlab.api.orbit;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabOrbitQueryPayload(
        String query,
        @Nullable GitLabOrbitQueryResponseFormat responseFormat,
        @Nullable String sourceType) {
    public GitLabOrbitQueryPayload {
        requireNonNull(query, "query");
    }
}
