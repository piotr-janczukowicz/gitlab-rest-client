package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupIntegrationsAssemblaPayload(
        String token,
        @Nullable String subdomain,
        @Nullable Boolean pushEvents,
        @Nullable Boolean useInheritedSettings) {
    public GitLabGroupIntegrationsAssemblaPayload {
        requireNonNull(token, "token");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabGroupIntegrationsAssemblaPayload[token=<redacted>, subdomain=" + subdomain + ", pushEvents="
                + pushEvents + ", useInheritedSettings=" + useInheritedSettings + "]";
    }
}
