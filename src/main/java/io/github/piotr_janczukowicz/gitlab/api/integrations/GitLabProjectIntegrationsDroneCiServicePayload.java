package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectIntegrationsDroneCiServicePayload(
        @Nullable Boolean enableSslVerification,
        String droneUrl,
        String token,
        @Nullable Boolean pushEvents,
        @Nullable Boolean mergeRequestsEvents,
        @Nullable Boolean tagPushEvents,
        @Nullable Boolean useInheritedSettings) {
    public GitLabProjectIntegrationsDroneCiServicePayload {
        requireNonNull(droneUrl, "droneUrl");
        requireNonNull(token, "token");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectIntegrationsDroneCiServicePayload[enableSslVerification=" + enableSslVerification
                + ", droneUrl=" + droneUrl + ", token=<redacted>, pushEvents=" + pushEvents + ", mergeRequestsEvents="
                + mergeRequestsEvents + ", tagPushEvents=" + tagPushEvents + ", useInheritedSettings="
                + useInheritedSettings + "]";
    }
}
