package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGranularScopeBuilder {

    private String access;
    private List<String> permissions;
    private Long projectId;
    private Long groupId;

    private GitLabGranularScopeBuilder() {}

    public static GitLabGranularScopeBuilder builder() {
        return new GitLabGranularScopeBuilder();
    }

    public static GitLabGranularScopeBuilder builder(final GitLabGranularScope from) {
        return new GitLabGranularScopeBuilder()
                .access(from.access())
                .permissions(from.permissions())
                .projectId(from.projectId())
                .groupId(from.groupId());
    }

    public GitLabGranularScopeBuilder access(final String access) {
        this.access = access;
        return this;
    }

    public GitLabGranularScopeBuilder permissions(final List<String> permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitLabGranularScopeBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabGranularScopeBuilder groupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabGranularScope build() {
        return new GitLabGranularScope(access, permissions, projectId, groupId);
    }
}
