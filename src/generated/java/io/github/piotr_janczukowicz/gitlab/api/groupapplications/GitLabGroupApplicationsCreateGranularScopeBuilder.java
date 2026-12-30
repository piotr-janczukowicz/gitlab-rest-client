package io.github.piotr_janczukowicz.gitlab.api.groupapplications;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupApplicationsCreateGranularScopeBuilder {

    private GitLabGroupApplicationsCreateGranularScopeAccess access;
    private List<String> permissions;
    private List<Long> projectIds;
    private List<Long> groupIds;

    private GitLabGroupApplicationsCreateGranularScopeBuilder() {}

    public static GitLabGroupApplicationsCreateGranularScopeBuilder builder() {
        return new GitLabGroupApplicationsCreateGranularScopeBuilder();
    }

    public static GitLabGroupApplicationsCreateGranularScopeBuilder builder(final GitLabGroupApplicationsCreateGranularScope from) {
        return new GitLabGroupApplicationsCreateGranularScopeBuilder()
                .access(from.access())
                .permissions(from.permissions())
                .projectIds(from.projectIds())
                .groupIds(from.groupIds());
    }

    public GitLabGroupApplicationsCreateGranularScopeBuilder access(final GitLabGroupApplicationsCreateGranularScopeAccess access) {
        this.access = access;
        return this;
    }

    public GitLabGroupApplicationsCreateGranularScopeBuilder permissions(final List<String> permissions) {
        this.permissions = permissions;
        return this;
    }

    public GitLabGroupApplicationsCreateGranularScopeBuilder projectIds(final List<Long> projectIds) {
        this.projectIds = projectIds;
        return this;
    }

    public GitLabGroupApplicationsCreateGranularScopeBuilder groupIds(final List<Long> groupIds) {
        this.groupIds = groupIds;
        return this;
    }

    public GitLabGroupApplicationsCreateGranularScope build() {
        return new GitLabGroupApplicationsCreateGranularScope(access, permissions, projectIds, groupIds);
    }
}
