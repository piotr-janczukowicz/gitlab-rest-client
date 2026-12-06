package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectIntegrationsBuildkiteServicePayload(
        String projectUrl,
        String token,
        @Deprecated @Nullable Boolean enableSslVerification,
        @Nullable Boolean pushEvents,
        @Nullable Boolean mergeRequestsEvents,
        @Nullable Boolean tagPushEvents,
        @Nullable Boolean useInheritedSettings) {
    public GitLabProjectIntegrationsBuildkiteServicePayload {
        requireNonNull(projectUrl, "projectUrl");
        requireNonNull(token, "token");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectIntegrationsBuildkiteServicePayload[projectUrl=" + projectUrl
                + ", token=<redacted>, enableSslVerification=" + enableSslVerification + ", pushEvents=" + pushEvents
                + ", mergeRequestsEvents=" + mergeRequestsEvents + ", tagPushEvents=" + tagPushEvents
                + ", useInheritedSettings=" + useInheritedSettings + "]";
    }
}
