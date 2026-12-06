package io.github.piotr_janczukowicz.gitlab.api.invitations;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.time.Instant;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupInvitationsUpdatePayload(
        @Nullable GitLabGroupInvitationsUpdateAccessLevel accessLevel,
        @Nullable Instant expiresAt,
        @Nullable Long memberRoleId) {}
