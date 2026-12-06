package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProtectedRefAccessBuilder {

    private Long id;
    private GitLabProtectedRefAccessLevel accessLevel;
    private String accessLevelDescription;
    private Long deployKeyId;
    private Long userId;
    private Long groupId;
    private Long memberRoleId;
    private String memberRoleName;

    private GitLabProtectedRefAccessBuilder() {}

    public static GitLabProtectedRefAccessBuilder builder() {
        return new GitLabProtectedRefAccessBuilder();
    }

    public static GitLabProtectedRefAccessBuilder builder(final GitLabProtectedRefAccess from) {
        return new GitLabProtectedRefAccessBuilder()
                .id(from.id())
                .accessLevel(from.accessLevel())
                .accessLevelDescription(from.accessLevelDescription())
                .deployKeyId(from.deployKeyId())
                .userId(from.userId())
                .groupId(from.groupId())
                .memberRoleId(from.memberRoleId())
                .memberRoleName(from.memberRoleName());
    }

    public GitLabProtectedRefAccessBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabProtectedRefAccessBuilder accessLevel(final GitLabProtectedRefAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabProtectedRefAccessBuilder accessLevelDescription(final String accessLevelDescription) {
        this.accessLevelDescription = accessLevelDescription;
        return this;
    }

    public GitLabProtectedRefAccessBuilder deployKeyId(final Long deployKeyId) {
        this.deployKeyId = deployKeyId;
        return this;
    }

    public GitLabProtectedRefAccessBuilder userId(final Long userId) {
        this.userId = userId;
        return this;
    }

    public GitLabProtectedRefAccessBuilder groupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabProtectedRefAccessBuilder memberRoleId(final Long memberRoleId) {
        this.memberRoleId = memberRoleId;
        return this;
    }

    public GitLabProtectedRefAccessBuilder memberRoleName(final String memberRoleName) {
        this.memberRoleName = memberRoleName;
        return this;
    }

    public GitLabProtectedRefAccess build() {
        return new GitLabProtectedRefAccess(id, accessLevel, accessLevelDescription, deployKeyId, userId, groupId, memberRoleId, memberRoleName);
    }
}
