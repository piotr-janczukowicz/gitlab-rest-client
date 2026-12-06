package io.github.piotr_janczukowicz.gitlab.api.users;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabGranularScope;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabImpersonationTokenWithToken(
        @Nullable Long id,
        @Nullable String name,
        @Nullable Boolean revoked,
        @Nullable Instant createdAt,
        @Nullable String description,
        @Nullable List<String> scopes,
        @Nullable Long userId,
        @Nullable Instant lastUsedAt,
        @Nullable List<String> lastUsedIps,
        @Nullable List<GitLabGranularScope> granularScopes,
        @Nullable Boolean active,
        @Nullable Boolean granular,
        @Nullable Instant expiresAt,
        @Nullable Boolean impersonation,
        @Nullable String token) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabImpersonationTokenWithToken[id=" + id + ", name=" + name + ", revoked=" + revoked + ", createdAt="
                + createdAt + ", description=" + description + ", scopes=" + scopes + ", userId=" + userId
                + ", lastUsedAt=" + lastUsedAt + ", lastUsedIps=" + lastUsedIps + ", granularScopes=" + granularScopes
                + ", active=" + active + ", granular=" + granular + ", expiresAt=" + expiresAt + ", impersonation="
                + impersonation + ", token=<redacted>]";
    }
}
