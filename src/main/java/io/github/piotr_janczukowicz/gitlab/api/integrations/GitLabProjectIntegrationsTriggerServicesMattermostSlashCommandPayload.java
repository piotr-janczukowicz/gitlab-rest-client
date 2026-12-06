package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectIntegrationsTriggerServicesMattermostSlashCommandPayload(String token) {
    public GitLabProjectIntegrationsTriggerServicesMattermostSlashCommandPayload {
        requireNonNull(token, "token");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectIntegrationsTriggerServicesMattermostSlashCommandPayload[token=<redacted>]";
    }
}
