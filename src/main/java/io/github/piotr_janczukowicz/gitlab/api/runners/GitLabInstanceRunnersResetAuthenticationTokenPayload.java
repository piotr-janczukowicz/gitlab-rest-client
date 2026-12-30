package io.github.piotr_janczukowicz.gitlab.api.runners;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceRunnersResetAuthenticationTokenPayload(
        String token, @Nullable GitLabInstanceRunnersResetAuthenticationTokenInfo info) {
    public GitLabInstanceRunnersResetAuthenticationTokenPayload {
        requireNonNull(token, "token");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabInstanceRunnersResetAuthenticationTokenPayload[token=<redacted>, info=" + info + "]";
    }
}
