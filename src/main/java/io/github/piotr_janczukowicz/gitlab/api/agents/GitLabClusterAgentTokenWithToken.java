package io.github.piotr_janczukowicz.gitlab.api.agents;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabClusterAgentTokenWithToken(
        @Nullable Long id,
        @Nullable String name,
        @Nullable String description,
        @Nullable Long agentId,
        @Nullable String status,
        @Nullable Instant createdAt,
        @Nullable Long createdByUserId,
        @Nullable Instant lastUsedAt,
        @Nullable String token) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabClusterAgentTokenWithToken[id=" + id + ", name=" + name + ", description=" + description
                + ", agentId=" + agentId + ", status=" + status + ", createdAt=" + createdAt + ", createdByUserId="
                + createdByUserId + ", lastUsedAt=" + lastUsedAt + ", token=<redacted>]";
    }
}
