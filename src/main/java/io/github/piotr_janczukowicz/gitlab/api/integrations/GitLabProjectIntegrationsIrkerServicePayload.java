package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectIntegrationsIrkerServicePayload(
        @Nullable String serverHost,
        @Nullable Integer serverPort,
        @Nullable String defaultIrcUri,
        String recipients,
        @Nullable Boolean colorizeMessages,
        @Nullable Boolean pushEvents,
        @Nullable Boolean useInheritedSettings) {
    public GitLabProjectIntegrationsIrkerServicePayload {
        requireNonNull(recipients, "recipients");
    }
}
