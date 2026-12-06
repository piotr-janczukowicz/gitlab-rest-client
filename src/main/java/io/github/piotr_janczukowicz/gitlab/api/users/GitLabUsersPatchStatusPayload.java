package io.github.piotr_janczukowicz.gitlab.api.users;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabUsersPatchStatusPayload(
        @Nullable String emoji,
        @Nullable String message,
        @Nullable String availability,
        @Nullable GitLabUsersPatchStatusClearStatusAfter clearStatusAfter) {
    public GitLabUsersPatchStatusPayload {
        requireMaxLength(message, 100, "message");
    }
}
