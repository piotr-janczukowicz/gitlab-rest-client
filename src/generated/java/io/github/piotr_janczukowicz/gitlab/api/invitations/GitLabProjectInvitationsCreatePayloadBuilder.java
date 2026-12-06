package io.github.piotr_janczukowicz.gitlab.api.invitations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabProjectInvitationsCreatePayloadBuilder {

    private GitLabProjectInvitationsCreateAccessLevel accessLevel;
    private List<String> email;
    private List<String> userId;
    private Instant expiresAt;
    private String inviteSource;
    private Long memberRoleId;

    private GitLabProjectInvitationsCreatePayloadBuilder() {}

    public static GitLabProjectInvitationsCreatePayloadBuilder builder() {
        return new GitLabProjectInvitationsCreatePayloadBuilder();
    }

    public static GitLabProjectInvitationsCreatePayloadBuilder builder(final GitLabProjectInvitationsCreatePayload from) {
        return new GitLabProjectInvitationsCreatePayloadBuilder()
                .accessLevel(from.accessLevel())
                .email(from.email())
                .userId(from.userId())
                .expiresAt(from.expiresAt())
                .inviteSource(from.inviteSource())
                .memberRoleId(from.memberRoleId());
    }

    public GitLabProjectInvitationsCreatePayloadBuilder accessLevel(final GitLabProjectInvitationsCreateAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabProjectInvitationsCreatePayloadBuilder email(final List<String> email) {
        this.email = email;
        return this;
    }

    public GitLabProjectInvitationsCreatePayloadBuilder userId(final List<String> userId) {
        this.userId = userId;
        return this;
    }

    public GitLabProjectInvitationsCreatePayloadBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabProjectInvitationsCreatePayloadBuilder inviteSource(final String inviteSource) {
        this.inviteSource = inviteSource;
        return this;
    }

    public GitLabProjectInvitationsCreatePayloadBuilder memberRoleId(final Long memberRoleId) {
        this.memberRoleId = memberRoleId;
        return this;
    }

    public GitLabProjectInvitationsCreatePayload build() {
        return new GitLabProjectInvitationsCreatePayload(accessLevel, email, userId, expiresAt, inviteSource, memberRoleId);
    }
}
