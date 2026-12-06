package io.github.piotr_janczukowicz.gitlab.api.invitations;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectInvitationsCreatePayload(
        GitLabProjectInvitationsCreateAccessLevel accessLevel,
        @Nullable List<String> email,
        @Nullable List<String> userId,
        @Nullable Instant expiresAt,
        @Nullable String inviteSource,
        @Nullable Long memberRoleId) {
    public GitLabProjectInvitationsCreatePayload {
        requireNonNull(accessLevel, "accessLevel");
        email = ListUtils.copy(email);
        userId = ListUtils.copy(userId);
        if (email == null && userId == null) {
            throw new IllegalArgumentException("at least one of email or userId is required");
        }
    }
}
