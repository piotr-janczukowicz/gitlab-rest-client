package io.github.piotr_janczukowicz.gitlab.api.members;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAccessLevel;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;

@Generated
public final class GitLabGroupMembersUpdatePayloadBuilder {

    private GitLabAccessLevel accessLevel;
    private OptionalNull<Instant> expiresAt;
    private OptionalNull<Long> memberRoleId;

    private GitLabGroupMembersUpdatePayloadBuilder() {}

    public static GitLabGroupMembersUpdatePayloadBuilder builder() {
        return new GitLabGroupMembersUpdatePayloadBuilder();
    }

    public static GitLabGroupMembersUpdatePayloadBuilder builder(final GitLabGroupMembersUpdatePayload from) {
        return new GitLabGroupMembersUpdatePayloadBuilder()
                .accessLevel(from.accessLevel())
                .expiresAt(from.expiresAt())
                .memberRoleId(from.memberRoleId());
    }

    public GitLabGroupMembersUpdatePayloadBuilder accessLevel(final GitLabAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabGroupMembersUpdatePayloadBuilder expiresAt(final OptionalNull<Instant> expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabGroupMembersUpdatePayloadBuilder memberRoleId(final OptionalNull<Long> memberRoleId) {
        this.memberRoleId = memberRoleId;
        return this;
    }

    public GitLabGroupMembersUpdatePayload build() {
        return new GitLabGroupMembersUpdatePayload(accessLevel, expiresAt, memberRoleId);
    }
}
