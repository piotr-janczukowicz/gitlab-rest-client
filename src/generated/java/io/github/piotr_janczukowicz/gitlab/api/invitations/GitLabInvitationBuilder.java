package io.github.piotr_janczukowicz.gitlab.api.invitations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;

@Generated
public final class GitLabInvitationBuilder {

    private String accessLevel;
    private Instant createdAt;
    private LocalDate expiresAt;
    private String inviteEmail;
    private String inviteToken;
    private String userName;
    private String createdByName;

    private GitLabInvitationBuilder() {}

    public static GitLabInvitationBuilder builder() {
        return new GitLabInvitationBuilder();
    }

    public static GitLabInvitationBuilder builder(final GitLabInvitation from) {
        return new GitLabInvitationBuilder()
                .accessLevel(from.accessLevel())
                .createdAt(from.createdAt())
                .expiresAt(from.expiresAt())
                .inviteEmail(from.inviteEmail())
                .inviteToken(from.inviteToken())
                .userName(from.userName())
                .createdByName(from.createdByName());
    }

    public GitLabInvitationBuilder accessLevel(final String accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabInvitationBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabInvitationBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabInvitationBuilder inviteEmail(final String inviteEmail) {
        this.inviteEmail = inviteEmail;
        return this;
    }

    public GitLabInvitationBuilder inviteToken(final String inviteToken) {
        this.inviteToken = inviteToken;
        return this;
    }

    public GitLabInvitationBuilder userName(final String userName) {
        this.userName = userName;
        return this;
    }

    public GitLabInvitationBuilder createdByName(final String createdByName) {
        this.createdByName = createdByName;
        return this;
    }

    public GitLabInvitation build() {
        return new GitLabInvitation(accessLevel, createdAt, expiresAt, inviteEmail, inviteToken, userName, createdByName);
    }
}
