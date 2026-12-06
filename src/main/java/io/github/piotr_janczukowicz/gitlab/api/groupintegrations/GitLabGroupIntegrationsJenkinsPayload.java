package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupIntegrationsJenkinsPayload(
        @Nullable Boolean enableSslVerification,
        String jenkinsUrl,
        String projectName,
        @Nullable String username,
        @Nullable String password,
        @Nullable Boolean pushEvents,
        @Nullable Boolean mergeRequestsEvents,
        @Nullable Boolean tagPushEvents,
        @Nullable Boolean useInheritedSettings) {
    public GitLabGroupIntegrationsJenkinsPayload {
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
        return "GitLabGroupIntegrationsJenkinsPayload[enableSslVerification=" + enableSslVerification + ", jenkinsUrl="
                + jenkinsUrl + ", projectName=" + projectName + ", username=" + username
                + ", password=<redacted>, pushEvents=" + pushEvents + ", mergeRequestsEvents=" + mergeRequestsEvents
                + ", tagPushEvents=" + tagPushEvents + ", useInheritedSettings=" + useInheritedSettings + "]";
    }
}
