package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupIntegrationsMockCiPayload(
        @Nullable Boolean enableSslVerification,
        String mockServiceUrl,
        @Nullable Boolean pushEvents,
        @Nullable Boolean useInheritedSettings) {
    public GitLabGroupIntegrationsMockCiPayload {
        requireNonNull(mockServiceUrl, "mockServiceUrl");
    }
}
