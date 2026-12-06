package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectUpdateApprovalRulePayloadBuilder {

    private String name;
    private Integer approvalsRequired;
    private List<Long> users;
    private List<Long> userIds;
    private List<Long> groups;
    private List<Long> groupIds;
    private List<String> usernames;
    private List<Long> protectedBranchIds;
    private Boolean appliesToAllProtectedBranches;
    private Boolean removeHiddenGroups;
    private Double coverageMinimumThreshold;
    private Integer vulnerabilitiesAllowed;
    private List<String> scanners;
    private List<String> severityLevels;
    private List<String> vulnerabilityStates;

    private GitLabProjectUpdateApprovalRulePayloadBuilder() {}

    public static GitLabProjectUpdateApprovalRulePayloadBuilder builder() {
        return new GitLabProjectUpdateApprovalRulePayloadBuilder();
    }

    public static GitLabProjectUpdateApprovalRulePayloadBuilder builder(final GitLabProjectUpdateApprovalRulePayload from) {
        return new GitLabProjectUpdateApprovalRulePayloadBuilder()
                .name(from.name())
                .approvalsRequired(from.approvalsRequired())
                .users(from.users())
                .userIds(from.userIds())
                .groups(from.groups())
                .groupIds(from.groupIds())
                .usernames(from.usernames())
                .protectedBranchIds(from.protectedBranchIds())
                .appliesToAllProtectedBranches(from.appliesToAllProtectedBranches())
                .removeHiddenGroups(from.removeHiddenGroups())
                .coverageMinimumThreshold(from.coverageMinimumThreshold())
                .vulnerabilitiesAllowed(from.vulnerabilitiesAllowed())
                .scanners(from.scanners())
                .severityLevels(from.severityLevels())
                .vulnerabilityStates(from.vulnerabilityStates());
    }

    public GitLabProjectUpdateApprovalRulePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectUpdateApprovalRulePayloadBuilder approvalsRequired(final Integer approvalsRequired) {
        this.approvalsRequired = approvalsRequired;
        return this;
    }

    public GitLabProjectUpdateApprovalRulePayloadBuilder users(final List<Long> users) {
        this.users = users;
        return this;
    }

    public GitLabProjectUpdateApprovalRulePayloadBuilder userIds(final List<Long> userIds) {
        this.userIds = userIds;
        return this;
    }

    public GitLabProjectUpdateApprovalRulePayloadBuilder groups(final List<Long> groups) {
        this.groups = groups;
        return this;
    }

    public GitLabProjectUpdateApprovalRulePayloadBuilder groupIds(final List<Long> groupIds) {
        this.groupIds = groupIds;
        return this;
    }

    public GitLabProjectUpdateApprovalRulePayloadBuilder usernames(final List<String> usernames) {
        this.usernames = usernames;
        return this;
    }

    public GitLabProjectUpdateApprovalRulePayloadBuilder protectedBranchIds(final List<Long> protectedBranchIds) {
        this.protectedBranchIds = protectedBranchIds;
        return this;
    }

    public GitLabProjectUpdateApprovalRulePayloadBuilder appliesToAllProtectedBranches(final Boolean appliesToAllProtectedBranches) {
        this.appliesToAllProtectedBranches = appliesToAllProtectedBranches;
        return this;
    }

    public GitLabProjectUpdateApprovalRulePayloadBuilder removeHiddenGroups(final Boolean removeHiddenGroups) {
        this.removeHiddenGroups = removeHiddenGroups;
        return this;
    }

    public GitLabProjectUpdateApprovalRulePayloadBuilder coverageMinimumThreshold(final Double coverageMinimumThreshold) {
        this.coverageMinimumThreshold = coverageMinimumThreshold;
        return this;
    }

    public GitLabProjectUpdateApprovalRulePayloadBuilder vulnerabilitiesAllowed(final Integer vulnerabilitiesAllowed) {
        this.vulnerabilitiesAllowed = vulnerabilitiesAllowed;
        return this;
    }

    public GitLabProjectUpdateApprovalRulePayloadBuilder scanners(final List<String> scanners) {
        this.scanners = scanners;
        return this;
    }

    public GitLabProjectUpdateApprovalRulePayloadBuilder severityLevels(final List<String> severityLevels) {
        this.severityLevels = severityLevels;
        return this;
    }

    public GitLabProjectUpdateApprovalRulePayloadBuilder vulnerabilityStates(final List<String> vulnerabilityStates) {
        this.vulnerabilityStates = vulnerabilityStates;
        return this;
    }

    public GitLabProjectUpdateApprovalRulePayload build() {
        return new GitLabProjectUpdateApprovalRulePayload(name, approvalsRequired, users, userIds, groups, groupIds, usernames, protectedBranchIds, appliesToAllProtectedBranches, removeHiddenGroups, coverageMinimumThreshold, vulnerabilitiesAllowed, scanners, severityLevels, vulnerabilityStates);
    }
}
