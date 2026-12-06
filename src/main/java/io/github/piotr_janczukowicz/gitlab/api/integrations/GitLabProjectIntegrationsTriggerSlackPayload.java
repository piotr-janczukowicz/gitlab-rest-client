package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectIntegrationsTriggerSlackPayload(String text) {
    public GitLabProjectIntegrationsTriggerSlackPayload {
        requireNonNull(text, "text");
    }
}
