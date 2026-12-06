package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabGroup;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabProtectedBranch;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.util.List;

@Generated
public final class GitLabProjectApprovalSettingRuleBuilder {

    private Long id;
    private String name;
    private String ruleType;
    private Integer approvalsRequired;
    private List<GitLabUserBasic> users;
    private List<GitLabGroup> groups;
    private Boolean containsHiddenGroups;
    private String reportType;
    private List<GitLabProtectedBranch> protectedBranches;
    private Boolean appliesToAllProtectedBranches;
    private Double coverageMinimumThreshold;
    private List<GitLabUserBasic> approvers;
    private List<String> scanners;
    private Integer vulnerabilitiesAllowed;
    private List<String> severityLevels;
    private List<String> vulnerabilityStates;

    private GitLabProjectApprovalSettingRuleBuilder() {}

    public static GitLabProjectApprovalSettingRuleBuilder builder() {
        return new GitLabProjectApprovalSettingRuleBuilder();
    }

    public static GitLabProjectApprovalSettingRuleBuilder builder(final GitLabProjectApprovalSettingRule from) {
        return new GitLabProjectApprovalSettingRuleBuilder()
                .id(from.id())
                .name(from.name())
                .ruleType(from.ruleType())
                .approvalsRequired(from.approvalsRequired())
                .users(from.users())
                .groups(from.groups())
                .containsHiddenGroups(from.containsHiddenGroups())
                .reportType(from.reportType())
                .protectedBranches(from.protectedBranches())
                .appliesToAllProtectedBranches(from.appliesToAllProtectedBranches())
                .coverageMinimumThreshold(from.coverageMinimumThreshold())
                .approvers(from.approvers())
                .scanners(from.scanners())
                .vulnerabilitiesAllowed(from.vulnerabilitiesAllowed())
                .severityLevels(from.severityLevels())
                .vulnerabilityStates(from.vulnerabilityStates());
    }

    public GitLabProjectApprovalSettingRuleBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabProjectApprovalSettingRuleBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectApprovalSettingRuleBuilder ruleType(final String ruleType) {
        this.ruleType = ruleType;
        return this;
    }

    public GitLabProjectApprovalSettingRuleBuilder approvalsRequired(final Integer approvalsRequired) {
        this.approvalsRequired = approvalsRequired;
        return this;
    }

    public GitLabProjectApprovalSettingRuleBuilder users(final List<GitLabUserBasic> users) {
        this.users = users;
        return this;
    }

    public GitLabProjectApprovalSettingRuleBuilder groups(final List<GitLabGroup> groups) {
        this.groups = groups;
        return this;
    }

    public GitLabProjectApprovalSettingRuleBuilder containsHiddenGroups(final Boolean containsHiddenGroups) {
        this.containsHiddenGroups = containsHiddenGroups;
        return this;
    }

    public GitLabProjectApprovalSettingRuleBuilder reportType(final String reportType) {
        this.reportType = reportType;
        return this;
    }

    public GitLabProjectApprovalSettingRuleBuilder protectedBranches(final List<GitLabProtectedBranch> protectedBranches) {
        this.protectedBranches = protectedBranches;
        return this;
    }

    public GitLabProjectApprovalSettingRuleBuilder appliesToAllProtectedBranches(final Boolean appliesToAllProtectedBranches) {
        this.appliesToAllProtectedBranches = appliesToAllProtectedBranches;
        return this;
    }

    public GitLabProjectApprovalSettingRuleBuilder coverageMinimumThreshold(final Double coverageMinimumThreshold) {
        this.coverageMinimumThreshold = coverageMinimumThreshold;
        return this;
    }

    public GitLabProjectApprovalSettingRuleBuilder approvers(final List<GitLabUserBasic> approvers) {
        this.approvers = approvers;
        return this;
    }

    public GitLabProjectApprovalSettingRuleBuilder scanners(final List<String> scanners) {
        this.scanners = scanners;
        return this;
    }

    public GitLabProjectApprovalSettingRuleBuilder vulnerabilitiesAllowed(final Integer vulnerabilitiesAllowed) {
        this.vulnerabilitiesAllowed = vulnerabilitiesAllowed;
        return this;
    }

    public GitLabProjectApprovalSettingRuleBuilder severityLevels(final List<String> severityLevels) {
        this.severityLevels = severityLevels;
        return this;
    }

    public GitLabProjectApprovalSettingRuleBuilder vulnerabilityStates(final List<String> vulnerabilityStates) {
        this.vulnerabilityStates = vulnerabilityStates;
        return this;
    }

    public GitLabProjectApprovalSettingRule build() {
        return new GitLabProjectApprovalSettingRule(id, name, ruleType, approvalsRequired, users, groups, containsHiddenGroups, reportType, protectedBranches, appliesToAllProtectedBranches, coverageMinimumThreshold, approvers, scanners, vulnerabilitiesAllowed, severityLevels, vulnerabilityStates);
    }
}
