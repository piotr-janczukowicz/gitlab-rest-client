package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabApplicationSettingExternal(
        @Nullable String externalPipelineValidationServiceTimeout,
        @Nullable String externalPipelineValidationServiceToken,
        @Nullable String externalPipelineValidationServiceUrl,
        @Nullable String externalAuthClientCert,
        @Nullable String externalAuthClientKey,
        @Nullable String externalAuthClientKeyPass,
        @Nullable String externalAuthorizationServiceDefaultLabel,
        @Nullable String externalAuthorizationServiceEnabled,
        @Nullable String externalAuthorizationServiceTimeout,
        @Nullable String externalAuthorizationServiceUrl) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code externalPipelineValidationServiceToken}, {@code externalAuthClientKey},
     *     {@code externalAuthClientKeyPass} redacted
     */
    @Override
    public String toString() {
        return "GitLabApplicationSettingExternal[externalPipelineValidationServiceTimeout="
                + externalPipelineValidationServiceTimeout
                + ", externalPipelineValidationServiceToken=<redacted>, externalPipelineValidationServiceUrl="
                + externalPipelineValidationServiceUrl + ", externalAuthClientCert=" + externalAuthClientCert
                + ", externalAuthClientKey=<redacted>, externalAuthClientKeyPass=<redacted>, externalAuthorizationServiceDefaultLabel="
                + externalAuthorizationServiceDefaultLabel + ", externalAuthorizationServiceEnabled="
                + externalAuthorizationServiceEnabled + ", externalAuthorizationServiceTimeout="
                + externalAuthorizationServiceTimeout + ", externalAuthorizationServiceUrl="
                + externalAuthorizationServiceUrl + "]";
    }
}
