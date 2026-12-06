package io.github.piotr_janczukowicz.gitlab.api.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiRunnerRegistrationDetails(
        @Nullable Long id, @Nullable String token, @Nullable Instant tokenExpiresAt) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabCiRunnerRegistrationDetails[id=" + id + ", token=<redacted>, tokenExpiresAt=" + tokenExpiresAt
                + "]";
    }
}
