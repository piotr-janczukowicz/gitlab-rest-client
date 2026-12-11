package io.github.piotr_janczukowicz.gitlab.api.userapplications;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabUserApplicationsCreateGranularScopeBuilder {

    private GitLabUserApplicationsCreateGranularScopeAccess access;
    private List<String> permissions;
    private List<Long> projectIds;
    private List<Long> groupIds;

    private GitLabUserApplicationsCreateGranularScopeBuilder() {}

    public static GitLabUserApplicationsCreateGranularScopeBuilder builder() {
        return new GitLabUserApplicationsCreateGranularScopeBuilder();
    }

    public static GitLabUserApplicationsCreateGranularScopeBuilder builder(final GitLabUserApplicationsCreateGranularScope from) {
        return new GitLabUserApplicationsCreateGranularScopeBuilder()
                .access(from.access())
                .permissions(from.permissions())
                .projectIds(from.projectIds())
                .groupIds(from.groupIds());
    }

    public GitLabUserApplicationsCreateGranularScopeBuilder access(final GitLabUserApplicationsCreateGranularScopeAccess access) {
        this.access = access;
        return this;
    }

    public GitLabUserApplicationsCreateGranularScopeBuilder permissions(final List<String> permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitLabUserApplicationsCreateGranularScopeBuilder projectIds(final List<Long> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabUserApplicationsCreateGranularScopeBuilder groupIds(final List<Long> groupIds) {
        this.groupIds = groupIds;
        return this;
    }

    public GitLabUserApplicationsCreateGranularScope build() {
        return new GitLabUserApplicationsCreateGranularScope(access, permissions, projectIds, groupIds);
    }
}
