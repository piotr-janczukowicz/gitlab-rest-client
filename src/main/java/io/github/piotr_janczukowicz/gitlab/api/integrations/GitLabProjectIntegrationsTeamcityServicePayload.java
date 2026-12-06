package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectIntegrationsTeamcityServicePayload(
        @Nullable Boolean enableSslVerification,
        String teamcityUrl,
        String buildType,
        String username,
        String password,
        @Nullable Boolean pushEvents,
        @Nullable Boolean mergeRequestsEvents,
        @Nullable Boolean useInheritedSettings) {
    public GitLabProjectIntegrationsTeamcityServicePayload {
        requireNonNull(teamcityUrl, "teamcityUrl");
        requireNonNull(buildType, "buildType");
        requireNonNull(username, "username");
        requireNonNull(password, "password");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code password} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectIntegrationsTeamcityServicePayload[enableSslVerification=" + enableSslVerification
                + ", teamcityUrl=" + teamcityUrl + ", buildType=" + buildType + ", username=" + username
                + ", password=<redacted>, pushEvents=" + pushEvents + ", mergeRequestsEvents=" + mergeRequestsEvents
                + ", useInheritedSettings=" + useInheritedSettings + "]";
    }
}
