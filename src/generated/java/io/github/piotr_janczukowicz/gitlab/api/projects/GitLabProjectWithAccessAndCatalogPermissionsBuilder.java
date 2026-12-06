package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectWithAccessAndCatalogPermissionsBuilder {

    private GitLabProjectAccess projectAccess;
    private GitLabGroupAccess groupAccess;

    private GitLabProjectWithAccessAndCatalogPermissionsBuilder() {}

    public static GitLabProjectWithAccessAndCatalogPermissionsBuilder builder() {
        return new GitLabProjectWithAccessAndCatalogPermissionsBuilder();
    }

    public static GitLabProjectWithAccessAndCatalogPermissionsBuilder builder(final GitLabProjectWithAccessAndCatalogPermissions from) {
        return new GitLabProjectWithAccessAndCatalogPermissionsBuilder()
                .projectAccess(from.projectAccess())
                .groupAccess(from.groupAccess());
    }

    public GitLabProjectWithAccessAndCatalogPermissionsBuilder projectAccess(final GitLabProjectAccess projectAccess) {
        this.projectAccess = projectAccess;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogPermissionsBuilder groupAccess(final GitLabGroupAccess groupAccess) {
        this.groupAccess = groupAccess;
        return this;
    }

    public GitLabProjectWithAccessAndCatalogPermissions build() {
        return new GitLabProjectWithAccessAndCatalogPermissions(projectAccess, groupAccess);
    }
}
