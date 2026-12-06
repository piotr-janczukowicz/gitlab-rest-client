package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabGroupIssuesListFilterBuilder {

    private Boolean withLabelsDetails;
    private GitLabGroupIssuesListState state;
    private Long closedById;
    private GitLabGroupIssuesListOrderBy orderBy;
    private GitLabGroupIssuesListSort sort;
    private GitLabGroupIssuesListDueDate dueDate;
    private GitLabGroupIssuesListIssueType issueType;
    private List<String> labels;
    private String milestone;
    private GitLabGroupIssuesListMilestoneId milestoneId;
    private List<Long> iids;
    private String search;
    private String in;
    private Long authorId;
    private String authorUsername;
    private String assigneeId;
    private List<String> assigneeUsername;
    private Instant createdAfter;
    private Instant createdBefore;
    private Instant updatedAfter;
    private Instant updatedBefore;
    private List<String> notLabels;
    private String notMilestone;
    private GitLabGroupIssuesListNotMilestoneId notMilestoneId;
    private List<Long> notIids;
    private Long notAuthorId;
    private String notAuthorUsername;
    private Long notAssigneeId;
    private List<String> notAssigneeUsername;
    private Integer notWeight;
    private String notIterationId;
    private String notIterationTitle;
    private GitLabGroupIssuesListScope scope;
    private String myReactionEmoji;
    private Boolean confidential;
    private String weight;
    private String epicId;
    private GitLabGroupIssuesListHealthStatus healthStatus;
    private String iterationId;
    private String iterationTitle;
    private Boolean nonArchived;

    private GitLabGroupIssuesListFilterBuilder() {}

    public static GitLabGroupIssuesListFilterBuilder builder() {
        return new GitLabGroupIssuesListFilterBuilder();
    }

    public static GitLabGroupIssuesListFilterBuilder builder(final GitLabGroupIssuesListFilter from) {
        return new GitLabGroupIssuesListFilterBuilder()
                .withLabelsDetails(from.withLabelsDetails())
                .state(from.state())
                .closedById(from.closedById())
                .orderBy(from.orderBy())
                .sort(from.sort())
                .dueDate(from.dueDate())
                .issueType(from.issueType())
                .labels(from.labels())
                .milestone(from.milestone())
                .milestoneId(from.milestoneId())
                .iids(from.iids())
                .search(from.search())
                .in(from.in())
                .authorId(from.authorId())
                .authorUsername(from.authorUsername())
                .assigneeId(from.assigneeId())
                .assigneeUsername(from.assigneeUsername())
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore())
                .updatedAfter(from.updatedAfter())
                .updatedBefore(from.updatedBefore())
                .notLabels(from.notLabels())
                .notMilestone(from.notMilestone())
                .notMilestoneId(from.notMilestoneId())
                .notIids(from.notIids())
                .notAuthorId(from.notAuthorId())
                .notAuthorUsername(from.notAuthorUsername())
                .notAssigneeId(from.notAssigneeId())
                .notAssigneeUsername(from.notAssigneeUsername())
                .notWeight(from.notWeight())
                .notIterationId(from.notIterationId())
                .notIterationTitle(from.notIterationTitle())
                .scope(from.scope())
                .myReactionEmoji(from.myReactionEmoji())
                .confidential(from.confidential())
                .weight(from.weight())
                .epicId(from.epicId())
                .healthStatus(from.healthStatus())
                .iterationId(from.iterationId())
                .iterationTitle(from.iterationTitle())
                .nonArchived(from.nonArchived());
    }

    public GitLabGroupIssuesListFilterBuilder withLabelsDetails(final Boolean withLabelsDetails) {
        this.withLabelsDetails = withLabelsDetails;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder state(final GitLabGroupIssuesListState state) {
        this.state = state;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder closedById(final Long closedById) {
        this.closedById = closedById;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder orderBy(final GitLabGroupIssuesListOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder sort(final GitLabGroupIssuesListSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder dueDate(final GitLabGroupIssuesListDueDate dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder issueType(final GitLabGroupIssuesListIssueType issueType) {
        this.issueType = issueType;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder milestone(final String milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder milestoneId(final GitLabGroupIssuesListMilestoneId milestoneId) {
        this.milestoneId = milestoneId;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder iids(final List<Long> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder in(final String in) {
        this.in = in;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder authorId(final Long authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder assigneeId(final String assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder assigneeUsername(final List<String> assigneeUsername) {
        this.assigneeUsername = assigneeUsername;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder notLabels(final List<String> notLabels) {
        this.notLabels = notLabels;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder notMilestone(final String notMilestone) {
        this.notMilestone = notMilestone;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder notMilestoneId(final GitLabGroupIssuesListNotMilestoneId notMilestoneId) {
        this.notMilestoneId = notMilestoneId;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder notIids(final List<Long> notIids) {
        this.notIids = notIids;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder notAuthorId(final Long notAuthorId) {
        this.notAuthorId = notAuthorId;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder notAuthorUsername(final String notAuthorUsername) {
        this.notAuthorUsername = notAuthorUsername;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder notAssigneeId(final Long notAssigneeId) {
        this.notAssigneeId = notAssigneeId;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder notAssigneeUsername(final List<String> notAssigneeUsername) {
        this.notAssigneeUsername = notAssigneeUsername;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder notWeight(final Integer notWeight) {
        this.notWeight = notWeight;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder notIterationId(final String notIterationId) {
        this.notIterationId = notIterationId;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder notIterationTitle(final String notIterationTitle) {
        this.notIterationTitle = notIterationTitle;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder scope(final GitLabGroupIssuesListScope scope) {
        this.scope = scope;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder weight(final String weight) {
        this.weight = weight;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder epicId(final String epicId) {
        this.epicId = epicId;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder healthStatus(final GitLabGroupIssuesListHealthStatus healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder iterationId(final String iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder iterationTitle(final String iterationTitle) {
        this.iterationTitle = iterationTitle;
        return this;
    }

    public GitLabGroupIssuesListFilterBuilder nonArchived(final Boolean nonArchived) {
        this.nonArchived = nonArchived;
        return this;
    }

    public GitLabGroupIssuesListFilter build() {
        return new GitLabGroupIssuesListFilter(withLabelsDetails, state, closedById, orderBy, sort, dueDate, issueType, labels, milestone, milestoneId, iids, search, in, authorId, authorUsername, assigneeId, assigneeUsername, createdAfter, createdBefore, updatedAfter, updatedBefore, notLabels, notMilestone, notMilestoneId, notIids, notAuthorId, notAuthorUsername, notAssigneeId, notAssigneeUsername, notWeight, notIterationId, notIterationTitle, scope, myReactionEmoji, confidential, weight, epicId, healthStatus, iterationId, iterationTitle, nonArchived);
    }
}
