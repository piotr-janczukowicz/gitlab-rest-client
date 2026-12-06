package io.github.piotr_janczukowicz.gitlab.api.invitations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectInvitationsUpdatePayloadBuilder {

    private GitLabProjectInvitationsUpdateAccessLevel accessLevel;
    private Instant expiresAt;
    private Long memberRoleId;

    private GitLabProjectInvitationsUpdatePayloadBuilder() {}

    public static GitLabProjectInvitationsUpdatePayloadBuilder builder() {
        return new GitLabProjectInvitationsUpdatePayloadBuilder();
    }

    public static GitLabProjectInvitationsUpdatePayloadBuilder builder(final GitLabProjectInvitationsUpdatePayload from) {
        return new GitLabProjectInvitationsUpdatePayloadBuilder()
                .accessLevel(from.accessLevel())
                .expiresAt(from.expiresAt())
                .memberRoleId(from.memberRoleId());
    }

    public GitLabProjectInvitationsUpdatePayloadBuilder accessLevel(final GitLabProjectInvitationsUpdateAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabProjectInvitationsUpdatePayloadBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabProjectInvitationsUpdatePayloadBuilder memberRoleId(final Long memberRoleId) {
        this.memberRoleId = memberRoleId;
        return this;
    }

    public GitLabProjectInvitationsUpdatePayload build() {
        return new GitLabProjectInvitationsUpdatePayload(accessLevel, expiresAt, memberRoleId);
    }
}
