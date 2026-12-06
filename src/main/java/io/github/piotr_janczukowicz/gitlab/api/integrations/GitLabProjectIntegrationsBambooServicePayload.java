package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectIntegrationsBambooServicePayload(
        @Nullable Boolean enableSslVerification,
        String bambooUrl,
        String buildKey,
        String username,
        String password,
        @Nullable Boolean pushEvents,
        @Nullable Boolean useInheritedSettings) {
    public GitLabProjectIntegrationsBambooServicePayload {
        requireNonNull(bambooUrl, "bambooUrl");
        requireNonNull(buildKey, "buildKey");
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
        return "GitLabProjectIntegrationsBambooServicePayload[enableSslVerification=" + enableSslVerification
                + ", bambooUrl=" + bambooUrl + ", buildKey=" + buildKey + ", username=" + username
                + ", password=<redacted>, pushEvents=" + pushEvents + ", useInheritedSettings=" + useInheritedSettings
                + "]";
    }
}
