package io.github.piotr_janczukowicz.gitlab.api.personalaccesstokens;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabPersonalAccessTokenCreateGranularScopeBuilder {

    private GitLabPersonalAccessTokenCreateGranularScopeAccess access;
    private List<String> permissions;
    private List<Long> projectIds;
    private List<Long> groupIds;

    private GitLabPersonalAccessTokenCreateGranularScopeBuilder() {}

    public static GitLabPersonalAccessTokenCreateGranularScopeBuilder builder() {
        return new GitLabPersonalAccessTokenCreateGranularScopeBuilder();
    }

    public static GitLabPersonalAccessTokenCreateGranularScopeBuilder builder(final GitLabPersonalAccessTokenCreateGranularScope from) {
        return new GitLabPersonalAccessTokenCreateGranularScopeBuilder()
                .access(from.access())
                .permissions(from.permissions())
                .projectIds(from.projectIds())
                .groupIds(from.groupIds());
    }

    public GitLabPersonalAccessTokenCreateGranularScopeBuilder access(final GitLabPersonalAccessTokenCreateGranularScopeAccess access) {
        this.access = access;
        return this;
    }

    public GitLabPersonalAccessTokenCreateGranularScopeBuilder permissions(final List<String> permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitLabPersonalAccessTokenCreateGranularScopeBuilder projectIds(final List<Long> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabPersonalAccessTokenCreateGranularScopeBuilder groupIds(final List<Long> groupIds) {
        this.groupIds = groupIds;
        return this;
    }

    public GitLabPersonalAccessTokenCreateGranularScope build() {
        return new GitLabPersonalAccessTokenCreateGranularScope(access, permissions, projectIds, groupIds);
    }
}
