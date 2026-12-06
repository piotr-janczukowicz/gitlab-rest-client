package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectIntegrationsJenkinsServicePayload(
        @Nullable Boolean enableSslVerification,
        String jenkinsUrl,
        String projectName,
        @Nullable String username,
        @Nullable String password,
        @Nullable Boolean pushEvents,
        @Nullable Boolean mergeRequestsEvents,
        @Nullable Boolean tagPushEvents,
        @Nullable Boolean useInheritedSettings) {
    public GitLabProjectIntegrationsJenkinsServicePayload {
        requireNonNull(jenkinsUrl, "jenkinsUrl");
        requireNonNull(projectName, "projectName");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code password} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectIntegrationsJenkinsServicePayload[enableSslVerification=" + enableSslVerification
                + ", jenkinsUrl=" + jenkinsUrl + ", projectName=" + projectName + ", username=" + username
                + ", password=<redacted>, pushEvents=" + pushEvents + ", mergeRequestsEvents=" + mergeRequestsEvents
                + ", tagPushEvents=" + tagPushEvents + ", useInheritedSettings=" + useInheritedSettings + "]";
    }
}
