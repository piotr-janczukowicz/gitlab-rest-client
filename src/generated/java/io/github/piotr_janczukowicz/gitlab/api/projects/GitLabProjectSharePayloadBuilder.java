package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAccessLevel;
import java.time.LocalDate;

@Generated
public final class GitLabProjectSharePayloadBuilder {

    private long groupId;
    private GitLabAccessLevel groupAccess;
    private LocalDate expiresAt;
    private Long memberRoleId;

    private GitLabProjectSharePayloadBuilder() {}

    public static GitLabProjectSharePayloadBuilder builder() {
        return new GitLabProjectSharePayloadBuilder();
    }

    public static GitLabProjectSharePayloadBuilder builder(final GitLabProjectSharePayload from) {
        return new GitLabProjectSharePayloadBuilder()
                .groupId(from.groupId())
                .groupAccess(from.groupAccess())
                .expiresAt(from.expiresAt())
                .memberRoleId(from.memberRoleId());
    }

    public GitLabProjectSharePayloadBuilder groupId(final long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabProjectSharePayloadBuilder groupAccess(final GitLabAccessLevel groupAccess) {
        this.groupAccess = groupAccess;
        return this;
    }

    public GitLabProjectSharePayloadBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabProjectSharePayloadBuilder memberRoleId(final Long memberRoleId) {
        this.memberRoleId = memberRoleId;
        return this;
    }

    public GitLabProjectSharePayload build() {
        return new GitLabProjectSharePayload(groupId, groupAccess, expiresAt, memberRoleId);
    }
}
