package io.github.piotr_janczukowicz.gitlab.api.users;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabUsersCreateEmailPayload(
        String email, @Nullable Boolean skipConfirmation) {
    public GitLabUsersCreateEmailPayload {
        requireNonNull(email, "email");
    }
}
