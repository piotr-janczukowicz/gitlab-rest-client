package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabMergeRequestApprovalsBuilder {

    private Long id;
    private Long iid;
    private Long projectId;
    private String title;
    private String description;
    private String state;
    private Instant createdAt;
    private Instant updatedAt;
    private String mergeStatus;
    private Boolean approved;
    private Integer approvalsRequired;
    private Integer approvalsLeft;
    private Boolean requirePasswordToApprove;
    private List<GitLabApprovals> approvedBy;
    private List<GitLabUserBasic> suggestedApprovers;
    private List<Map<String, Object>> approvers;
    private List<Map<String, Object>> approverGroups;
    private Boolean userHasApproved;
    private Boolean userCanApprove;
    private List<GitLabApprovalRuleShort> approvalRulesLeft;
    private Boolean hasApprovalRules;
    private Boolean mergeRequestApproversAvailable;
    private Boolean multipleApprovalRulesAvailable;
    private List<GitLabApprovalRuleShort> invalidApproversRules;

    private GitLabMergeRequestApprovalsBuilder() {}

    public static GitLabMergeRequestApprovalsBuilder builder() {
        return new GitLabMergeRequestApprovalsBuilder();
    }

    public static GitLabMergeRequestApprovalsBuilder builder(final GitLabMergeRequestApprovals from) {
        return new GitLabMergeRequestApprovalsBuilder()
                .id(from.id())
                .iid(from.iid())
                .projectId(from.projectId())
                .title(from.title())
                .description(from.description())
                .state(from.state())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .mergeStatus(from.mergeStatus())
                .approved(from.approved())
                .approvalsRequired(from.approvalsRequired())
                .approvalsLeft(from.approvalsLeft())
                .requirePasswordToApprove(from.requirePasswordToApprove())
                .approvedBy(from.approvedBy())
                .suggestedApprovers(from.suggestedApprovers())
                .approvers(from.approvers())
                .approverGroups(from.approverGroups())
                .userHasApproved(from.userHasApproved())
                .userCanApprove(from.userCanApprove())
                .approvalRulesLeft(from.approvalRulesLeft())
                .hasApprovalRules(from.hasApprovalRules())
                .mergeRequestApproversAvailable(from.mergeRequestApproversAvailable())
                .multipleApprovalRulesAvailable(from.multipleApprovalRulesAvailable())
                .invalidApproversRules(from.invalidApproversRules());
    }

    public GitLabMergeRequestApprovalsBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabMergeRequestApprovalsBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabMergeRequestApprovalsBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabMergeRequestApprovalsBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabMergeRequestApprovalsBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabMergeRequestApprovalsBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabMergeRequestApprovalsBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabMergeRequestApprovalsBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabMergeRequestApprovalsBuilder mergeStatus(final String mergeStatus) {
        this.mergeStatus = mergeStatus;
        return this;
    }

    public GitLabMergeRequestApprovalsBuilder approved(final Boolean approved) {
        this.approved = approved;
        return this;
    }

    public GitLabMergeRequestApprovalsBuilder approvalsRequired(final Integer approvalsRequired) {
        this.approvalsRequired = approvalsRequired;
        return this;
    }

    public GitLabMergeRequestApprovalsBuilder approvalsLeft(final Integer approvalsLeft) {
        this.approvalsLeft = approvalsLeft;
        return this;
    }

    public GitLabMergeRequestApprovalsBuilder requirePasswordToApprove(final Boolean requirePasswordToApprove) {
        this.requirePasswordToApprove = requirePasswordToApprove;
        return this;
    }

    public GitLabMergeRequestApprovalsBuilder approvedBy(final List<GitLabApprovals> approvedBy) {
        this.approvedBy = approvedBy;
        return this;
    }

    public GitLabMergeRequestApprovalsBuilder suggestedApprovers(final List<GitLabUserBasic> suggestedApprovers) {
        this.suggestedApprovers = suggestedApprovers;
        return this;
    }

    public GitLabMergeRequestApprovalsBuilder approvers(final List<Map<String, Object>> approvers) {
        this.approvers = approvers;
        return this;
    }

    public GitLabMergeRequestApprovalsBuilder approverGroups(final List<Map<String, Object>> approverGroups) {
        this.approverGroups = approverGroups;
        return this;
    }

    public GitLabMergeRequestApprovalsBuilder userHasApproved(final Boolean userHasApproved) {
        this.userHasApproved = userHasApproved;
        return this;
    }

    public GitLabMergeRequestApprovalsBuilder userCanApprove(final Boolean userCanApprove) {
        this.userCanApprove = userCanApprove;
        return this;
    }

    public GitLabMergeRequestApprovalsBuilder approvalRulesLeft(final List<GitLabApprovalRuleShort> approvalRulesLeft) {
        this.approvalRulesLeft = approvalRulesLeft;
        return this;
    }

    public GitLabMergeRequestApprovalsBuilder hasApprovalRules(final Boolean hasApprovalRules) {
        this.hasApprovalRules = hasApprovalRules;
        return this;
    }

    public GitLabMergeRequestApprovalsBuilder mergeRequestApproversAvailable(final Boolean mergeRequestApproversAvailable) {
        this.mergeRequestApproversAvailable = mergeRequestApproversAvailable;
        return this;
    }

    public GitLabMergeRequestApprovalsBuilder multipleApprovalRulesAvailable(final Boolean multipleApprovalRulesAvailable) {
        this.multipleApprovalRulesAvailable = multipleApprovalRulesAvailable;
        return this;
    }

    public GitLabMergeRequestApprovalsBuilder invalidApproversRules(final List<GitLabApprovalRuleShort> invalidApproversRules) {
        this.invalidApproversRules = invalidApproversRules;
        return this;
    }

    public GitLabMergeRequestApprovals build() {
        return new GitLabMergeRequestApprovals(id, iid, projectId, title, description, state, createdAt, updatedAt, mergeStatus, approved, approvalsRequired, approvalsLeft, requirePasswordToApprove, approvedBy, suggestedApprovers, approvers, approverGroups, userHasApproved, userCanApprove, approvalRulesLeft, hasApprovalRules, mergeRequestApproversAvailable, multipleApprovalRulesAvailable, invalidApproversRules);
    }
}
