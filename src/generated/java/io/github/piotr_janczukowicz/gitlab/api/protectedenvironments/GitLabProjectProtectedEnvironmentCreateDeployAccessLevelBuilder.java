package io.github.piotr_janczukowicz.gitlab.api.protectedenvironments;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectProtectedEnvironmentCreateDeployAccessLevelBuilder {

    private Long userId;
    private Long groupId;
    private GitLabProjectProtectedEnvironmentCreateDeployAccessLevelGroupInheritanceType groupInheritanceType;
    private GitLabProjectProtectedEnvironmentCreateDeployAccessLevelAccessLevel accessLevel;

    private GitLabProjectProtectedEnvironmentCreateDeployAccessLevelBuilder() {}

    public static GitLabProjectProtectedEnvironmentCreateDeployAccessLevelBuilder builder() {
        return new GitLabProjectProtectedEnvironmentCreateDeployAccessLevelBuilder();
    }

    public static GitLabProjectProtectedEnvironmentCreateDeployAccessLevelBuilder builder(final GitLabProjectProtectedEnvironmentCreateDeployAccessLevel from) {
        return new GitLabProjectProtectedEnvironmentCreateDeployAccessLevelBuilder()
                .userId(from.userId())
                .groupId(from.groupId())
                .groupInheritanceType(from.groupInheritanceType())
                .accessLevel(from.accessLevel());
    }

    public GitLabProjectProtectedEnvironmentCreateDeployAccessLevelBuilder userId(final Long userId) {
        this.userId = userId;
        return this;
    }

    public GitLabProjectProtectedEnvironmentCreateDeployAccessLevelBuilder groupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabProjectProtectedEnvironmentCreateDeployAccessLevelBuilder groupInheritanceType(final GitLabProjectProtectedEnvironmentCreateDeployAccessLevelGroupInheritanceType groupInheritanceType) {
        this.groupInheritanceType = groupInheritanceType;
        return this;
    }

    public GitLabProjectProtectedEnvironmentCreateDeployAccessLevelBuilder accessLevel(final GitLabProjectProtectedEnvironmentCreateDeployAccessLevelAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabProjectProtectedEnvironmentCreateDeployAccessLevel build() {
        return new GitLabProjectProtectedEnvironmentCreateDeployAccessLevel(userId, groupId, groupInheritanceType, accessLevel);
    }
}
