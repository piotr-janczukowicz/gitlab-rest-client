package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectCreateApprovalSettingsRulePayloadBuilder {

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
    private GitLabProjectCreateApprovalSettingsRuleReportType reportType;
    private Double coverageMinimumThreshold;
    private Integer vulnerabilitiesAllowed;
    private List<String> scanners;
    private List<String> severityLevels;
    private List<String> vulnerabilityStates;

    private GitLabProjectCreateApprovalSettingsRulePayloadBuilder() {}

    public static GitLabProjectCreateApprovalSettingsRulePayloadBuilder builder() {
        return new GitLabProjectCreateApprovalSettingsRulePayloadBuilder();
    }

    public static GitLabProjectCreateApprovalSettingsRulePayloadBuilder builder(final GitLabProjectCreateApprovalSettingsRulePayload from) {
        return new GitLabProjectCreateApprovalSettingsRulePayloadBuilder()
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

    public GitLabProjectCreateApprovalSettingsRulePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectCreateApprovalSettingsRulePayloadBuilder approvalsRequired(final int approvalsRequired) {
        this.approvalsRequired = approvalsRequired;
        return this;
    }

    public GitLabProjectCreateApprovalSettingsRulePayloadBuilder ruleType(final String ruleType) {
        this.ruleType = ruleType;
        return this;
    }

    public GitLabProjectCreateApprovalSettingsRulePayloadBuilder users(final List<Long> users) {
        this.users = users;
        return this;
    }

    public GitLabProjectCreateApprovalSettingsRulePayloadBuilder userIds(final List<Long> userIds) {
        this.userIds = userIds;
        return this;
    }

    public GitLabProjectCreateApprovalSettingsRulePayloadBuilder groups(final List<Long> groups) {
        this.groups = groups;
        return this;
    }

    public GitLabProjectCreateApprovalSettingsRulePayloadBuilder groupIds(final List<Long> groupIds) {
        this.groupIds = groupIds;
        return this;
    }

    public GitLabProjectCreateApprovalSettingsRulePayloadBuilder usernames(final List<String> usernames) {
        this.usernames = usernames;
        return this;
    }

    public GitLabProjectCreateApprovalSettingsRulePayloadBuilder protectedBranchIds(final List<Long> protectedBranchIds) {
        this.protectedBranchIds = protectedBranchIds;
        return this;
    }

    public GitLabProjectCreateApprovalSettingsRulePayloadBuilder appliesToAllProtectedBranches(final Boolean appliesToAllProtectedBranches) {
        this.appliesToAllProtectedBranches = appliesToAllProtectedBranches;
        return this;
    }

    public GitLabProjectCreateApprovalSettingsRulePayloadBuilder reportType(final GitLabProjectCreateApprovalSettingsRuleReportType reportType) {
        this.reportType = reportType;
        return this;
    }

    public GitLabProjectCreateApprovalSettingsRulePayloadBuilder coverageMinimumThreshold(final Double coverageMinimumThreshold) {
        this.coverageMinimumThreshold = coverageMinimumThreshold;
        return this;
    }

    public GitLabProjectCreateApprovalSettingsRulePayloadBuilder vulnerabilitiesAllowed(final Integer vulnerabilitiesAllowed) {
        this.vulnerabilitiesAllowed = vulnerabilitiesAllowed;
        return this;
    }

    public GitLabProjectCreateApprovalSettingsRulePayloadBuilder scanners(final List<String> scanners) {
        this.scanners = scanners;
        return this;
    }

    public GitLabProjectCreateApprovalSettingsRulePayloadBuilder severityLevels(final List<String> severityLevels) {
        this.severityLevels = severityLevels;
        return this;
    }

    public GitLabProjectCreateApprovalSettingsRulePayloadBuilder vulnerabilityStates(final List<String> vulnerabilityStates) {
        this.vulnerabilityStates = vulnerabilityStates;
        return this;
    }

    public GitLabProjectCreateApprovalSettingsRulePayload build() {
        return new GitLabProjectCreateApprovalSettingsRulePayload(name, approvalsRequired, ruleType, users, userIds, groups, groupIds, usernames, protectedBranchIds, appliesToAllProtectedBranches, reportType, coverageMinimumThreshold, vulnerabilitiesAllowed, scanners, severityLevels, vulnerabilityStates);
    }
}
