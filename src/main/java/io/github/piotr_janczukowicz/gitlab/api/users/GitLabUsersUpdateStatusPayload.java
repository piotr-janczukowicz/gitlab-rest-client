package io.github.piotr_janczukowicz.gitlab.api.users;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabUsersUpdateStatusPayload(
        @Nullable String emoji,
        @Nullable String message,
        @Nullable String availability,
        @Nullable GitLabUsersUpdateStatusClearStatusAfter clearStatusAfter) {
    public GitLabUsersUpdateStatusPayload {
        requireMaxLength(message, 100, "message");
    }
}
