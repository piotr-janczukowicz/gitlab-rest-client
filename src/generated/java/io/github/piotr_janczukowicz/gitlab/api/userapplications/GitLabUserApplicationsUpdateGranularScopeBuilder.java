package io.github.piotr_janczukowicz.gitlab.api.userapplications;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabUserApplicationsUpdateGranularScopeBuilder {

    private GitLabUserApplicationsUpdateGranularScopeAccess access;
    private List<String> permissions;
    private List<Long> projectIds;
    private List<Long> groupIds;

    private GitLabUserApplicationsUpdateGranularScopeBuilder() {}

    public static GitLabUserApplicationsUpdateGranularScopeBuilder builder() {
        return new GitLabUserApplicationsUpdateGranularScopeBuilder();
    }

    public static GitLabUserApplicationsUpdateGranularScopeBuilder builder(final GitLabUserApplicationsUpdateGranularScope from) {
        return new GitLabUserApplicationsUpdateGranularScopeBuilder()
                .access(from.access())
                .permissions(from.permissions())
                .projectIds(from.projectIds())
                .groupIds(from.groupIds());
    }

    public GitLabUserApplicationsUpdateGranularScopeBuilder access(final GitLabUserApplicationsUpdateGranularScopeAccess access) {
        this.access = access;
        return this;
    }

    public GitLabUserApplicationsUpdateGranularScopeBuilder permissions(final List<String> permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitLabUserApplicationsUpdateGranularScopeBuilder projectIds(final List<Long> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabUserApplicationsUpdateGranularScopeBuilder groupIds(final List<Long> groupIds) {
        this.groupIds = groupIds;
        return this;
    }

    public GitLabUserApplicationsUpdateGranularScope build() {
        return new GitLabUserApplicationsUpdateGranularScope(access, permissions, projectIds, groupIds);
    }
}
