package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabGroup;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMergeRequestApprovalRuleSourceRule;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.util.List;

@Generated
public final class GitLabMergeRequestApprovalStateRuleBuilder {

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
    private Boolean codeOwner;
    private List<GitLabUserBasic> approvedBy;
    private Boolean approved;

    private GitLabMergeRequestApprovalStateRuleBuilder() {}

    public static GitLabMergeRequestApprovalStateRuleBuilder builder() {
        return new GitLabMergeRequestApprovalStateRuleBuilder();
    }

    public static GitLabMergeRequestApprovalStateRuleBuilder builder(final GitLabMergeRequestApprovalStateRule from) {
        return new GitLabMergeRequestApprovalStateRuleBuilder()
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
                .overridden(from.overridden())
                .codeOwner(from.codeOwner())
                .approvedBy(from.approvedBy())
                .approved(from.approved());
    }

    public GitLabMergeRequestApprovalStateRuleBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabMergeRequestApprovalStateRuleBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabMergeRequestApprovalStateRuleBuilder ruleType(final String ruleType) {
        this.ruleType = ruleType;
        return this;
    }

    public GitLabMergeRequestApprovalStateRuleBuilder eligibleApprovers(final List<GitLabUserBasic> eligibleApprovers) {
        this.eligibleApprovers = eligibleApprovers;
        return this;
    }

    public GitLabMergeRequestApprovalStateRuleBuilder approvalsRequired(final Integer approvalsRequired) {
        this.approvalsRequired = approvalsRequired;
        return this;
    }

    public GitLabMergeRequestApprovalStateRuleBuilder users(final List<GitLabUserBasic> users) {
        this.users = users;
        return this;
    }

    public GitLabMergeRequestApprovalStateRuleBuilder groups(final List<GitLabGroup> groups) {
        this.groups = groups;
        return this;
    }

    public GitLabMergeRequestApprovalStateRuleBuilder containsHiddenGroups(final Boolean containsHiddenGroups) {
        this.containsHiddenGroups = containsHiddenGroups;
        return this;
    }

    public GitLabMergeRequestApprovalStateRuleBuilder reportType(final String reportType) {
        this.reportType = reportType;
        return this;
    }

    public GitLabMergeRequestApprovalStateRuleBuilder section(final String section) {
        this.section = section;
        return this;
    }

    public GitLabMergeRequestApprovalStateRuleBuilder sourceRule(final GitLabMergeRequestApprovalRuleSourceRule sourceRule) {
        this.sourceRule = sourceRule;
        return this;
    }

    public GitLabMergeRequestApprovalStateRuleBuilder overridden(final Boolean overridden) {
        this.overridden = overridden;
        return this;
    }

    public GitLabMergeRequestApprovalStateRuleBuilder codeOwner(final Boolean codeOwner) {
        this.codeOwner = codeOwner;
        return this;
    }

    public GitLabMergeRequestApprovalStateRuleBuilder approvedBy(final List<GitLabUserBasic> approvedBy) {
        this.approvedBy = approvedBy;
        return this;
    }

    public GitLabMergeRequestApprovalStateRuleBuilder approved(final Boolean approved) {
        this.approved = approved;
        return this;
    }

    public GitLabMergeRequestApprovalStateRule build() {
        return new GitLabMergeRequestApprovalStateRule(id, name, ruleType, eligibleApprovers, approvalsRequired, users, groups, containsHiddenGroups, reportType, section, sourceRule, overridden, codeOwner, approvedBy, approved);
    }
}
