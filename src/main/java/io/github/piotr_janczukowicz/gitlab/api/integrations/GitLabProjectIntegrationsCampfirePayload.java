package io.github.piotr_janczukowicz.gitlab.api.integrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectIntegrationsCampfirePayload(
        String token,
        @Nullable String subdomain,
        @Nullable String room,
        @Nullable Boolean pushEvents,
        @Nullable Boolean useInheritedSettings) {
    public GitLabProjectIntegrationsCampfirePayload {
        requireNonNull(token, "token");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabProjectIntegrationsCampfirePayload[token=<redacted>, subdomain=" + subdomain + ", room=" + room
                + ", pushEvents=" + pushEvents + ", useInheritedSettings=" + useInheritedSettings + "]";
    }
}
