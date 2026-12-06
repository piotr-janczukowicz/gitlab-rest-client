package io.github.piotr_janczukowicz.gitlab.api.deploytokens;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDeployTokenWithToken(
        @Nullable Long id,
        @Nullable String name,
        @Nullable String username,
        @Nullable Instant expiresAt,
        @Nullable List<String> scopes,
        @Nullable Boolean revoked,
        @Nullable Boolean expired,
        @Nullable String token) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabDeployTokenWithToken[id=" + id + ", name=" + name + ", username=" + username + ", expiresAt="
                + expiresAt + ", scopes=" + scopes + ", revoked=" + revoked + ", expired=" + expired
                + ", token=<redacted>]";
    }
}
