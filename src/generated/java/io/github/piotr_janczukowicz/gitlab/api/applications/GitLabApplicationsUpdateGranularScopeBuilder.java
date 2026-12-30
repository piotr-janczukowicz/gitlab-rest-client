package io.github.piotr_janczukowicz.gitlab.api.applications;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabApplicationsUpdateGranularScopeBuilder {

    private GitLabApplicationsUpdateGranularScopeAccess access;
    private List<String> permissions;
    private List<Long> projectIds;
    private List<Long> groupIds;

    private GitLabApplicationsUpdateGranularScopeBuilder() {}

    public static GitLabApplicationsUpdateGranularScopeBuilder builder() {
        return new GitLabApplicationsUpdateGranularScopeBuilder();
    }

    public static GitLabApplicationsUpdateGranularScopeBuilder builder(final GitLabApplicationsUpdateGranularScope from) {
        return new GitLabApplicationsUpdateGranularScopeBuilder()
                .access(from.access())
                .permissions(from.permissions())
                .projectIds(from.projectIds())
                .groupIds(from.groupIds());
    }

    public GitLabApplicationsUpdateGranularScopeBuilder access(final GitLabApplicationsUpdateGranularScopeAccess access) {
        this.access = access;
        return this;
    }

    public GitLabApplicationsUpdateGranularScopeBuilder permissions(final List<String> permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitLabApplicationsUpdateGranularScopeBuilder projectIds(final List<Long> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabApplicationsUpdateGranularScopeBuilder groupIds(final List<Long> groupIds) {
        this.groupIds = groupIds;
        return this;
    }

    public GitLabApplicationsUpdateGranularScope build() {
        return new GitLabApplicationsUpdateGranularScope(access, permissions, projectIds, groupIds);
    }
}
