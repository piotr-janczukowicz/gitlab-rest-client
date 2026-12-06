package io.github.piotr_janczukowicz.gitlab.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProtectedEnvironmentsApprovalRuleForSummaryBuilder {

    private Long id;
    private Long userId;
    private Long groupId;
    private Integer accessLevel;
    private String accessLevelDescription;
    private Integer requiredApprovals;
    private Integer groupInheritanceType;
    private List<GitLabDeploymentApproval> deploymentApprovals;

    private GitLabProtectedEnvironmentsApprovalRuleForSummaryBuilder() {}

    public static GitLabProtectedEnvironmentsApprovalRuleForSummaryBuilder builder() {
        return new GitLabProtectedEnvironmentsApprovalRuleForSummaryBuilder();
    }

    public static GitLabProtectedEnvironmentsApprovalRuleForSummaryBuilder builder(final GitLabProtectedEnvironmentsApprovalRuleForSummary from) {
        return new GitLabProtectedEnvironmentsApprovalRuleForSummaryBuilder()
                .id(from.id())
                .userId(from.userId())
                .groupId(from.groupId())
                .accessLevel(from.accessLevel())
                .accessLevelDescription(from.accessLevelDescription())
                .requiredApprovals(from.requiredApprovals())
                .groupInheritanceType(from.groupInheritanceType())
                .deploymentApprovals(from.deploymentApprovals());
    }

    public GitLabProtectedEnvironmentsApprovalRuleForSummaryBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabProtectedEnvironmentsApprovalRuleForSummaryBuilder userId(final Long userId) {
        this.userId = userId;
        return this;
    }

    public GitLabProtectedEnvironmentsApprovalRuleForSummaryBuilder groupId(final Long groupId) {
        this.groupId = groupId;
        return this;
    }

    public GitLabProtectedEnvironmentsApprovalRuleForSummaryBuilder accessLevel(final Integer accessLevel) {
        this.accessLevel = accessLevel;
        return this;
    }

    public GitLabProtectedEnvironmentsApprovalRuleForSummaryBuilder accessLevelDescription(final String accessLevelDescription) {
        this.accessLevelDescription = accessLevelDescription;
        return this;
    }

    public GitLabProtectedEnvironmentsApprovalRuleForSummaryBuilder requiredApprovals(final Integer requiredApprovals) {
        this.requiredApprovals = requiredApprovals;
        return this;
    }

    public GitLabProtectedEnvironmentsApprovalRuleForSummaryBuilder groupInheritanceType(final Integer groupInheritanceType) {
        this.groupInheritanceType = groupInheritanceType;
        return this;
    }

    public GitLabProtectedEnvironmentsApprovalRuleForSummaryBuilder deploymentApprovals(final List<GitLabDeploymentApproval> deploymentApprovals) {
        this.deploymentApprovals = deploymentApprovals;
        return this;
    }

    public GitLabProtectedEnvironmentsApprovalRuleForSummary build() {
        return new GitLabProtectedEnvironmentsApprovalRuleForSummary(id, userId, groupId, accessLevel, accessLevelDescription, requiredApprovals, groupInheritanceType, deploymentApprovals);
    }
}
