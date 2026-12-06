package io.github.piotr_janczukowicz.gitlab.api.runnercontrollertokens;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabCiRunnerControllerTokenWithToken(
        @Nullable Long id,
        @Nullable Long runnerControllerId,
        @Nullable String description,
        @Nullable Instant lastUsedAt,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable String token) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabCiRunnerControllerTokenWithToken[id=" + id + ", runnerControllerId=" + runnerControllerId
                + ", description=" + description + ", lastUsedAt=" + lastUsedAt + ", createdAt=" + createdAt
                + ", updatedAt=" + updatedAt + ", token=<redacted>]";
    }
}
