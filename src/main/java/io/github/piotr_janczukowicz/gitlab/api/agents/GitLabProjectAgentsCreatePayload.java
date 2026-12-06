package io.github.piotr_janczukowicz.gitlab.api.agents;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectAgentsCreatePayload(String name) {
    public GitLabProjectAgentsCreatePayload {
        requireNonNull(name, "name");
    }
}
