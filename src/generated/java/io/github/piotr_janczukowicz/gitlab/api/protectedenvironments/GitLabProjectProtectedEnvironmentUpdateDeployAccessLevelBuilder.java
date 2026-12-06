package io.github.piotr_janczukowicz.gitlab.api.protectedenvironments;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectProtectedEnvironmentUpdateDeployAccessLevelBuilder {

    private Long userId;
    private Long groupId;
    private GitLabProjectProtectedEnvironmentUpdateDeployAccessLevelGroupInheritanceType groupInheritanceType;
    private Long id;
    private Boolean destroy;
    private GitLabProjectProtectedEnvironmentUpdateDeployAccessLevelAccessLevel accessLevel;

    private GitLabProjectProtectedEnvironmentUpdateDeployAccessLevelBuilder() {}

    public static GitLabProjectProtectedEnvironmentUpdateDeployAccessLevelBuilder builder() {
        return new GitLabProjectProtectedEnvironmentUpdateDeployAccessLevelBuilder();
    }

    public static GitLabProjectProtectedEnvironmentUpdateDeployAccessLevelBuilder builder(final GitLabProjectProtectedEnvironmentUpdateDeployAccessLevel from) {
        return new GitLabProjectProtectedEnvironmentUpdateDeployAccessLevelBuilder()
                .userId(from.userId())
                .groupId(from.groupId())
                .groupInheritanceType(from.groupInheritanceType())
                .id(from.id())
                .destroy(from.destroy())
                .accessLevel(from.accessLevel());
    }

    public GitLabProjectProtectedEnvironmentUpdateDeployAccessLevelBuilder userId(final Long userId) {
        this.userId = userId;
        return this;
    }

    public GitLabProjectProtectedEnvironmentUpdateDeployAccessLevelBuilder groupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabProjectProtectedEnvironmentUpdateDeployAccessLevelBuilder groupInheritanceType(final GitLabProjectProtectedEnvironmentUpdateDeployAccessLevelGroupInheritanceType groupInheritanceType) {
        this.groupInheritanceType = groupInheritanceType;
        return this;
    }

    public GitLabProjectProtectedEnvironmentUpdateDeployAccessLevelBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabProjectProtectedEnvironmentUpdateDeployAccessLevelBuilder destroy(final Boolean destroy) {
        this.destroy = destroy;
        return this;
    }

    public GitLabProjectProtectedEnvironmentUpdateDeployAccessLevelBuilder accessLevel(final GitLabProjectProtectedEnvironmentUpdateDeployAccessLevelAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabProjectProtectedEnvironmentUpdateDeployAccessLevel build() {
        return new GitLabProjectProtectedEnvironmentUpdateDeployAccessLevel(userId, groupId, groupInheritanceType, id, destroy, accessLevel);
    }
}
