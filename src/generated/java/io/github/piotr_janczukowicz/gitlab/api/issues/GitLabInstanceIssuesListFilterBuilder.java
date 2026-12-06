package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabInstanceIssuesListFilterBuilder {

    private Boolean withLabelsDetails;
    private GitLabInstanceIssuesListState state;
    private Long closedById;
    private GitLabInstanceIssuesListOrderBy orderBy;
    private GitLabInstanceIssuesListSort sort;
    private GitLabInstanceIssuesListDueDate dueDate;
    private GitLabInstanceIssuesListIssueType issueType;
    private List<String> labels;
    private String milestone;
    private GitLabInstanceIssuesListMilestoneId milestoneId;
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
    private GitLabInstanceIssuesListNotMilestoneId notMilestoneId;
    private List<Long> notIids;
    private Long notAuthorId;
    private String notAuthorUsername;
    private Long notAssigneeId;
    private List<String> notAssigneeUsername;
    private Integer notWeight;
    private String notIterationId;
    private String notIterationTitle;
    private GitLabInstanceIssuesListScope scope;
    private String myReactionEmoji;
    private Boolean confidential;
    private String weight;
    private String epicId;
    private GitLabInstanceIssuesListHealthStatus healthStatus;
    private String iterationId;
    private String iterationTitle;
    private Boolean nonArchived;

    private GitLabInstanceIssuesListFilterBuilder() {}

    public static GitLabInstanceIssuesListFilterBuilder builder() {
        return new GitLabInstanceIssuesListFilterBuilder();
    }

    public static GitLabInstanceIssuesListFilterBuilder builder(final GitLabInstanceIssuesListFilter from) {
        return new GitLabInstanceIssuesListFilterBuilder()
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

    public GitLabInstanceIssuesListFilterBuilder withLabelsDetails(final Boolean withLabelsDetails) {
        this.withLabelsDetails = withLabelsDetails;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder state(final GitLabInstanceIssuesListState state) {
        this.state = state;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder closedById(final Long closedById) {
        this.closedById = closedById;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder orderBy(final GitLabInstanceIssuesListOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder sort(final GitLabInstanceIssuesListSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder dueDate(final GitLabInstanceIssuesListDueDate dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder issueType(final GitLabInstanceIssuesListIssueType issueType) {
        this.issueType = issueType;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder milestone(final String milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder milestoneId(final GitLabInstanceIssuesListMilestoneId milestoneId) {
        this.milestoneId = milestoneId;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder iids(final List<Long> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder in(final String in) {
        this.in = in;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder authorId(final Long authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder assigneeId(final String assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder assigneeUsername(final List<String> assigneeUsername) {
        this.assigneeUsername = assigneeUsername;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder notLabels(final List<String> notLabels) {
        this.notLabels = notLabels;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder notMilestone(final String notMilestone) {
        this.notMilestone = notMilestone;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder notMilestoneId(final GitLabInstanceIssuesListNotMilestoneId notMilestoneId) {
        this.notMilestoneId = notMilestoneId;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder notIids(final List<Long> notIids) {
        this.notIids = notIids;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder notAuthorId(final Long notAuthorId) {
        this.notAuthorId = notAuthorId;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder notAuthorUsername(final String notAuthorUsername) {
        this.notAuthorUsername = notAuthorUsername;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder notAssigneeId(final Long notAssigneeId) {
        this.notAssigneeId = notAssigneeId;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder notAssigneeUsername(final List<String> notAssigneeUsername) {
        this.notAssigneeUsername = notAssigneeUsername;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder notWeight(final Integer notWeight) {
        this.notWeight = notWeight;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder notIterationId(final String notIterationId) {
        this.notIterationId = notIterationId;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder notIterationTitle(final String notIterationTitle) {
        this.notIterationTitle = notIterationTitle;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder scope(final GitLabInstanceIssuesListScope scope) {
        this.scope = scope;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder weight(final String weight) {
        this.weight = weight;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder epicId(final String epicId) {
        this.epicId = epicId;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder healthStatus(final GitLabInstanceIssuesListHealthStatus healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder iterationId(final String iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder iterationTitle(final String iterationTitle) {
        this.iterationTitle = iterationTitle;
        return this;
    }

    public GitLabInstanceIssuesListFilterBuilder nonArchived(final Boolean nonArchived) {
        this.nonArchived = nonArchived;
        return this;
    }

    public GitLabInstanceIssuesListFilter build() {
        return new GitLabInstanceIssuesListFilter(withLabelsDetails, state, closedById, orderBy, sort, dueDate, issueType, labels, milestone, milestoneId, iids, search, in, authorId, authorUsername, assigneeId, assigneeUsername, createdAfter, createdBefore, updatedAfter, updatedBefore, notLabels, notMilestone, notMilestoneId, notIids, notAuthorId, notAuthorUsername, notAssigneeId, notAssigneeUsername, notWeight, notIterationId, notIterationTitle, scope, myReactionEmoji, confidential, weight, epicId, healthStatus, iterationId, iterationTitle, nonArchived);
    }
}
