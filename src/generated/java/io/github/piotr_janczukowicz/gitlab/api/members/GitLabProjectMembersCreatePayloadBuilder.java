package io.github.piotr_janczukowicz.gitlab.api.members;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAccessLevel;
import java.time.Instant;

@Generated
public final class GitLabProjectMembersCreatePayloadBuilder {

    private GitLabAccessLevel accessLevel;
    private GitLabProjectMembersCreateUserId userId;
    private String username;
    private Instant expiresAt;
    private String inviteSource;

    private GitLabProjectMembersCreatePayloadBuilder() {}

    public static GitLabProjectMembersCreatePayloadBuilder builder() {
        return new GitLabProjectMembersCreatePayloadBuilder();
    }

    public static GitLabProjectMembersCreatePayloadBuilder builder(final GitLabProjectMembersCreatePayload from) {
        return new GitLabProjectMembersCreatePayloadBuilder()
                .accessLevel(from.accessLevel())
                .userId(from.userId())
                .username(from.username())
                .expiresAt(from.expiresAt())
                .inviteSource(from.inviteSource());
    }

    public GitLabProjectMembersCreatePayloadBuilder accessLevel(final GitLabAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabProjectMembersCreatePayloadBuilder userId(final GitLabProjectMembersCreateUserId userId) {
        this.userId = userId;
        return this;
    }

    public GitLabProjectMembersCreatePayloadBuilder username(final String username) {
        this.username = username;
        return this;
    }

    public GitLabProjectMembersCreatePayloadBuilder expiresAt(final Instant expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabProjectMembersCreatePayloadBuilder inviteSource(final String inviteSource) {
        this.inviteSource = inviteSource;
        return this;
    }

    public GitLabProjectMembersCreatePayload build() {
        return new GitLabProjectMembersCreatePayload(accessLevel, userId, username, expiresAt, inviteSource);
    }
}
