package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectUpdateApprovalSettingsRulePayloadBuilder {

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

    private GitLabProjectUpdateApprovalSettingsRulePayloadBuilder() {}

    public static GitLabProjectUpdateApprovalSettingsRulePayloadBuilder builder() {
        return new GitLabProjectUpdateApprovalSettingsRulePayloadBuilder();
    }

    public static GitLabProjectUpdateApprovalSettingsRulePayloadBuilder builder(final GitLabProjectUpdateApprovalSettingsRulePayload from) {
        return new GitLabProjectUpdateApprovalSettingsRulePayloadBuilder()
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

    public GitLabProjectUpdateApprovalSettingsRulePayloadBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabProjectUpdateApprovalSettingsRulePayloadBuilder approvalsRequired(final Integer approvalsRequired) {
        this.approvalsRequired = approvalsRequired;
        return this;
    }

    public GitLabProjectUpdateApprovalSettingsRulePayloadBuilder users(final List<Long> users) {
        this.users = users;
        return this;
    }

    public GitLabProjectUpdateApprovalSettingsRulePayloadBuilder userIds(final List<Long> userIds) {
        this.userIds = userIds;
        return this;
    }

    public GitLabProjectUpdateApprovalSettingsRulePayloadBuilder groups(final List<Long> groups) {
        this.groups = groups;
        return this;
    }

    public GitLabProjectUpdateApprovalSettingsRulePayloadBuilder groupIds(final List<Long> groupIds) {
        this.groupIds = groupIds;
        return this;
    }

    public GitLabProjectUpdateApprovalSettingsRulePayloadBuilder usernames(final List<String> usernames) {
        this.usernames = usernames;
        return this;
    }

    public GitLabProjectUpdateApprovalSettingsRulePayloadBuilder protectedBranchIds(final List<Long> protectedBranchIds) {
        this.protectedBranchIds = protectedBranchIds;
        return this;
    }

    public GitLabProjectUpdateApprovalSettingsRulePayloadBuilder appliesToAllProtectedBranches(final Boolean appliesToAllProtectedBranches) {
        this.appliesToAllProtectedBranches = appliesToAllProtectedBranches;
        return this;
    }

    public GitLabProjectUpdateApprovalSettingsRulePayloadBuilder removeHiddenGroups(final Boolean removeHiddenGroups) {
        this.removeHiddenGroups = removeHiddenGroups;
        return this;
    }

    public GitLabProjectUpdateApprovalSettingsRulePayloadBuilder coverageMinimumThreshold(final Double coverageMinimumThreshold) {
        this.coverageMinimumThreshold = coverageMinimumThreshold;
        return this;
    }

    public GitLabProjectUpdateApprovalSettingsRulePayloadBuilder vulnerabilitiesAllowed(final Integer vulnerabilitiesAllowed) {
        this.vulnerabilitiesAllowed = vulnerabilitiesAllowed;
        return this;
    }

    public GitLabProjectUpdateApprovalSettingsRulePayloadBuilder scanners(final List<String> scanners) {
        this.scanners = scanners;
        return this;
    }

    public GitLabProjectUpdateApprovalSettingsRulePayloadBuilder severityLevels(final List<String> severityLevels) {
        this.severityLevels = severityLevels;
        return this;
    }

    public GitLabProjectUpdateApprovalSettingsRulePayloadBuilder vulnerabilityStates(final List<String> vulnerabilityStates) {
        this.vulnerabilityStates = vulnerabilityStates;
        return this;
    }

    public GitLabProjectUpdateApprovalSettingsRulePayload build() {
        return new GitLabProjectUpdateApprovalSettingsRulePayload(name, approvalsRequired, users, userIds, groups, groupIds, usernames, protectedBranchIds, appliesToAllProtectedBranches, removeHiddenGroups, coverageMinimumThreshold, vulnerabilitiesAllowed, scanners, severityLevels, vulnerabilityStates);
    }
}
