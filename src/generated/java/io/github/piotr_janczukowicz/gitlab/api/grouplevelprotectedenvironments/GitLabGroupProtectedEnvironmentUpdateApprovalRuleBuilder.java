package io.github.piotr_janczukowicz.gitlab.api.grouplevelprotectedenvironments;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupProtectedEnvironmentUpdateApprovalRuleBuilder {

    private Long userId;
    private Long groupId;
    private GitLabGroupProtectedEnvironmentUpdateApprovalRuleGroupInheritanceType groupInheritanceType;
    private Long id;
    private Boolean destroy;
    private GitLabGroupProtectedEnvironmentUpdateApprovalRuleAccessLevel accessLevel;
    private Integer requiredApprovals;

    private GitLabGroupProtectedEnvironmentUpdateApprovalRuleBuilder() {}

    public static GitLabGroupProtectedEnvironmentUpdateApprovalRuleBuilder builder() {
        return new GitLabGroupProtectedEnvironmentUpdateApprovalRuleBuilder();
    }

    public static GitLabGroupProtectedEnvironmentUpdateApprovalRuleBuilder builder(final GitLabGroupProtectedEnvironmentUpdateApprovalRule from) {
        return new GitLabGroupProtectedEnvironmentUpdateApprovalRuleBuilder()
                .userId(from.userId())
                .groupId(from.groupId())
                .groupInheritanceType(from.groupInheritanceType())
                .id(from.id())
                .destroy(from.destroy())
                .accessLevel(from.accessLevel())
                .requiredApprovals(from.requiredApprovals());
    }

    public GitLabGroupProtectedEnvironmentUpdateApprovalRuleBuilder userId(final Long userId) {
        this.userId = userId;
        return this;
    }

    public GitLabGroupProtectedEnvironmentUpdateApprovalRuleBuilder groupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabGroupProtectedEnvironmentUpdateApprovalRuleBuilder groupInheritanceType(final GitLabGroupProtectedEnvironmentUpdateApprovalRuleGroupInheritanceType groupInheritanceType) {
        this.groupInheritanceType = groupInheritanceType;
        return this;
    }

    public GitLabGroupProtectedEnvironmentUpdateApprovalRuleBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabGroupProtectedEnvironmentUpdateApprovalRuleBuilder destroy(final Boolean destroy) {
        this.destroy = destroy;
        return this;
    }

    public GitLabGroupProtectedEnvironmentUpdateApprovalRuleBuilder accessLevel(final GitLabGroupProtectedEnvironmentUpdateApprovalRuleAccessLevel accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabGroupProtectedEnvironmentUpdateApprovalRuleBuilder requiredApprovals(final Integer requiredApprovals) {
        this.requiredApprovals = requiredApprovals;
        return this;
    }

    public GitLabGroupProtectedEnvironmentUpdateApprovalRule build() {
        return new GitLabGroupProtectedEnvironmentUpdateApprovalRule(userId, groupId, groupInheritanceType, id, destroy, accessLevel, requiredApprovals);
    }
}
