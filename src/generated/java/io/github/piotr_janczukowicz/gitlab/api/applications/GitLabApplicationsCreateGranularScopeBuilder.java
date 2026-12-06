package io.github.piotr_janczukowicz.gitlab.api.applications;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabApplicationsCreateGranularScopeBuilder {

    private GitLabApplicationsCreateGranularScopeAccess access;
    private List<String> permissions;
    private List<Long> projectIds;
    private List<Long> groupIds;

    private GitLabApplicationsCreateGranularScopeBuilder() {}

    public static GitLabApplicationsCreateGranularScopeBuilder builder() {
        return new GitLabApplicationsCreateGranularScopeBuilder();
    }

    public static GitLabApplicationsCreateGranularScopeBuilder builder(final GitLabApplicationsCreateGranularScope from) {
        return new GitLabApplicationsCreateGranularScopeBuilder()
                .access(from.access())
                .permissions(from.permissions())
                .projectIds(from.projectIds())
                .groupIds(from.groupIds());
    }

    public GitLabApplicationsCreateGranularScopeBuilder access(final GitLabApplicationsCreateGranularScopeAccess access) {
        this.access = access;
        return this;
    }

    public GitLabApplicationsCreateGranularScopeBuilder permissions(final List<String> permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitLabApplicationsCreateGranularScopeBuilder projectIds(final List<Long> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabApplicationsCreateGranularScopeBuilder groupIds(final List<Long> groupIds) {
        this.groupIds = groupIds;
        return this;
    }

    public GitLabApplicationsCreateGranularScope build() {
        return new GitLabApplicationsCreateGranularScope(access, permissions, projectIds, groupIds);
    }
}
