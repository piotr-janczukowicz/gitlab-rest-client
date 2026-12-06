package io.github.piotr_janczukowicz.gitlab.api.members;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAccessLevel;
import io.github.piotr_janczukowicz.json.OptionalNull;
import java.time.Instant;

@Generated
public final class GitLabProjectMembersUpdatePayloadBuilder {

    private GitLabAccessLevel accessLevel;
    private OptionalNull<Instant> expiresAt;
    private OptionalNull<Long> memberRoleId;

    private GitLabProjectMembersUpdatePayloadBuilder() {}

    public static GitLabProjectMembersUpdatePayloadBuilder builder() {
        return new GitLabProjectMembersUpdatePayloadBuilder();
    }

    public static GitLabProjectMembersUpdatePayloadBuilder builder(final GitLabProjectMembersUpdatePayload from) {
        return new GitLabProjectMembersUpdatePayloadBuilder()
                .accessLevel(from.accessLevel())
                .expiresAt(from.expiresAt())
                .memberRoleId(from.memberRoleId());
    }

    public GitLabProjectMembersUpdatePayloadBuilder accessLevel(final GitLabAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabProjectMembersUpdatePayloadBuilder expiresAt(final OptionalNull<Instant> expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabProjectMembersUpdatePayloadBuilder memberRoleId(final OptionalNull<Long> memberRoleId) {
        this.memberRoleId = memberRoleId;
        return this;
    }

    public GitLabProjectMembersUpdatePayload build() {
        return new GitLabProjectMembersUpdatePayload(accessLevel, expiresAt, memberRoleId);
    }
}
