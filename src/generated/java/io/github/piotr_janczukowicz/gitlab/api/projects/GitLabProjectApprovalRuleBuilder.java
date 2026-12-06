package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabGroup;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProtectedBranch;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.util.List;

@Generated
public final class GitLabProjectApprovalRuleBuilder {

    private Long id;
    private String name;
    private String ruleType;
    private List<GitLabUserBasic> eligibleApprovers;
    private Integer approvalsRequired;
    private List<GitLabUserBasic> users;
    private List<GitLabGroup> groups;
    private Boolean containsHiddenGroups;
    private String reportType;
    private List<GitLabProtectedBranch> protectedBranches;
    private Boolean appliesToAllProtectedBranches;
    private Double coverageMinimumThreshold;

    private GitLabProjectApprovalRuleBuilder() {}

    public static GitLabProjectApprovalRuleBuilder builder() {
        return new GitLabProjectApprovalRuleBuilder();
    }

    public static GitLabProjectApprovalRuleBuilder builder(final GitLabProjectApprovalRule from) {
        return new GitLabProjectApprovalRuleBuilder()
                .id(from.id())
                .name(from.name())
                .ruleType(from.ruleType())
                .eligibleApprovers(from.eligibleApprovers())
                .approvalsRequired(from.approvalsRequired())
                .users(from.users())
                .groups(from.groups())
                .containsHiddenGroups(from.containsHiddenGroups())
                .reportType(from.reportType())
                .protectedBranches(from.protectedBranches())
                .appliesToAllProtectedBranches(from.appliesToAllProtectedBranches())
                .coverageMinimumThreshold(from.coverageMinimumThreshold());
    }

    public GitLabProjectApprovalRuleBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabProjectApprovalRuleBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectApprovalRuleBuilder ruleType(final String ruleType) {
        this.ruleType = ruleType;
        return this;
    }

    public GitLabProjectApprovalRuleBuilder eligibleApprovers(final List<GitLabUserBasic> eligibleApprovers) {
        this.eligibleApprovers = eligibleApprovers;
        return this;
    }

    public GitLabProjectApprovalRuleBuilder approvalsRequired(final Integer approvalsRequired) {
        this.approvalsRequired = approvalsRequired;
        return this;
    }

    public GitLabProjectApprovalRuleBuilder users(final List<GitLabUserBasic> users) {
        this.users = users;
        return this;
    }

    public GitLabProjectApprovalRuleBuilder groups(final List<GitLabGroup> groups) {
        this.groups = groups;
        return this;
    }

    public GitLabProjectApprovalRuleBuilder containsHiddenGroups(final Boolean containsHiddenGroups) {
        this.containsHiddenGroups = containsHiddenGroups;
        return this;
    }

    public GitLabProjectApprovalRuleBuilder reportType(final String reportType) {
        this.reportType = reportType;
        return this;
    }

    public GitLabProjectApprovalRuleBuilder protectedBranches(final List<GitLabProtectedBranch> protectedBranches) {
        this.protectedBranches = protectedBranches;
        return this;
    }

    public GitLabProjectApprovalRuleBuilder appliesToAllProtectedBranches(final Boolean appliesToAllProtectedBranches) {
        this.appliesToAllProtectedBranches = appliesToAllProtectedBranches;
        return this;
    }

    public GitLabProjectApprovalRuleBuilder coverageMinimumThreshold(final Double coverageMinimumThreshold) {
        this.coverageMinimumThreshold = coverageMinimumThreshold;
        return this;
    }

    public GitLabProjectApprovalRule build() {
        return new GitLabProjectApprovalRule(id, name, ruleType, eligibleApprovers, approvalsRequired, users, groups, containsHiddenGroups, reportType, protectedBranches, appliesToAllProtectedBranches, coverageMinimumThreshold);
    }
}
