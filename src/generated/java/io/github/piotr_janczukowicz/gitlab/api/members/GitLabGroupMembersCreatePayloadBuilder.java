package io.github.piotr_janczukowicz.gitlab.api.members;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAccessLevel;
import java.time.Instant;

@Generated
public final class GitLabGroupMembersCreatePayloadBuilder {

    private GitLabAccessLevel accessLevel;
    private GitLabGroupMembersCreateUserId userId;
    private String username;
    private Instant expiresAt;
    private String inviteSource;

    private GitLabGroupMembersCreatePayloadBuilder() {}

    public static GitLabGroupMembersCreatePayloadBuilder builder() {
        return new GitLabGroupMembersCreatePayloadBuilder();
    }

    public static GitLabGroupMembersCreatePayloadBuilder builder(final GitLabGroupMembersCreatePayload from) {
        return new GitLabGroupMembersCreatePayloadBuilder()
                .accessLevel(from.accessLevel())
                .userId(from.userId())
                .username(from.username())
                .expiresAt(from.expiresAt())
                .inviteSource(from.inviteSource());
    }

    public GitLabGroupMembersCreatePayloadBuilder accessLevel(final GitLabAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabGroupMembersCreatePayloadBuilder userId(final GitLabGroupMembersCreateUserId userId) {
        this.userId = userId;
        return this;
    }

    public GitLabGroupMembersCreatePayloadBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabGroupMembersCreatePayloadBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabGroupMembersCreatePayloadBuilder inviteSource(final String inviteSource) {
        this.inviteSource = inviteSource;
        return this;
    }

    public GitLabGroupMembersCreatePayload build() {
        return new GitLabGroupMembersCreatePayload(accessLevel, userId, username, expiresAt, inviteSource);
    }
}
