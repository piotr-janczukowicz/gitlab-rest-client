package io.github.piotr_janczukowicz.gitlab.api.protectedenvironments;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectProtectedEnvironmentCreateApprovalRuleBuilder {

    private Long userId;
    private Long groupId;
    private GitLabProjectProtectedEnvironmentCreateApprovalRuleGroupInheritanceType groupInheritanceType;
    private Long id;
    private Boolean destroy;
    private GitLabProjectProtectedEnvironmentCreateApprovalRuleAccessLevel accessLevel;
    private Integer requiredApprovals;

    private GitLabProjectProtectedEnvironmentCreateApprovalRuleBuilder() {}

    public static GitLabProjectProtectedEnvironmentCreateApprovalRuleBuilder builder() {
        return new GitLabProjectProtectedEnvironmentCreateApprovalRuleBuilder();
    }

    public static GitLabProjectProtectedEnvironmentCreateApprovalRuleBuilder builder(final GitLabProjectProtectedEnvironmentCreateApprovalRule from) {
        return new GitLabProjectProtectedEnvironmentCreateApprovalRuleBuilder()
                .userId(from.userId())
                .groupId(from.groupId())
                .groupInheritanceType(from.groupInheritanceType())
                .id(from.id())
                .destroy(from.destroy())
                .accessLevel(from.accessLevel())
                .requiredApprovals(from.requiredApprovals());
    }

    public GitLabProjectProtectedEnvironmentCreateApprovalRuleBuilder userId(final Long userId) {
        this.userId = userId;
        return this;
    }

    public GitLabProjectProtectedEnvironmentCreateApprovalRuleBuilder groupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabProjectProtectedEnvironmentCreateApprovalRuleBuilder groupInheritanceType(final GitLabProjectProtectedEnvironmentCreateApprovalRuleGroupInheritanceType groupInheritanceType) {
        this.groupInheritanceType = groupInheritanceType;
        return this;
    }

    public GitLabProjectProtectedEnvironmentCreateApprovalRuleBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabProjectProtectedEnvironmentCreateApprovalRuleBuilder destroy(final Boolean destroy) {
        this.destroy = destroy;
        return this;
    }

    public GitLabProjectProtectedEnvironmentCreateApprovalRuleBuilder accessLevel(final GitLabProjectProtectedEnvironmentCreateApprovalRuleAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabProjectProtectedEnvironmentCreateApprovalRuleBuilder requiredApprovals(final Integer requiredApprovals) {
        this.requiredApprovals = requiredApprovals;
        return this;
    }

    public GitLabProjectProtectedEnvironmentCreateApprovalRule build() {
        return new GitLabProjectProtectedEnvironmentCreateApprovalRule(userId, groupId, groupInheritanceType, id, destroy, accessLevel, requiredApprovals);
    }
}
