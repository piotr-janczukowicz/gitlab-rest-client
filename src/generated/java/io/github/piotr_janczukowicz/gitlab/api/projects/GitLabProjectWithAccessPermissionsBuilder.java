package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWithAccessPermissionsBuilder {

    private GitLabProjectAccess projectAccess;
    private GitLabGroupAccess groupAccess;

    private GitLabProjectWithAccessPermissionsBuilder() {}

    public static GitLabProjectWithAccessPermissionsBuilder builder() {
        return new GitLabProjectWithAccessPermissionsBuilder();
    }

    public static GitLabProjectWithAccessPermissionsBuilder builder(final GitLabProjectWithAccessPermissions from) {
        return new GitLabProjectWithAccessPermissionsBuilder()
                .projectAccess(from.projectAccess())
                .groupAccess(from.groupAccess());
    }

    public GitLabProjectWithAccessPermissionsBuilder projectAccess(final GitLabProjectAccess projectAccess) {
        this.projectAccess = projectAccess;
        return this;
    }

    public GitLabProjectWithAccessPermissionsBuilder groupAccess(final GitLabGroupAccess groupAccess) {
        this.groupAccess = groupAccess;
        return this;
    }

    public GitLabProjectWithAccessPermissions build() {
        return new GitLabProjectWithAccessPermissions(projectAccess, groupAccess);
    }
}
