package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabAccessLevel;
import java.time.LocalDate;

@Generated
public final class GitLabProjectGroupLinkBuilder {

    private Long id;
    private Long projectId;
    private Long groupId;
    private GitLabAccessLevel groupAccess;
    private LocalDate expiresAt;
    private Long memberRoleId;

    private GitLabProjectGroupLinkBuilder() {}

    public static GitLabProjectGroupLinkBuilder builder() {
        return new GitLabProjectGroupLinkBuilder();
    }

    public static GitLabProjectGroupLinkBuilder builder(final GitLabProjectGroupLink from) {
        return new GitLabProjectGroupLinkBuilder()
                .id(from.id())
                .projectId(from.projectId())
                .groupId(from.groupId())
                .groupAccess(from.groupAccess())
                .expiresAt(from.expiresAt())
                .memberRoleId(from.memberRoleId());
    }

    public GitLabProjectGroupLinkBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabProjectGroupLinkBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabProjectGroupLinkBuilder groupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabProjectGroupLinkBuilder groupAccess(final GitLabAccessLevel groupAccess) {
        this.groupAccess = groupAccess;
        return this;
    }

    public GitLabProjectGroupLinkBuilder expiresAt(final LocalDate expiresAt) {
        this.expiresAt = expiresAt;
        return this;
    }

    public GitLabProjectGroupLinkBuilder memberRoleId(final Long memberRoleId) {
        this.memberRoleId = memberRoleId;
        return this;
    }

    public GitLabProjectGroupLink build() {
        return new GitLabProjectGroupLink(id, projectId, groupId, groupAccess, expiresAt, memberRoleId);
    }
}
