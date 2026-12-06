package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProtectedEnvironmentsApprovalRuleBuilder {

    private Long id;
    private Long userId;
    private Long groupId;
    private Integer accessLevel;
    private String accessLevelDescription;
    private Integer requiredApprovals;
    private Integer groupInheritanceType;

    private GitLabProtectedEnvironmentsApprovalRuleBuilder() {}

    public static GitLabProtectedEnvironmentsApprovalRuleBuilder builder() {
        return new GitLabProtectedEnvironmentsApprovalRuleBuilder();
    }

    public static GitLabProtectedEnvironmentsApprovalRuleBuilder builder(final GitLabProtectedEnvironmentsApprovalRule from) {
        return new GitLabProtectedEnvironmentsApprovalRuleBuilder()
                .id(from.id())
                .userId(from.userId())
                .groupId(from.groupId())
                .accessLevel(from.accessLevel())
                .accessLevelDescription(from.accessLevelDescription())
                .requiredApprovals(from.requiredApprovals())
                .groupInheritanceType(from.groupInheritanceType());
    }

    public GitLabProtectedEnvironmentsApprovalRuleBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabProtectedEnvironmentsApprovalRuleBuilder userId(final Long userId) {
        this.userId = userId;
        return this;
    }

    public GitLabProtectedEnvironmentsApprovalRuleBuilder groupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabProtectedEnvironmentsApprovalRuleBuilder accessLevel(final Integer accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabProtectedEnvironmentsApprovalRuleBuilder accessLevelDescription(final String accessLevelDescription) {
        this.accessLevelDescription = accessLevelDescription;
        return this;
    }

    public GitLabProtectedEnvironmentsApprovalRuleBuilder requiredApprovals(final Integer requiredApprovals) {
        this.requiredApprovals = requiredApprovals;
        return this;
    }

    public GitLabProtectedEnvironmentsApprovalRuleBuilder groupInheritanceType(final Integer groupInheritanceType) {
        this.groupInheritanceType = groupInheritanceType;
        return this;
    }

    public GitLabProtectedEnvironmentsApprovalRule build() {
        return new GitLabProtectedEnvironmentsApprovalRule(id, userId, groupId, accessLevel, accessLevelDescription, requiredApprovals, groupInheritanceType);
    }
}
