package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedenvironments;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupProtectedEnvironmentCreateDeployAccessLevelBuilder {

    private Long userId;
    private Long groupId;
    private GitLabGroupProtectedEnvironmentCreateDeployAccessLevelGroupInheritanceType groupInheritanceType;
    private GitLabGroupProtectedEnvironmentCreateDeployAccessLevelAccessLevel accessLevel;

    private GitLabGroupProtectedEnvironmentCreateDeployAccessLevelBuilder() {}

    public static GitLabGroupProtectedEnvironmentCreateDeployAccessLevelBuilder builder() {
        return new GitLabGroupProtectedEnvironmentCreateDeployAccessLevelBuilder();
    }

    public static GitLabGroupProtectedEnvironmentCreateDeployAccessLevelBuilder builder(final GitLabGroupProtectedEnvironmentCreateDeployAccessLevel from) {
        return new GitLabGroupProtectedEnvironmentCreateDeployAccessLevelBuilder()
                .userId(from.userId())
                .groupId(from.groupId())
                .groupInheritanceType(from.groupInheritanceType())
                .accessLevel(from.accessLevel());
    }

    public GitLabGroupProtectedEnvironmentCreateDeployAccessLevelBuilder userId(final Long userId) {
        this.userId = userId;
        return this;
    }

    public GitLabGroupProtectedEnvironmentCreateDeployAccessLevelBuilder groupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabGroupProtectedEnvironmentCreateDeployAccessLevelBuilder groupInheritanceType(final GitLabGroupProtectedEnvironmentCreateDeployAccessLevelGroupInheritanceType groupInheritanceType) {
        this.groupInheritanceType = groupInheritanceType;
        return this;
    }

    public GitLabGroupProtectedEnvironmentCreateDeployAccessLevelBuilder accessLevel(final GitLabGroupProtectedEnvironmentCreateDeployAccessLevelAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabGroupProtectedEnvironmentCreateDeployAccessLevel build() {
        return new GitLabGroupProtectedEnvironmentCreateDeployAccessLevel(userId, groupId, groupInheritanceType, accessLevel);
    }
}
