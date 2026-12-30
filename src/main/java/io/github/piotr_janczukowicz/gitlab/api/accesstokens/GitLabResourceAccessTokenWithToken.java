package io.github.piotr_janczukowicz.gitlab.api.accesstokens;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAccessLevel;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabGranularScope;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabResourceAccessTokenWithToken(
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
        @Nullable GitLabAccessLevel accessLevel,
        @Nullable String role,
        @Nullable GitLabResourceAccessTokenWithTokenResourceType resourceType,
        @Nullable Long resourceId,
        @Nullable String token) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabResourceAccessTokenWithToken[id=" + id + ", name=" + name + ", revoked=" + revoked
                + ", createdAt=" + createdAt + ", description=" + description + ", scopes=" + scopes + ", userId="
                + userId + ", lastUsedAt=" + lastUsedAt + ", lastUsedIps=" + lastUsedIps + ", granularScopes="
                + granularScopes + ", active=" + active + ", granular=" + granular + ", expiresAt=" + expiresAt
                + ", accessLevel=" + accessLevel + ", role=" + role + ", resourceType=" + resourceType + ", resourceId="
                + resourceId + ", token=<redacted>]";
    }
}
