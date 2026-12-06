package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupIntegrationsPivotaltrackerPayload(
        String token,
        @Nullable String restrictToBranch,
        @Nullable Boolean pushEvents,
        @Nullable Boolean useInheritedSettings) {
    public GitLabGroupIntegrationsPivotaltrackerPayload {
        requireNonNull(token, "token");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabGroupIntegrationsPivotaltrackerPayload[token=<redacted>, restrictToBranch=" + restrictToBranch
                + ", pushEvents=" + pushEvents + ", useInheritedSettings=" + useInheritedSettings + "]";
    }
}
