package io.github.piotr_janczukowicz.gitlab.api.mergerequestapprovals;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabGroup;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMergeRequestApprovalRuleSourceRule;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.util.List;

@Generated
public final class GitLabMergeRequestApprovalRuleBuilder {

    private Long id;
    private String name;
    private String ruleType;
    private List<GitLabUserBasic> eligibleApprovers;
    private Integer approvalsRequired;
    private List<GitLabUserBasic> users;
    private List<GitLabGroup> groups;
    private Boolean containsHiddenGroups;
    private String reportType;
    private String section;
    private GitLabMergeRequestApprovalRuleSourceRule sourceRule;
    private Boolean overridden;

    private GitLabMergeRequestApprovalRuleBuilder() {}

    public static GitLabMergeRequestApprovalRuleBuilder builder() {
        return new GitLabMergeRequestApprovalRuleBuilder();
    }

    public static GitLabMergeRequestApprovalRuleBuilder builder(final GitLabMergeRequestApprovalRule from) {
        return new GitLabMergeRequestApprovalRuleBuilder()
                .id(from.id())
                .name(from.name())
                .ruleType(from.ruleType())
                .eligibleApprovers(from.eligibleApprovers())
                .approvalsRequired(from.approvalsRequired())
                .users(from.users())
                .groups(from.groups())
                .containsHiddenGroups(from.containsHiddenGroups())
                .reportType(from.reportType())
                .section(from.section())
                .sourceRule(from.sourceRule())
                .overridden(from.overridden());
    }

    public GitLabMergeRequestApprovalRuleBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabMergeRequestApprovalRuleBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabMergeRequestApprovalRuleBuilder ruleType(final String ruleType) {
        this.ruleType = ruleType;
        return this;
    }

    public GitLabMergeRequestApprovalRuleBuilder eligibleApprovers(final List<GitLabUserBasic> eligibleApprovers) {
        this.eligibleApprovers = eligibleApprovers;
        return this;
    }

    public GitLabMergeRequestApprovalRuleBuilder approvalsRequired(final Integer approvalsRequired) {
        this.approvalsRequired = approvalsRequired;
        return this;
    }

    public GitLabMergeRequestApprovalRuleBuilder users(final List<GitLabUserBasic> users) {
        this.users = users;
        return this;
    }

    public GitLabMergeRequestApprovalRuleBuilder groups(final List<GitLabGroup> groups) {
        this.groups = groups;
        return this;
    }

    public GitLabMergeRequestApprovalRuleBuilder containsHiddenGroups(final Boolean containsHiddenGroups) {
        this.containsHiddenGroups = containsHiddenGroups;
        return this;
    }

    public GitLabMergeRequestApprovalRuleBuilder reportType(final String reportType) {
        this.reportType = reportType;
        return this;
    }

    public GitLabMergeRequestApprovalRuleBuilder section(final String section) {
        this.section = section;
        return this;
    }

    public GitLabMergeRequestApprovalRuleBuilder sourceRule(final GitLabMergeRequestApprovalRuleSourceRule sourceRule) {
        this.sourceRule = sourceRule;
        return this;
    }

    public GitLabMergeRequestApprovalRuleBuilder overridden(final Boolean overridden) {
        this.overridden = overridden;
        return this;
    }

    public GitLabMergeRequestApprovalRule build() {
        return new GitLabMergeRequestApprovalRule(id, name, ruleType, eligibleApprovers, approvalsRequired, users, groups, containsHiddenGroups, reportType, section, sourceRule, overridden);
    }
}
