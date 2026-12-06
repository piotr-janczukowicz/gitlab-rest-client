package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProtectedEnvironmentsDeployAccessLevelBuilder {

    private Long id;
    private Integer accessLevel;
    private String accessLevelDescription;
    private Long deployKeyId;
    private Long userId;
    private Long groupId;
    private Long memberRoleId;
    private String memberRoleName;
    private Integer groupInheritanceType;

    private GitLabProtectedEnvironmentsDeployAccessLevelBuilder() {}

    public static GitLabProtectedEnvironmentsDeployAccessLevelBuilder builder() {
        return new GitLabProtectedEnvironmentsDeployAccessLevelBuilder();
    }

    public static GitLabProtectedEnvironmentsDeployAccessLevelBuilder builder(final GitLabProtectedEnvironmentsDeployAccessLevel from) {
        return new GitLabProtectedEnvironmentsDeployAccessLevelBuilder()
                .id(from.id())
                .accessLevel(from.accessLevel())
                .accessLevelDescription(from.accessLevelDescription())
                .deployKeyId(from.deployKeyId())
                .userId(from.userId())
                .groupId(from.groupId())
                .memberRoleId(from.memberRoleId())
                .memberRoleName(from.memberRoleName())
                .groupInheritanceType(from.groupInheritanceType());
    }

    public GitLabProtectedEnvironmentsDeployAccessLevelBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabProtectedEnvironmentsDeployAccessLevelBuilder accessLevel(final Integer accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabProtectedEnvironmentsDeployAccessLevelBuilder accessLevelDescription(final String accessLevelDescription) {
        this.accessLevelDescription = accessLevelDescription;
        return this;
    }

    public GitLabProtectedEnvironmentsDeployAccessLevelBuilder deployKeyId(final Long deployKeyId) {
        this.deployKeyId = deployKeyId;
        return this;
    }

    public GitLabProtectedEnvironmentsDeployAccessLevelBuilder userId(final Long userId) {
        this.userId = userId;
        return this;
    }

    public GitLabProtectedEnvironmentsDeployAccessLevelBuilder groupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabProtectedEnvironmentsDeployAccessLevelBuilder memberRoleId(final Long memberRoleId) {
        this.memberRoleId = memberRoleId;
        return this;
    }

    public GitLabProtectedEnvironmentsDeployAccessLevelBuilder memberRoleName(final String memberRoleName) {
        this.memberRoleName = memberRoleName;
        return this;
    }

    public GitLabProtectedEnvironmentsDeployAccessLevelBuilder groupInheritanceType(final Integer groupInheritanceType) {
        this.groupInheritanceType = groupInheritanceType;
        return this;
    }

    public GitLabProtectedEnvironmentsDeployAccessLevel build() {
        return new GitLabProtectedEnvironmentsDeployAccessLevel(id, accessLevel, accessLevelDescription, deployKeyId, userId, groupId, memberRoleId, memberRoleName, groupInheritanceType);
    }
}
