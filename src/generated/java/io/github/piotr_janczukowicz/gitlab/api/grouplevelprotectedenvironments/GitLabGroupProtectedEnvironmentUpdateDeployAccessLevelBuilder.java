package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedenvironments;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelBuilder {

    private Long userId;
    private Long groupId;
    private GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelGroupInheritanceType groupInheritanceType;
    private Long id;
    private Boolean destroy;
    private GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelAccessLevel accessLevel;

    private GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelBuilder() {}

    public static GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelBuilder builder() {
        return new GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelBuilder();
    }

    public static GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelBuilder builder(final GitLabGroupProtectedEnvironmentUpdateDeployAccessLevel from) {
        return new GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelBuilder()
                .userId(from.userId())
                .groupId(from.groupId())
                .groupInheritanceType(from.groupInheritanceType())
                .id(from.id())
                .destroy(from.destroy())
                .accessLevel(from.accessLevel());
    }

    public GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelBuilder userId(final Long userId) {
        this.userId = userId;
        return this;
    }

    public GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelBuilder groupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelBuilder groupInheritanceType(final GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelGroupInheritanceType groupInheritanceType) {
        this.groupInheritanceType = groupInheritanceType;
        return this;
    }

    public GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelBuilder destroy(final Boolean destroy) {
        this.destroy = destroy;
        return this;
    }

    public GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelBuilder accessLevel(final GitLabGroupProtectedEnvironmentUpdateDeployAccessLevelAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabGroupProtectedEnvironmentUpdateDeployAccessLevel build() {
        return new GitLabGroupProtectedEnvironmentUpdateDeployAccessLevel(userId, groupId, groupInheritanceType, id, destroy, accessLevel);
    }
}
