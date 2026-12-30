package io.github.piotr_janczukowicz.gitlab.api.runners;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceRunnersVerifyPayload(
        String token, @Nullable String systemId, @Nullable GitLabInstanceRunnersVerifyInfo info) {
    public GitLabInstanceRunnersVerifyPayload {
        requireNonNull(token, "token");
    }

    /**
     * Describes this record without its secret.
     *
     * @return text with {@code token} redacted
     */
    @Override
    public String toString() {
        return "GitLabInstanceRunnersVerifyPayload[token=<redacted>, systemId=" + systemId + ", info=" + info + "]";
    }
}
