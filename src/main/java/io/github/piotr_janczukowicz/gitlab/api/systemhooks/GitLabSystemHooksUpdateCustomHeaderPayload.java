package io.github.piotr_janczukowicz.gitlab.api.systemhooks;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSystemHooksUpdateCustomHeaderPayload(String value) {
    public GitLabSystemHooksUpdateCustomHeaderPayload {
        requireNonNull(value, "value");
    }
}
