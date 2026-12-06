package io.github.piotr_janczukowicz.gitlab.api.invitations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabGroupInvitationsUpdatePayloadBuilder {

    private GitLabGroupInvitationsUpdateAccessLevel accessLevel;
    private Instant expiresAt;
    private Long memberRoleId;

    private GitLabGroupInvitationsUpdatePayloadBuilder() {}

    public static GitLabGroupInvitationsUpdatePayloadBuilder builder() {
        return new GitLabGroupInvitationsUpdatePayloadBuilder();
    }

    public static GitLabGroupInvitationsUpdatePayloadBuilder builder(final GitLabGroupInvitationsUpdatePayload from) {
        return new GitLabGroupInvitationsUpdatePayloadBuilder()
                .accessLevel(from.accessLevel())
                .expiresAt(from.expiresAt())
                .memberRoleId(from.memberRoleId());
    }

    public GitLabGroupInvitationsUpdatePayloadBuilder accessLevel(final GitLabGroupInvitationsUpdateAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabGroupInvitationsUpdatePayloadBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabGroupInvitationsUpdatePayloadBuilder memberRoleId(final Long memberRoleId) {
        this.memberRoleId = memberRoleId;
        return this;
    }

    public GitLabGroupInvitationsUpdatePayload build() {
        return new GitLabGroupInvitationsUpdatePayload(accessLevel, expiresAt, memberRoleId);
    }
}
