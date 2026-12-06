package io.github.piotr_janczukowicz.gitlab.api.users;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabUsersCreateImpersonationTokenGranularScopeBuilder {

    private GitLabUsersCreateImpersonationTokenGranularScopeAccess access;
    private List<String> permissions;
    private List<Long> projectIds;
    private List<Long> groupIds;

    private GitLabUsersCreateImpersonationTokenGranularScopeBuilder() {}

    public static GitLabUsersCreateImpersonationTokenGranularScopeBuilder builder() {
        return new GitLabUsersCreateImpersonationTokenGranularScopeBuilder();
    }

    public static GitLabUsersCreateImpersonationTokenGranularScopeBuilder builder(final GitLabUsersCreateImpersonationTokenGranularScope from) {
        return new GitLabUsersCreateImpersonationTokenGranularScopeBuilder()
                .access(from.access())
                .permissions(from.permissions())
                .projectIds(from.projectIds())
                .groupIds(from.groupIds());
    }

    public GitLabUsersCreateImpersonationTokenGranularScopeBuilder access(final GitLabUsersCreateImpersonationTokenGranularScopeAccess access) {
        this.access = access;
        return this;
    }

    public GitLabUsersCreateImpersonationTokenGranularScopeBuilder permissions(final List<String> permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitLabUsersCreateImpersonationTokenGranularScopeBuilder projectIds(final List<Long> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabUsersCreateImpersonationTokenGranularScopeBuilder groupIds(final List<Long> groupIds) {
        this.groupIds = groupIds;
        return this;
    }

    public GitLabUsersCreateImpersonationTokenGranularScope build() {
        return new GitLabUsersCreateImpersonationTokenGranularScope(access, permissions, projectIds, groupIds);
    }
}
