package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupIntegrationsPushoverPayload(
        String apiKey,
        String userKey,
        @Nullable String device,
        String priority,
        @Nullable String sound,
        @Nullable Boolean pushEvents,
        @Nullable Boolean useInheritedSettings) {
    public GitLabGroupIntegrationsPushoverPayload {
        requireNonNull(apiKey, "apiKey");
        requireNonNull(userKey, "userKey");
        requireNonNull(priority, "priority");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code apiKey} redacted
     */
    @Override
    public String toString() {
        return "GitLabGroupIntegrationsPushoverPayload[apiKey=<redacted>, userKey=" + userKey + ", device=" + device
                + ", priority=" + priority + ", sound=" + sound + ", pushEvents=" + pushEvents
                + ", useInheritedSettings=" + useInheritedSettings + "]";
    }
}
