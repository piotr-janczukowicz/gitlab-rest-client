package io.github.piotr_janczukowicz.gitlab.api.projectwebhooks;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectWebhooksUpdateCustomHeaderPayload(String value) {
    public GitLabProjectWebhooksUpdateCustomHeaderPayload {
        requireNonNull(value, "value");
    }
}
