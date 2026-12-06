package io.github.piotr_janczukowicz.gitlab.api.tokenexchange;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabAuthnTokenExchange(
        @Nullable String accessToken,
        @Nullable String issuedTokenType,
        @Nullable String tokenType,
        @Nullable Integer expiresIn,
        @Nullable String scope,
        @Nullable String token) {
    /**
     * Describes this record without its secret.
     *
     * @return text with {@code accessToken}, {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabAuthnTokenExchange[accessToken=<redacted>, issuedTokenType=" + issuedTokenType + ", tokenType="
                + tokenType + ", expiresIn=" + expiresIn + ", scope=" + scope + ", token=<redacted>]";
    }
}
