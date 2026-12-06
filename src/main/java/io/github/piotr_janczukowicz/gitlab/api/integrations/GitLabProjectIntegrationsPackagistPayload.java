package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectIntegrationsPackagistPayload(
        String username,
        String token,
        @Nullable String server,
        @Nullable Boolean pushEvents,
        @Nullable Boolean mergeRequestsEvents,
        @Nullable Boolean tagPushEvents,
        @Nullable Boolean useInheritedSettings) {
    public GitLabProjectIntegrationsPackagistPayload {
        requireNonNull(username, "username");
        requireNonNull(token, "token");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectIntegrationsPackagistPayload[username=" + username + ", token=<redacted>, server=" + server
                + ", pushEvents=" + pushEvents + ", mergeRequestsEvents=" + mergeRequestsEvents + ", tagPushEvents="
                + tagPushEvents + ", useInheritedSettings=" + useInheritedSettings + "]";
    }
}
