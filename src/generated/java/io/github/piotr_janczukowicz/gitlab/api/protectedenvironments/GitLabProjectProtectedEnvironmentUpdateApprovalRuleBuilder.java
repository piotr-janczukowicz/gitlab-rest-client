package io.github.piotr_janczukowicz.gitlab.api.protectedenvironments;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectProtectedEnvironmentUpdateApprovalRuleBuilder {

    private Long userId;
    private Long groupId;
    private GitLabProjectProtectedEnvironmentUpdateApprovalRuleGroupInheritanceType groupInheritanceType;
    private Long id;
    private Boolean destroy;
    private GitLabProjectProtectedEnvironmentUpdateApprovalRuleAccessLevel accessLevel;
    private Integer requiredApprovals;

    private GitLabProjectProtectedEnvironmentUpdateApprovalRuleBuilder() {}

    public static GitLabProjectProtectedEnvironmentUpdateApprovalRuleBuilder builder() {
        return new GitLabProjectProtectedEnvironmentUpdateApprovalRuleBuilder();
    }

    public static GitLabProjectProtectedEnvironmentUpdateApprovalRuleBuilder builder(final GitLabProjectProtectedEnvironmentUpdateApprovalRule from) {
        return new GitLabProjectProtectedEnvironmentUpdateApprovalRuleBuilder()
                .userId(from.userId())
                .groupId(from.groupId())
                .groupInheritanceType(from.groupInheritanceType())
                .id(from.id())
                .destroy(from.destroy())
                .accessLevel(from.accessLevel())
                .requiredApprovals(from.requiredApprovals());
    }

    public GitLabProjectProtectedEnvironmentUpdateApprovalRuleBuilder userId(final Long userId) {
        this.userId = userId;
        return this;
    }

    public GitLabProjectProtectedEnvironmentUpdateApprovalRuleBuilder groupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabProjectProtectedEnvironmentUpdateApprovalRuleBuilder groupInheritanceType(final GitLabProjectProtectedEnvironmentUpdateApprovalRuleGroupInheritanceType groupInheritanceType) {
        this.groupInheritanceType = groupInheritanceType;
        return this;
    }

    public GitLabProjectProtectedEnvironmentUpdateApprovalRuleBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabProjectProtectedEnvironmentUpdateApprovalRuleBuilder destroy(final Boolean destroy) {
        this.destroy = destroy;
        return this;
    }

    public GitLabProjectProtectedEnvironmentUpdateApprovalRuleBuilder accessLevel(final GitLabProjectProtectedEnvironmentUpdateApprovalRuleAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabProjectProtectedEnvironmentUpdateApprovalRuleBuilder requiredApprovals(final Integer requiredApprovals) {
        this.requiredApprovals = requiredApprovals;
        return this;
    }

    public GitLabProjectProtectedEnvironmentUpdateApprovalRule build() {
        return new GitLabProjectProtectedEnvironmentUpdateApprovalRule(userId, groupId, groupInheritanceType, id, destroy, accessLevel, requiredApprovals);
    }
}
