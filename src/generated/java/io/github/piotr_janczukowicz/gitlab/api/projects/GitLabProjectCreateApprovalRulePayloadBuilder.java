package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectCreateApprovalRulePayloadBuilder {

    private String name;
    private int approvalsRequired;
    private String ruleType;
    private List<Long> users;
    private List<Long> userIds;
    private List<Long> groups;
    private List<Long> groupIds;
    private List<String> usernames;
    private List<Long> protectedBranchIds;
    private Boolean appliesToAllProtectedBranches;
    private GitLabProjectCreateApprovalRuleReportType reportType;
    private Double coverageMinimumThreshold;
    private Integer vulnerabilitiesAllowed;
    private List<String> scanners;
    private List<String> severityLevels;
    private List<String> vulnerabilityStates;

    private GitLabProjectCreateApprovalRulePayloadBuilder() {}

    public static GitLabProjectCreateApprovalRulePayloadBuilder builder() {
        return new GitLabProjectCreateApprovalRulePayloadBuilder();
    }

    public static GitLabProjectCreateApprovalRulePayloadBuilder builder(final GitLabProjectCreateApprovalRulePayload from) {
        return new GitLabProjectCreateApprovalRulePayloadBuilder()
                .name(from.name())
                .approvalsRequired(from.approvalsRequired())
                .ruleType(from.ruleType())
                .users(from.users())
                .userIds(from.userIds())
                .groups(from.groups())
                .groupIds(from.groupIds())
                .usernames(from.usernames())
                .protectedBranchIds(from.protectedBranchIds())
                .appliesToAllProtectedBranches(from.appliesToAllProtectedBranches())
                .reportType(from.reportType())
                .coverageMinimumThreshold(from.coverageMinimumThreshold())
                .vulnerabilitiesAllowed(from.vulnerabilitiesAllowed())
                .scanners(from.scanners())
                .severityLevels(from.severityLevels())
                .vulnerabilityStates(from.vulnerabilityStates());
    }

    public GitLabProjectCreateApprovalRulePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectCreateApprovalRulePayloadBuilder approvalsRequired(final int approvalsRequired) {
        this.approvalsRequired = approvalsRequired;
        return this;
    }

    public GitLabProjectCreateApprovalRulePayloadBuilder ruleType(final String ruleType) {
        this.ruleType = ruleType;
        return this;
    }

    public GitLabProjectCreateApprovalRulePayloadBuilder users(final List<Long> users) {
        this.users = users;
        return this;
    }

    public GitLabProjectCreateApprovalRulePayloadBuilder userIds(final List<Long> userIds) {
        this.userIds = userIds;
        return this;
    }

    public GitLabProjectCreateApprovalRulePayloadBuilder groups(final List<Long> groups) {
        this.groups = groups;
        return this;
    }

    public GitLabProjectCreateApprovalRulePayloadBuilder groupIds(final List<Long> groupIds) {
        this.groupIds = groupIds;
        return this;
    }

    public GitLabProjectCreateApprovalRulePayloadBuilder usernames(final List<String> usernames) {
        this.usernames = usernames;
        return this;
    }

    public GitLabProjectCreateApprovalRulePayloadBuilder protectedBranchIds(final List<Long> protectedBranchIds) {
        this.protectedBranchIds = protectedBranchIds;
        return this;
    }

    public GitLabProjectCreateApprovalRulePayloadBuilder appliesToAllProtectedBranches(final Boolean appliesToAllProtectedBranches) {
        this.appliesToAllProtectedBranches = appliesToAllProtectedBranches;
        return this;
    }

    public GitLabProjectCreateApprovalRulePayloadBuilder reportType(final GitLabProjectCreateApprovalRuleReportType reportType) {
        this.reportType = reportType;
        return this;
    }

    public GitLabProjectCreateApprovalRulePayloadBuilder coverageMinimumThreshold(final Double coverageMinimumThreshold) {
        this.coverageMinimumThreshold = coverageMinimumThreshold;
        return this;
    }

    public GitLabProjectCreateApprovalRulePayloadBuilder vulnerabilitiesAllowed(final Integer vulnerabilitiesAllowed) {
        this.vulnerabilitiesAllowed = vulnerabilitiesAllowed;
        return this;
    }

    public GitLabProjectCreateApprovalRulePayloadBuilder scanners(final List<String> scanners) {
        this.scanners = scanners;
        return this;
    }

    public GitLabProjectCreateApprovalRulePayloadBuilder severityLevels(final List<String> severityLevels) {
        this.severityLevels = severityLevels;
        return this;
    }

    public GitLabProjectCreateApprovalRulePayloadBuilder vulnerabilityStates(final List<String> vulnerabilityStates) {
        this.vulnerabilityStates = vulnerabilityStates;
        return this;
    }

    public GitLabProjectCreateApprovalRulePayload build() {
        return new GitLabProjectCreateApprovalRulePayload(name, approvalsRequired, ruleType, users, userIds, groups, groupIds, usernames, protectedBranchIds, appliesToAllProtectedBranches, reportType, coverageMinimumThreshold, vulnerabilitiesAllowed, scanners, severityLevels, vulnerabilityStates);
    }
}
