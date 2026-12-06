package io.github.piotr_janczukowicz.gitlab.api.members;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAccessLevel;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectMembersCreatePayload(
        GitLabAccessLevel accessLevel,
        @Nullable GitLabProjectMembersCreateUserId userId,
        @Nullable String username,
        @Nullable Instant expiresAt,
        @Nullable String inviteSource) {
    public GitLabProjectMembersCreatePayload {
        requireNonNull(accessLevel, "accessLevel");
        if ((userId == null && username == null) || (userId != null && username != null)) {
            throw new IllegalArgumentException("exactly one of userId or username is required");
        }
    }
}
