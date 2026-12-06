package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabGroupMergeRequestsListFilterBuilder {

    private Long authorId;
    private String authorUsername;
    private String assigneeId;
    private List<String> assigneeUsername;
    private String reviewerUsername;
    private List<String> labels;
    private String milestone;
    private String myReactionEmoji;
    private String reviewerId;
    private GitLabGroupMergeRequestsListState state;
    private GitLabGroupMergeRequestsListOrderBy orderBy;
    private GitLabGroupMergeRequestsListSort sort;
    private Boolean withLabelsDetails;
    private Boolean withMergeStatusRecheck;
    private Instant createdAfter;
    private Instant createdBefore;
    private Instant updatedAfter;
    private Instant updatedBefore;
    private Instant mergedAfter;
    private Instant mergedBefore;
    private GitLabGroupMergeRequestsListView view;
    private GitLabGroupMergeRequestsListScope scope;
    private String sourceBranch;
    private Long sourceProjectId;
    private String targetBranch;
    private String search;
    private String in;
    private GitLabGroupMergeRequestsListWip wip;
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
    private GitLabGroupMergeRequestsListApproverIds approverIds;
    private GitLabGroupMergeRequestsListApprovedByIds approvedByIds;
    private GitLabGroupMergeRequestsListApprovedByUsernames approvedByUsernames;
    private Boolean nonArchived;

    private GitLabGroupMergeRequestsListFilterBuilder() {}

    public static GitLabGroupMergeRequestsListFilterBuilder builder() {
        return new GitLabGroupMergeRequestsListFilterBuilder();
    }

    public static GitLabGroupMergeRequestsListFilterBuilder builder(final GitLabGroupMergeRequestsListFilter from) {
        return new GitLabGroupMergeRequestsListFilterBuilder()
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
                .nonArchived(from.nonArchived());
    }

    public GitLabGroupMergeRequestsListFilterBuilder authorId(final Long authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder assigneeId(final String assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder assigneeUsername(final List<String> assigneeUsername) {
        this.assigneeUsername = assigneeUsername;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder reviewerUsername(final String reviewerUsername) {
        this.reviewerUsername = reviewerUsername;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder milestone(final String milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder reviewerId(final String reviewerId) {
        this.reviewerId = reviewerId;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder state(final GitLabGroupMergeRequestsListState state) {
        this.state = state;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder orderBy(final GitLabGroupMergeRequestsListOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder sort(final GitLabGroupMergeRequestsListSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder withLabelsDetails(final Boolean withLabelsDetails) {
        this.withLabelsDetails = withLabelsDetails;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder withMergeStatusRecheck(final Boolean withMergeStatusRecheck) {
        this.withMergeStatusRecheck = withMergeStatusRecheck;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder mergedAfter(final Instant mergedAfter) {
        this.mergedAfter = mergedAfter;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder mergedBefore(final Instant mergedBefore) {
        this.mergedBefore = mergedBefore;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder view(final GitLabGroupMergeRequestsListView view) {
        this.view = view;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder scope(final GitLabGroupMergeRequestsListScope scope) {
        this.scope = scope;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder sourceBranch(final String sourceBranch) {
        this.sourceBranch = sourceBranch;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder sourceProjectId(final Long sourceProjectId) {
        this.sourceProjectId = sourceProjectId;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder targetBranch(final String targetBranch) {
        this.targetBranch = targetBranch;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder in(final String in) {
        this.in = in;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder wip(final GitLabGroupMergeRequestsListWip wip) {
        this.wip = wip;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder notAuthorId(final Long notAuthorId) {
        this.notAuthorId = notAuthorId;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder notAuthorUsername(final String notAuthorUsername) {
        this.notAuthorUsername = notAuthorUsername;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder notAssigneeId(final String notAssigneeId) {
        this.notAssigneeId = notAssigneeId;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder notAssigneeUsername(final List<String> notAssigneeUsername) {
        this.notAssigneeUsername = notAssigneeUsername;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder notReviewerUsername(final String notReviewerUsername) {
        this.notReviewerUsername = notReviewerUsername;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder notLabels(final List<String> notLabels) {
        this.notLabels = notLabels;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder notMilestone(final String notMilestone) {
        this.notMilestone = notMilestone;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder notMyReactionEmoji(final String notMyReactionEmoji) {
        this.notMyReactionEmoji = notMyReactionEmoji;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder notReviewerId(final Long notReviewerId) {
        this.notReviewerId = notReviewerId;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder deployedBefore(final Instant deployedBefore) {
        this.deployedBefore = deployedBefore;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder deployedAfter(final Instant deployedAfter) {
        this.deployedAfter = deployedAfter;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder mergeUserId(final Long mergeUserId) {
        this.mergeUserId = mergeUserId;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder mergeUserUsername(final String mergeUserUsername) {
        this.mergeUserUsername = mergeUserUsername;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder approverIds(final GitLabGroupMergeRequestsListApproverIds approverIds) {
        this.approverIds = approverIds;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder approvedByIds(final GitLabGroupMergeRequestsListApprovedByIds approvedByIds) {
        this.approvedByIds = approvedByIds;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder approvedByUsernames(final GitLabGroupMergeRequestsListApprovedByUsernames approvedByUsernames) {
        this.approvedByUsernames = approvedByUsernames;
        return this;
    }

    public GitLabGroupMergeRequestsListFilterBuilder nonArchived(final Boolean nonArchived) {
        this.nonArchived = nonArchived;
        return this;
    }

    public GitLabGroupMergeRequestsListFilter build() {
        return new GitLabGroupMergeRequestsListFilter(authorId, authorUsername, assigneeId, assigneeUsername, reviewerUsername, labels, milestone, myReactionEmoji, reviewerId, state, orderBy, sort, withLabelsDetails, withMergeStatusRecheck, createdAfter, createdBefore, updatedAfter, updatedBefore, mergedAfter, mergedBefore, view, scope, sourceBranch, sourceProjectId, targetBranch, search, in, wip, draft, notAuthorId, notAuthorUsername, notAssigneeId, notAssigneeUsername, notReviewerUsername, notLabels, notMilestone, notMyReactionEmoji, notReviewerId, deployedBefore, deployedAfter, environment, mergeUserId, mergeUserUsername, approverIds, approvedByIds, approvedByUsernames, nonArchived);
    }
}
