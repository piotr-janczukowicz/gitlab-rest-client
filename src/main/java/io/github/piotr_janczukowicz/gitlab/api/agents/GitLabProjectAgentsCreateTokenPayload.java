package io.github.piotr_janczukowicz.gitlab.api.agents;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectAgentsCreateTokenPayload(
        String name, @Nullable String description) {
    public GitLabProjectAgentsCreateTokenPayload {
        requireNonNull(name, "name");
    }
}
