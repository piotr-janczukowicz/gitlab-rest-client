package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSettingsUpdateExternal(
        @Nullable String externalAuthClientCert,
        @Nullable String externalAuthClientKey,
        @Nullable String externalAuthClientKeyPass,
        @Nullable String externalAuthorizationServiceDefaultLabel,
        @Nullable Boolean externalAuthorizationServiceEnabled,
        @Nullable Double externalAuthorizationServiceTimeout,
        @Nullable String externalAuthorizationServiceUrl,
        @Nullable Integer externalPipelineValidationServiceTimeout,
        @Nullable String externalPipelineValidationServiceToken,
        @Nullable String externalPipelineValidationServiceUrl) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code externalAuthClientKey}, {@code externalAuthClientKeyPass},
     *     {@code externalPipelineValidationServiceToken} redacted
     */
    @Override
    public String toString() {
        return "GitLabSettingsUpdateExternal[externalAuthClientCert=" + externalAuthClientCert
                + ", externalAuthClientKey=<redacted>, externalAuthClientKeyPass=<redacted>, externalAuthorizationServiceDefaultLabel="
                + externalAuthorizationServiceDefaultLabel + ", externalAuthorizationServiceEnabled="
                + externalAuthorizationServiceEnabled + ", externalAuthorizationServiceTimeout="
                + externalAuthorizationServiceTimeout + ", externalAuthorizationServiceUrl="
                + externalAuthorizationServiceUrl + ", externalPipelineValidationServiceTimeout="
                + externalPipelineValidationServiceTimeout
                + ", externalPipelineValidationServiceToken=<redacted>, externalPipelineValidationServiceUrl="
                + externalPipelineValidationServiceUrl + "]";
    }
}
