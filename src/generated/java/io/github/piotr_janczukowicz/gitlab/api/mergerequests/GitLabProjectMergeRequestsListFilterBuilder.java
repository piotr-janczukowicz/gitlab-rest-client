package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabProjectMergeRequestsListFilterBuilder {

    private Long authorId;
    private String authorUsername;
    private String assigneeId;
    private List<String> assigneeUsername;
    private String reviewerUsername;
    private List<String> labels;
    private String milestone;
    private String myReactionEmoji;
    private String reviewerId;
    private GitLabProjectMergeRequestsListState state;
    private GitLabProjectMergeRequestsListOrderBy orderBy;
    private GitLabProjectMergeRequestsListSort sort;
    private Boolean withLabelsDetails;
    private Boolean withMergeStatusRecheck;
    private Instant createdAfter;
    private Instant createdBefore;
    private Instant updatedAfter;
    private Instant updatedBefore;
    private Instant mergedAfter;
    private Instant mergedBefore;
    private GitLabProjectMergeRequestsListView view;
    private GitLabProjectMergeRequestsListScope scope;
    private String sourceBranch;
    private Long sourceProjectId;
    private String targetBranch;
    private String search;
    private String in;
    private GitLabProjectMergeRequestsListWip wip;
    private Boolean draft;
    private Long notAuthorId;
    private String notAuthorUsername;
    private String notAssigneeId;
    private List<String> notAssigneeUsername;
    private String notReviewerUsername;
    private List<String> notLabels;
    private String notMilestone;
    private String notMyReactionEmoji;
    private Long notReviewerId;
    private Instant deployedBefore;
    private Instant deployedAfter;
    private String environment;
    private Long mergeUserId;
    private String mergeUserUsername;
    private GitLabProjectMergeRequestsListApproverIds approverIds;
    private GitLabProjectMergeRequestsListApprovedByIds approvedByIds;
    private GitLabProjectMergeRequestsListApprovedByUsernames approvedByUsernames;
    private List<Long> iids;

    private GitLabProjectMergeRequestsListFilterBuilder() {}

    public static GitLabProjectMergeRequestsListFilterBuilder builder() {
        return new GitLabProjectMergeRequestsListFilterBuilder();
    }

    public static GitLabProjectMergeRequestsListFilterBuilder builder(final GitLabProjectMergeRequestsListFilter from) {
        return new GitLabProjectMergeRequestsListFilterBuilder()
                .authorId(from.authorId())
                .authorUsername(from.authorUsername())
                .assigneeId(from.assigneeId())
                .assigneeUsername(from.assigneeUsername())
                .reviewerUsername(from.reviewerUsername())
                .labels(from.labels())
                .milestone(from.milestone())
                .myReactionEmoji(from.myReactionEmoji())
                .reviewerId(from.reviewerId())
                .state(from.state())
                .orderBy(from.orderBy())
                .sort(from.sort())
                .withLabelsDetails(from.withLabelsDetails())
                .withMergeStatusRecheck(from.withMergeStatusRecheck())
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore())
                .updatedAfter(from.updatedAfter())
                .updatedBefore(from.updatedBefore())
                .mergedAfter(from.mergedAfter())
                .mergedBefore(from.mergedBefore())
                .view(from.view())
                .scope(from.scope())
                .sourceBranch(from.sourceBranch())
                .sourceProjectId(from.sourceProjectId())
                .targetBranch(from.targetBranch())
                .search(from.search())
                .in(from.in())
                .wip(from.wip())
                .draft(from.draft())
                .notAuthorId(from.notAuthorId())
                .notAuthorUsername(from.notAuthorUsername())
                .notAssigneeId(from.notAssigneeId())
                .notAssigneeUsername(from.notAssigneeUsername())
                .notReviewerUsername(from.notReviewerUsername())
                .notLabels(from.notLabels())
                .notMilestone(from.notMilestone())
                .notMyReactionEmoji(from.notMyReactionEmoji())
                .notReviewerId(from.notReviewerId())
                .deployedBefore(from.deployedBefore())
                .deployedAfter(from.deployedAfter())
                .environment(from.environment())
                .mergeUserId(from.mergeUserId())
                .mergeUserUsername(from.mergeUserUsername())
                .approverIds(from.approverIds())
                .approvedByIds(from.approvedByIds())
                .approvedByUsernames(from.approvedByUsernames())
                .iids(from.iids());
    }

    public GitLabProjectMergeRequestsListFilterBuilder authorId(final Long authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder assigneeId(final String assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder assigneeUsername(final List<String> assigneeUsername) {
        this.assigneeUsername = assigneeUsername;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder reviewerUsername(final String reviewerUsername) {
        this.reviewerUsername = reviewerUsername;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder milestone(final String milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder reviewerId(final String reviewerId) {
        this.reviewerId = reviewerId;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder state(final GitLabProjectMergeRequestsListState state) {
        this.state = state;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder orderBy(final GitLabProjectMergeRequestsListOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder sort(final GitLabProjectMergeRequestsListSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder withLabelsDetails(final Boolean withLabelsDetails) {
        this.withLabelsDetails = withLabelsDetails;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder withMergeStatusRecheck(final Boolean withMergeStatusRecheck) {
        this.withMergeStatusRecheck = withMergeStatusRecheck;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder mergedAfter(final Instant mergedAfter) {
        this.mergedAfter = mergedAfter;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder mergedBefore(final Instant mergedBefore) {
        this.mergedBefore = mergedBefore;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder view(final GitLabProjectMergeRequestsListView view) {
        this.view = view;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder scope(final GitLabProjectMergeRequestsListScope scope) {
        this.scope = scope;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder sourceBranch(final String sourceBranch) {
        this.sourceBranch = sourceBranch;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder sourceProjectId(final Long sourceProjectId) {
        this.sourceProjectId = sourceProjectId;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder targetBranch(final String targetBranch) {
        this.targetBranch = targetBranch;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder in(final String in) {
        this.in = in;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder wip(final GitLabProjectMergeRequestsListWip wip) {
        this.wip = wip;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder notAuthorId(final Long notAuthorId) {
        this.notAuthorId = notAuthorId;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder notAuthorUsername(final String notAuthorUsername) {
        this.notAuthorUsername = notAuthorUsername;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder notAssigneeId(final String notAssigneeId) {
        this.notAssigneeId = notAssigneeId;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder notAssigneeUsername(final List<String> notAssigneeUsername) {
        this.notAssigneeUsername = notAssigneeUsername;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder notReviewerUsername(final String notReviewerUsername) {
        this.notReviewerUsername = notReviewerUsername;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder notLabels(final List<String> notLabels) {
        this.notLabels = notLabels;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder notMilestone(final String notMilestone) {
        this.notMilestone = notMilestone;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder notMyReactionEmoji(final String notMyReactionEmoji) {
        this.notMyReactionEmoji = notMyReactionEmoji;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder notReviewerId(final Long notReviewerId) {
        this.notReviewerId = notReviewerId;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder deployedBefore(final Instant deployedBefore) {
        this.deployedBefore = deployedBefore;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder deployedAfter(final Instant deployedAfter) {
        this.deployedAfter = deployedAfter;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder mergeUserId(final Long mergeUserId) {
        this.mergeUserId = mergeUserId;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder mergeUserUsername(final String mergeUserUsername) {
        this.mergeUserUsername = mergeUserUsername;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder approverIds(final GitLabProjectMergeRequestsListApproverIds approverIds) {
        this.approverIds = approverIds;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder approvedByIds(final GitLabProjectMergeRequestsListApprovedByIds approvedByIds) {
        this.approvedByIds = approvedByIds;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder approvedByUsernames(final GitLabProjectMergeRequestsListApprovedByUsernames approvedByUsernames) {
        this.approvedByUsernames = approvedByUsernames;
        return this;
    }

    public GitLabProjectMergeRequestsListFilterBuilder iids(final List<Long> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabProjectMergeRequestsListFilter build() {
        return new GitLabProjectMergeRequestsListFilter(authorId, authorUsername, assigneeId, assigneeUsername, reviewerUsername, labels, milestone, myReactionEmoji, reviewerId, state, orderBy, sort, withLabelsDetails, withMergeStatusRecheck, createdAfter, createdBefore, updatedAfter, updatedBefore, mergedAfter, mergedBefore, view, scope, sourceBranch, sourceProjectId, targetBranch, search, in, wip, draft, notAuthorId, notAuthorUsername, notAssigneeId, notAssigneeUsername, notReviewerUsername, notLabels, notMilestone, notMyReactionEmoji, notReviewerId, deployedBefore, deployedAfter, environment, mergeUserId, mergeUserUsername, approverIds, approvedByIds, approvedByUsernames, iids);
    }
}
