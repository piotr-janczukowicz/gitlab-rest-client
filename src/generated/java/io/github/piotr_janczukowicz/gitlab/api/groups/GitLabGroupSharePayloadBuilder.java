package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAccessLevel;
import java.time.LocalDate;

@Generated
public final class GitLabGroupSharePayloadBuilder {

    private long groupId;
    private GitLabAccessLevel groupAccess;
    private LocalDate expiresAt;
    private Long memberRoleId;

    private GitLabGroupSharePayloadBuilder() {}

    public static GitLabGroupSharePayloadBuilder builder() {
        return new GitLabGroupSharePayloadBuilder();
    }

    public static GitLabGroupSharePayloadBuilder builder(final GitLabGroupSharePayload from) {
        return new GitLabGroupSharePayloadBuilder()
                .groupId(from.groupId())
                .groupAccess(from.groupAccess())
                .expiresAt(from.expiresAt())
                .memberRoleId(from.memberRoleId());
    }

    public GitLabGroupSharePayloadBuilder groupId(final long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabGroupSharePayloadBuilder groupAccess(final GitLabAccessLevel groupAccess) {
        this.groupAccess = groupAccess;
        return this;
    }

    public GitLabGroupSharePayloadBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabGroupSharePayloadBuilder memberRoleId(final Long memberRoleId) {
        this.memberRoleId = memberRoleId;
        return this;
    }

    public GitLabGroupSharePayload build() {
        return new GitLabGroupSharePayload(groupId, groupAccess, expiresAt, memberRoleId);
    }
}
