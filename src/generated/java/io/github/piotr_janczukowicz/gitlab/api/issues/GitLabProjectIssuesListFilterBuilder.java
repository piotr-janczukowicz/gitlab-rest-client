package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabProjectIssuesListFilterBuilder {

    private Boolean withLabelsDetails;
    private GitLabProjectIssuesListState state;
    private Long closedById;
    private GitLabProjectIssuesListDueDate dueDate;
    private GitLabProjectIssuesListIssueType issueType;
    private List<String> labels;
    private String milestone;
    private GitLabProjectIssuesListMilestoneId milestoneId;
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
    private GitLabProjectIssuesListNotMilestoneId notMilestoneId;
    private List<Long> notIids;
    private Long notAuthorId;
    private String notAuthorUsername;
    private Long notAssigneeId;
    private List<String> notAssigneeUsername;
    private Integer notWeight;
    private String notIterationId;
    private String notIterationTitle;
    private GitLabProjectIssuesListScope scope;
    private String myReactionEmoji;
    private Boolean confidential;
    private String weight;
    private String epicId;
    private GitLabProjectIssuesListHealthStatus healthStatus;
    private String iterationId;
    private String iterationTitle;
    private String cursor;

    private GitLabProjectIssuesListFilterBuilder() {}

    public static GitLabProjectIssuesListFilterBuilder builder() {
        return new GitLabProjectIssuesListFilterBuilder();
    }

    public static GitLabProjectIssuesListFilterBuilder builder(final GitLabProjectIssuesListFilter from) {
        return new GitLabProjectIssuesListFilterBuilder()
                .withLabelsDetails(from.withLabelsDetails())
                .state(from.state())
                .closedById(from.closedById())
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
                .cursor(from.cursor());
    }

    public GitLabProjectIssuesListFilterBuilder withLabelsDetails(final Boolean withLabelsDetails) {
        this.withLabelsDetails = withLabelsDetails;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder state(final GitLabProjectIssuesListState state) {
        this.state = state;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder closedById(final Long closedById) {
        this.closedById = closedById;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder dueDate(final GitLabProjectIssuesListDueDate dueDate) {
        this.dueDate = dueDate;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder issueType(final GitLabProjectIssuesListIssueType issueType) {
        this.issueType = issueType;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder milestone(final String milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder milestoneId(final GitLabProjectIssuesListMilestoneId milestoneId) {
        this.milestoneId = milestoneId;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder iids(final List<Long> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder in(final String in) {
        this.in = in;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder authorId(final Long authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder assigneeId(final String assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder assigneeUsername(final List<String> assigneeUsername) {
        this.assigneeUsername = assigneeUsername;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder notLabels(final List<String> notLabels) {
        this.notLabels = notLabels;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder notMilestone(final String notMilestone) {
        this.notMilestone = notMilestone;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder notMilestoneId(final GitLabProjectIssuesListNotMilestoneId notMilestoneId) {
        this.notMilestoneId = notMilestoneId;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder notIids(final List<Long> notIids) {
        this.notIids = notIids;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder notAuthorId(final Long notAuthorId) {
        this.notAuthorId = notAuthorId;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder notAuthorUsername(final String notAuthorUsername) {
        this.notAuthorUsername = notAuthorUsername;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder notAssigneeId(final Long notAssigneeId) {
        this.notAssigneeId = notAssigneeId;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder notAssigneeUsername(final List<String> notAssigneeUsername) {
        this.notAssigneeUsername = notAssigneeUsername;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder notWeight(final Integer notWeight) {
        this.notWeight = notWeight;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder notIterationId(final String notIterationId) {
        this.notIterationId = notIterationId;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder notIterationTitle(final String notIterationTitle) {
        this.notIterationTitle = notIterationTitle;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder scope(final GitLabProjectIssuesListScope scope) {
        this.scope = scope;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder weight(final String weight) {
        this.weight = weight;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder epicId(final String epicId) {
        this.epicId = epicId;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder healthStatus(final GitLabProjectIssuesListHealthStatus healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder iterationId(final String iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder iterationTitle(final String iterationTitle) {
        this.iterationTitle = iterationTitle;
        return this;
    }

    public GitLabProjectIssuesListFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabProjectIssuesListFilter build() {
        return new GitLabProjectIssuesListFilter(withLabelsDetails, state, closedById, dueDate, issueType, labels, milestone, milestoneId, iids, search, in, authorId, authorUsername, assigneeId, assigneeUsername, createdAfter, createdBefore, updatedAfter, updatedBefore, notLabels, notMilestone, notMilestoneId, notIids, notAuthorId, notAuthorUsername, notAssigneeId, notAssigneeUsername, notWeight, notIterationId, notIterationTitle, scope, myReactionEmoji, confidential, weight, epicId, healthStatus, iterationId, iterationTitle, cursor);
    }
}
