package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedenvironments;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupProtectedEnvironmentCreateApprovalRuleBuilder {

    private Long userId;
    private Long groupId;
    private GitLabGroupProtectedEnvironmentCreateApprovalRuleGroupInheritanceType groupInheritanceType;
    private Long id;
    private Boolean destroy;
    private GitLabGroupProtectedEnvironmentCreateApprovalRuleAccessLevel accessLevel;
    private Integer requiredApprovals;

    private GitLabGroupProtectedEnvironmentCreateApprovalRuleBuilder() {}

    public static GitLabGroupProtectedEnvironmentCreateApprovalRuleBuilder builder() {
        return new GitLabGroupProtectedEnvironmentCreateApprovalRuleBuilder();
    }

    public static GitLabGroupProtectedEnvironmentCreateApprovalRuleBuilder builder(final GitLabGroupProtectedEnvironmentCreateApprovalRule from) {
        return new GitLabGroupProtectedEnvironmentCreateApprovalRuleBuilder()
                .userId(from.userId())
                .groupId(from.groupId())
                .groupInheritanceType(from.groupInheritanceType())
                .id(from.id())
                .destroy(from.destroy())
                .accessLevel(from.accessLevel())
                .requiredApprovals(from.requiredApprovals());
    }

    public GitLabGroupProtectedEnvironmentCreateApprovalRuleBuilder userId(final Long userId) {
        this.userId = userId;
        return this;
    }

    public GitLabGroupProtectedEnvironmentCreateApprovalRuleBuilder groupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabGroupProtectedEnvironmentCreateApprovalRuleBuilder groupInheritanceType(final GitLabGroupProtectedEnvironmentCreateApprovalRuleGroupInheritanceType groupInheritanceType) {
        this.groupInheritanceType = groupInheritanceType;
        return this;
    }

    public GitLabGroupProtectedEnvironmentCreateApprovalRuleBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabGroupProtectedEnvironmentCreateApprovalRuleBuilder destroy(final Boolean destroy) {
        this.destroy = destroy;
        return this;
    }

    public GitLabGroupProtectedEnvironmentCreateApprovalRuleBuilder accessLevel(final GitLabGroupProtectedEnvironmentCreateApprovalRuleAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabGroupProtectedEnvironmentCreateApprovalRuleBuilder requiredApprovals(final Integer requiredApprovals) {
        this.requiredApprovals = requiredApprovals;
        return this;
    }

    public GitLabGroupProtectedEnvironmentCreateApprovalRule build() {
        return new GitLabGroupProtectedEnvironmentCreateApprovalRule(userId, groupId, groupInheritanceType, id, destroy, accessLevel, requiredApprovals);
    }
}
