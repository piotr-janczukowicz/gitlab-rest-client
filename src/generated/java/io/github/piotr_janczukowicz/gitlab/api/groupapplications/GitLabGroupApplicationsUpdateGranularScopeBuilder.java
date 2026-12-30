package io.github.piotr_janczukowicz.gitlab.api.groupapplications;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupApplicationsUpdateGranularScopeBuilder {

    private GitLabGroupApplicationsUpdateGranularScopeAccess access;
    private List<String> permissions;
    private List<Long> projectIds;
    private List<Long> groupIds;

    private GitLabGroupApplicationsUpdateGranularScopeBuilder() {}

    public static GitLabGroupApplicationsUpdateGranularScopeBuilder builder() {
        return new GitLabGroupApplicationsUpdateGranularScopeBuilder();
    }

    public static GitLabGroupApplicationsUpdateGranularScopeBuilder builder(final GitLabGroupApplicationsUpdateGranularScope from) {
        return new GitLabGroupApplicationsUpdateGranularScopeBuilder()
                .access(from.access())
                .permissions(from.permissions())
                .projectIds(from.projectIds())
                .groupIds(from.groupIds());
    }

    public GitLabGroupApplicationsUpdateGranularScopeBuilder access(final GitLabGroupApplicationsUpdateGranularScopeAccess access) {
        this.access = access;
        return this;
    }

    public GitLabGroupApplicationsUpdateGranularScopeBuilder permissions(final List<String> permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitLabGroupApplicationsUpdateGranularScopeBuilder projectIds(final List<Long> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabGroupApplicationsUpdateGranularScopeBuilder groupIds(final List<Long> groupIds) {
        this.groupIds = groupIds;
        return this;
    }

    public GitLabGroupApplicationsUpdateGranularScope build() {
        return new GitLabGroupApplicationsUpdateGranularScope(access, permissions, projectIds, groupIds);
    }
}
