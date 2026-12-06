package io.github.piotr_janczukowicz.gitlab.api.mergerequestapprovals;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabApprovalRuleShort;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabApprovals;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabApprovalStateBuilder {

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

    private GitLabApprovalStateBuilder() {}

    public static GitLabApprovalStateBuilder builder() {
        return new GitLabApprovalStateBuilder();
    }

    public static GitLabApprovalStateBuilder builder(final GitLabApprovalState from) {
        return new GitLabApprovalStateBuilder()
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

    public GitLabApprovalStateBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabApprovalStateBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabApprovalStateBuilder projectId(final Long projectId) {
        this.projectId = projectId;
        return this;
    }

    public GitLabApprovalStateBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabApprovalStateBuilder description(final String description) {
        this.description = description;
        return this;
    }

    public GitLabApprovalStateBuilder state(final String state) {
        this.state = state;
        return this;
    }

    public GitLabApprovalStateBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabApprovalStateBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabApprovalStateBuilder mergeStatus(final String mergeStatus) {
        this.mergeStatus = mergeStatus;
        return this;
    }

    public GitLabApprovalStateBuilder approved(final Boolean approved) {
        this.approved = approved;
        return this;
    }

    public GitLabApprovalStateBuilder approvalsRequired(final Integer approvalsRequired) {
        this.approvalsRequired = approvalsRequired;
        return this;
    }

    public GitLabApprovalStateBuilder approvalsLeft(final Integer approvalsLeft) {
        this.approvalsLeft = approvalsLeft;
        return this;
    }

    public GitLabApprovalStateBuilder requirePasswordToApprove(final Boolean requirePasswordToApprove) {
        this.requirePasswordToApprove = requirePasswordToApprove;
        return this;
    }

    public GitLabApprovalStateBuilder approvedBy(final List<GitLabApprovals> approvedBy) {
        this.approvedBy = approvedBy;
        return this;
    }

    public GitLabApprovalStateBuilder suggestedApprovers(final List<GitLabUserBasic> suggestedApprovers) {
        this.suggestedApprovers = suggestedApprovers;
        return this;
    }

    public GitLabApprovalStateBuilder approvers(final List<Map<String, Object>> approvers) {
        this.approvers = approvers;
        return this;
    }

    public GitLabApprovalStateBuilder approverGroups(final List<Map<String, Object>> approverGroups) {
        this.approverGroups = approverGroups;
        return this;
    }

    public GitLabApprovalStateBuilder userHasApproved(final Boolean userHasApproved) {
        this.userHasApproved = userHasApproved;
        return this;
    }

    public GitLabApprovalStateBuilder userCanApprove(final Boolean userCanApprove) {
        this.userCanApprove = userCanApprove;
        return this;
    }

    public GitLabApprovalStateBuilder approvalRulesLeft(final List<GitLabApprovalRuleShort> approvalRulesLeft) {
        this.approvalRulesLeft = approvalRulesLeft;
        return this;
    }

    public GitLabApprovalStateBuilder hasApprovalRules(final Boolean hasApprovalRules) {
        this.hasApprovalRules = hasApprovalRules;
        return this;
    }

    public GitLabApprovalStateBuilder mergeRequestApproversAvailable(final Boolean mergeRequestApproversAvailable) {
        this.mergeRequestApproversAvailable = mergeRequestApproversAvailable;
        return this;
    }

    public GitLabApprovalStateBuilder multipleApprovalRulesAvailable(final Boolean multipleApprovalRulesAvailable) {
        this.multipleApprovalRulesAvailable = multipleApprovalRulesAvailable;
        return this;
    }

    public GitLabApprovalStateBuilder invalidApproversRules(final List<GitLabApprovalRuleShort> invalidApproversRules) {
        this.invalidApproversRules = invalidApproversRules;
        return this;
    }

    public GitLabApprovalState build() {
        return new GitLabApprovalState(id, iid, projectId, title, description, state, createdAt, updatedAt, mergeStatus, approved, approvalsRequired, approvalsLeft, requirePasswordToApprove, approvedBy, suggestedApprovers, approvers, approverGroups, userHasApproved, userCanApprove, approvalRulesLeft, hasApprovalRules, mergeRequestApproversAvailable, multipleApprovalRulesAvailable, invalidApproversRules);
    }
}
