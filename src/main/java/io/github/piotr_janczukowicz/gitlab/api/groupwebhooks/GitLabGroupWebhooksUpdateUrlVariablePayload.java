package io.github.piotr_janczukowicz.gitlab.api.groupwebhooks;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupWebhooksUpdateUrlVariablePayload(String value) {
    public GitLabGroupWebhooksUpdateUrlVariablePayload {
        requireNonNull(value, "value");
    }
}
