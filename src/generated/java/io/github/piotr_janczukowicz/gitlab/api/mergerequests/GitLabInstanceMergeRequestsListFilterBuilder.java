package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabInstanceMergeRequestsListFilterBuilder {

    private Long authorId;
    private String authorUsername;
    private String assigneeId;
    private List<String> assigneeUsername;
    private String reviewerUsername;
    private List<String> labels;
    private String milestone;
    private String myReactionEmoji;
    private String reviewerId;
    private GitLabInstanceMergeRequestsListState state;
    private GitLabInstanceMergeRequestsListOrderBy orderBy;
    private GitLabInstanceMergeRequestsListSort sort;
    private Boolean withLabelsDetails;
    private Boolean withMergeStatusRecheck;
    private Instant createdAfter;
    private Instant createdBefore;
    private Instant updatedAfter;
    private Instant updatedBefore;
    private Instant mergedAfter;
    private Instant mergedBefore;
    private GitLabInstanceMergeRequestsListView view;
    private GitLabInstanceMergeRequestsListScope scope;
    private String sourceBranch;
    private Long sourceProjectId;
    private String targetBranch;
    private String search;
    private String in;
    private GitLabInstanceMergeRequestsListWip wip;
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
    private GitLabInstanceMergeRequestsListApproverIds approverIds;
    private GitLabInstanceMergeRequestsListApprovedByIds approvedByIds;
    private GitLabInstanceMergeRequestsListApprovedByUsernames approvedByUsernames;
    private Boolean nonArchived;

    private GitLabInstanceMergeRequestsListFilterBuilder() {}

    public static GitLabInstanceMergeRequestsListFilterBuilder builder() {
        return new GitLabInstanceMergeRequestsListFilterBuilder();
    }

    public static GitLabInstanceMergeRequestsListFilterBuilder builder(final GitLabInstanceMergeRequestsListFilter from) {
        return new GitLabInstanceMergeRequestsListFilterBuilder()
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

    public GitLabInstanceMergeRequestsListFilterBuilder authorId(final Long authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder assigneeId(final String assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder assigneeUsername(final List<String> assigneeUsername) {
        this.assigneeUsername = assigneeUsername;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder reviewerUsername(final String reviewerUsername) {
        this.reviewerUsername = reviewerUsername;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder milestone(final String milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder reviewerId(final String reviewerId) {
        this.reviewerId = reviewerId;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder state(final GitLabInstanceMergeRequestsListState state) {
        this.state = state;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder orderBy(final GitLabInstanceMergeRequestsListOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder sort(final GitLabInstanceMergeRequestsListSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder withLabelsDetails(final Boolean withLabelsDetails) {
        this.withLabelsDetails = withLabelsDetails;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder withMergeStatusRecheck(final Boolean withMergeStatusRecheck) {
        this.withMergeStatusRecheck = withMergeStatusRecheck;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder mergedAfter(final Instant mergedAfter) {
        this.mergedAfter = mergedAfter;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder mergedBefore(final Instant mergedBefore) {
        this.mergedBefore = mergedBefore;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder view(final GitLabInstanceMergeRequestsListView view) {
        this.view = view;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder scope(final GitLabInstanceMergeRequestsListScope scope) {
        this.scope = scope;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder sourceBranch(final String sourceBranch) {
        this.sourceBranch = sourceBranch;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder sourceProjectId(final Long sourceProjectId) {
        this.sourceProjectId = sourceProjectId;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder targetBranch(final String targetBranch) {
        this.targetBranch = targetBranch;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder in(final String in) {
        this.in = in;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder wip(final GitLabInstanceMergeRequestsListWip wip) {
        this.wip = wip;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder notAuthorId(final Long notAuthorId) {
        this.notAuthorId = notAuthorId;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder notAuthorUsername(final String notAuthorUsername) {
        this.notAuthorUsername = notAuthorUsername;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder notAssigneeId(final String notAssigneeId) {
        this.notAssigneeId = notAssigneeId;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder notAssigneeUsername(final List<String> notAssigneeUsername) {
        this.notAssigneeUsername = notAssigneeUsername;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder notReviewerUsername(final String notReviewerUsername) {
        this.notReviewerUsername = notReviewerUsername;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder notLabels(final List<String> notLabels) {
        this.notLabels = notLabels;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder notMilestone(final String notMilestone) {
        this.notMilestone = notMilestone;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder notMyReactionEmoji(final String notMyReactionEmoji) {
        this.notMyReactionEmoji = notMyReactionEmoji;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder notReviewerId(final Long notReviewerId) {
        this.notReviewerId = notReviewerId;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder deployedBefore(final Instant deployedBefore) {
        this.deployedBefore = deployedBefore;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder deployedAfter(final Instant deployedAfter) {
        this.deployedAfter = deployedAfter;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder mergeUserId(final Long mergeUserId) {
        this.mergeUserId = mergeUserId;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder mergeUserUsername(final String mergeUserUsername) {
        this.mergeUserUsername = mergeUserUsername;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder approverIds(final GitLabInstanceMergeRequestsListApproverIds approverIds) {
        this.approverIds = approverIds;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder approvedByIds(final GitLabInstanceMergeRequestsListApprovedByIds approvedByIds) {
        this.approvedByIds = approvedByIds;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder approvedByUsernames(final GitLabInstanceMergeRequestsListApprovedByUsernames approvedByUsernames) {
        this.approvedByUsernames = approvedByUsernames;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilterBuilder nonArchived(final Boolean nonArchived) {
        this.nonArchived = nonArchived;
        return this;
    }

    public GitLabInstanceMergeRequestsListFilter build() {
        return new GitLabInstanceMergeRequestsListFilter(authorId, authorUsername, assigneeId, assigneeUsername, reviewerUsername, labels, milestone, myReactionEmoji, reviewerId, state, orderBy, sort, withLabelsDetails, withMergeStatusRecheck, createdAfter, createdBefore, updatedAfter, updatedBefore, mergedAfter, mergedBefore, view, scope, sourceBranch, sourceProjectId, targetBranch, search, in, wip, draft, notAuthorId, notAuthorUsername, notAssigneeId, notAssigneeUsername, notReviewerUsername, notLabels, notMilestone, notMyReactionEmoji, notReviewerId, deployedBefore, deployedAfter, environment, mergeUserId, mergeUserUsername, approverIds, approvedByIds, approvedByUsernames, nonArchived);
    }
}
