package io.github.piotr_janczukowicz.gitlab.api.usertokens;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabUserTokensCreateGranularScopeBuilder {

    private GitLabUserTokensCreateGranularScopeAccess access;
    private List<String> permissions;
    private List<Long> projectIds;
    private List<Long> groupIds;

    private GitLabUserTokensCreateGranularScopeBuilder() {}

    public static GitLabUserTokensCreateGranularScopeBuilder builder() {
        return new GitLabUserTokensCreateGranularScopeBuilder();
    }

    public static GitLabUserTokensCreateGranularScopeBuilder builder(final GitLabUserTokensCreateGranularScope from) {
        return new GitLabUserTokensCreateGranularScopeBuilder()
                .access(from.access())
                .permissions(from.permissions())
                .projectIds(from.projectIds())
                .groupIds(from.groupIds());
    }

    public GitLabUserTokensCreateGranularScopeBuilder access(final GitLabUserTokensCreateGranularScopeAccess access) {
        this.access = access;
        return this;
    }

    public GitLabUserTokensCreateGranularScopeBuilder permissions(final List<String> permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitLabUserTokensCreateGranularScopeBuilder projectIds(final List<Long> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabUserTokensCreateGranularScopeBuilder groupIds(final List<Long> groupIds) {
        this.groupIds = groupIds;
        return this;
    }

    public GitLabUserTokensCreateGranularScope build() {
        return new GitLabUserTokensCreateGranularScope(access, permissions, projectIds, groupIds);
    }
}
