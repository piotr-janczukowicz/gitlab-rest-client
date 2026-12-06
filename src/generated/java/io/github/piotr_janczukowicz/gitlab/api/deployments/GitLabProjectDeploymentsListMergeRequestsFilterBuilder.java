package io.github.piotr_janczukowicz.gitlab.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabProjectDeploymentsListMergeRequestsFilterBuilder {

    private Long authorId;
    private String authorUsername;
    private String assigneeId;
    private List<String> assigneeUsername;
    private String reviewerUsername;
    private List<String> labels;
    private String milestone;
    private String myReactionEmoji;
    private String reviewerId;
    private GitLabProjectDeploymentsListMergeRequestsState state;
    private GitLabProjectDeploymentsListMergeRequestsOrderBy orderBy;
    private GitLabProjectDeploymentsListMergeRequestsSort sort;
    private Boolean withLabelsDetails;
    private Boolean withMergeStatusRecheck;
    private Instant createdAfter;
    private Instant createdBefore;
    private Instant updatedAfter;
    private Instant updatedBefore;
    private Instant mergedAfter;
    private Instant mergedBefore;
    private GitLabProjectDeploymentsListMergeRequestsView view;
    private GitLabProjectDeploymentsListMergeRequestsScope scope;
    private String sourceBranch;
    private Long sourceProjectId;
    private String targetBranch;
    private String search;
    private String in;
    private GitLabProjectDeploymentsListMergeRequestsWip wip;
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

    private GitLabProjectDeploymentsListMergeRequestsFilterBuilder() {}

    public static GitLabProjectDeploymentsListMergeRequestsFilterBuilder builder() {
        return new GitLabProjectDeploymentsListMergeRequestsFilterBuilder();
    }

    public static GitLabProjectDeploymentsListMergeRequestsFilterBuilder builder(final GitLabProjectDeploymentsListMergeRequestsFilter from) {
        return new GitLabProjectDeploymentsListMergeRequestsFilterBuilder()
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
                .mergeUserUsername(from.mergeUserUsername());
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder authorId(final Long authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder assigneeId(final String assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder assigneeUsername(final List<String> assigneeUsername) {
        this.assigneeUsername = assigneeUsername;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder reviewerUsername(final String reviewerUsername) {
        this.reviewerUsername = reviewerUsername;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder milestone(final String milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder reviewerId(final String reviewerId) {
        this.reviewerId = reviewerId;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder state(final GitLabProjectDeploymentsListMergeRequestsState state) {
        this.state = state;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder orderBy(final GitLabProjectDeploymentsListMergeRequestsOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder sort(final GitLabProjectDeploymentsListMergeRequestsSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder withLabelsDetails(final Boolean withLabelsDetails) {
        this.withLabelsDetails = withLabelsDetails;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder withMergeStatusRecheck(final Boolean withMergeStatusRecheck) {
        this.withMergeStatusRecheck = withMergeStatusRecheck;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder mergedAfter(final Instant mergedAfter) {
        this.mergedAfter = mergedAfter;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder mergedBefore(final Instant mergedBefore) {
        this.mergedBefore = mergedBefore;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder view(final GitLabProjectDeploymentsListMergeRequestsView view) {
        this.view = view;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder scope(final GitLabProjectDeploymentsListMergeRequestsScope scope) {
        this.scope = scope;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder sourceBranch(final String sourceBranch) {
        this.sourceBranch = sourceBranch;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder sourceProjectId(final Long sourceProjectId) {
        this.sourceProjectId = sourceProjectId;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder targetBranch(final String targetBranch) {
        this.targetBranch = targetBranch;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder in(final String in) {
        this.in = in;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder wip(final GitLabProjectDeploymentsListMergeRequestsWip wip) {
        this.wip = wip;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder draft(final Boolean draft) {
        this.draft = draft;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder notAuthorId(final Long notAuthorId) {
        this.notAuthorId = notAuthorId;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder notAuthorUsername(final String notAuthorUsername) {
        this.notAuthorUsername = notAuthorUsername;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder notAssigneeId(final String notAssigneeId) {
        this.notAssigneeId = notAssigneeId;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder notAssigneeUsername(final List<String> notAssigneeUsername) {
        this.notAssigneeUsername = notAssigneeUsername;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder notReviewerUsername(final String notReviewerUsername) {
        this.notReviewerUsername = notReviewerUsername;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder notLabels(final List<String> notLabels) {
        this.notLabels = notLabels;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder notMilestone(final String notMilestone) {
        this.notMilestone = notMilestone;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder notMyReactionEmoji(final String notMyReactionEmoji) {
        this.notMyReactionEmoji = notMyReactionEmoji;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder notReviewerId(final Long notReviewerId) {
        this.notReviewerId = notReviewerId;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder deployedBefore(final Instant deployedBefore) {
        this.deployedBefore = deployedBefore;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder deployedAfter(final Instant deployedAfter) {
        this.deployedAfter = deployedAfter;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder mergeUserId(final Long mergeUserId) {
        this.mergeUserId = mergeUserId;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilterBuilder mergeUserUsername(final String mergeUserUsername) {
        this.mergeUserUsername = mergeUserUsername;
        return this;
    }

    public GitLabProjectDeploymentsListMergeRequestsFilter build() {
        return new GitLabProjectDeploymentsListMergeRequestsFilter(authorId, authorUsername, assigneeId, assigneeUsername, reviewerUsername, labels, milestone, myReactionEmoji, reviewerId, state, orderBy, sort, withLabelsDetails, withMergeStatusRecheck, createdAfter, createdBefore, updatedAfter, updatedBefore, mergedAfter, mergedBefore, view, scope, sourceBranch, sourceProjectId, targetBranch, search, in, wip, draft, notAuthorId, notAuthorUsername, notAssigneeId, notAssigneeUsername, notReviewerUsername, notLabels, notMilestone, notMyReactionEmoji, notReviewerId, deployedBefore, deployedAfter, environment, mergeUserId, mergeUserUsername);
    }
}
