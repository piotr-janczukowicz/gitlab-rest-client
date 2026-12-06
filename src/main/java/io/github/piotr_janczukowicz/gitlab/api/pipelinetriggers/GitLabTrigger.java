package io.github.piotr_janczukowicz.gitlab.api.pipelinetriggers;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabTrigger(
        @Nullable Long id,
        @Nullable String token,
        @Nullable String description,
        @Nullable Instant createdAt,
        @Nullable Instant updatedAt,
        @Nullable Instant lastUsed,
        @Nullable Instant expiresAt,
        @Nullable GitLabUserBasic owner) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabTrigger[id=" + id + ", token=<redacted>, description=" + description + ", createdAt=" + createdAt
                + ", updatedAt=" + updatedAt + ", lastUsed=" + lastUsed + ", expiresAt=" + expiresAt + ", owner="
                + owner + "]";
    }
}
