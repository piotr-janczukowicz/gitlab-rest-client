package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectIntegrationsAsanaServicePayload(
        String apiKey,
        @Nullable String restrictToBranch,
        @Nullable Boolean pushEvents,
        @Nullable Boolean useInheritedSettings) {
    public GitLabProjectIntegrationsAsanaServicePayload {
        requireNonNull(apiKey, "apiKey");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code apiKey} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectIntegrationsAsanaServicePayload[apiKey=<redacted>, restrictToBranch=" + restrictToBranch
                + ", pushEvents=" + pushEvents + ", useInheritedSettings=" + useInheritedSettings + "]";
    }
}
