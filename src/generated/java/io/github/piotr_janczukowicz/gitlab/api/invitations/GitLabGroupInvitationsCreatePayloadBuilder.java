package io.github.piotr_janczukowicz.gitlab.api.invitations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabGroupInvitationsCreatePayloadBuilder {

    private GitLabGroupInvitationsCreateAccessLevel accessLevel;
    private List<String> email;
    private List<String> userId;
    private Instant expiresAt;
    private String inviteSource;
    private Long memberRoleId;

    private GitLabGroupInvitationsCreatePayloadBuilder() {}

    public static GitLabGroupInvitationsCreatePayloadBuilder builder() {
        return new GitLabGroupInvitationsCreatePayloadBuilder();
    }

    public static GitLabGroupInvitationsCreatePayloadBuilder builder(final GitLabGroupInvitationsCreatePayload from) {
        return new GitLabGroupInvitationsCreatePayloadBuilder()
                .accessLevel(from.accessLevel())
                .email(from.email())
                .userId(from.userId())
                .expiresAt(from.expiresAt())
                .inviteSource(from.inviteSource())
                .memberRoleId(from.memberRoleId());
    }

    public GitLabGroupInvitationsCreatePayloadBuilder accessLevel(final GitLabGroupInvitationsCreateAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabGroupInvitationsCreatePayloadBuilder email(final List<String> email) {
        this.email = email;
        return this;
    }

    public GitLabGroupInvitationsCreatePayloadBuilder userId(final List<String> userId) {
        this.userId = userId;
        return this;
    }

    public GitLabGroupInvitationsCreatePayloadBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabGroupInvitationsCreatePayloadBuilder inviteSource(final String inviteSource) {
        this.inviteSource = inviteSource;
        return this;
    }

    public GitLabGroupInvitationsCreatePayloadBuilder memberRoleId(final Long memberRoleId) {
        this.memberRoleId = memberRoleId;
        return this;
    }

    public GitLabGroupInvitationsCreatePayload build() {
        return new GitLabGroupInvitationsCreatePayload(accessLevel, email, userId, expiresAt, inviteSource, memberRoleId);
    }
}
