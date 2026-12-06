package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder {

    private List<String> labels;
    private String milestone;
    private GitLabInstanceIssuesCallIssuesStatisticsMilestoneId milestoneId;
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
    private GitLabInstanceIssuesCallIssuesStatisticsNotMilestoneId notMilestoneId;
    private List<Long> notIids;
    private Long notAuthorId;
    private String notAuthorUsername;
    private Long notAssigneeId;
    private List<String> notAssigneeUsername;
    private Integer notWeight;
    private String notIterationId;
    private String notIterationTitle;
    private GitLabInstanceIssuesCallIssuesStatisticsScope scope;
    private String myReactionEmoji;
    private Boolean confidential;
    private String weight;
    private String epicId;
    private GitLabInstanceIssuesCallIssuesStatisticsHealthStatus healthStatus;
    private String iterationId;
    private String iterationTitle;

    private GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder() {}

    public static GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder builder() {
        return new GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder();
    }

    public static GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder builder(final GitLabInstanceIssuesCallIssuesStatisticsFilter from) {
        return new GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder()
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
                .iterationTitle(from.iterationTitle());
    }

    public GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder milestone(final String milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder milestoneId(final GitLabInstanceIssuesCallIssuesStatisticsMilestoneId milestoneId) {
        this.milestoneId = milestoneId;
        return this;
    }

    public GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder iids(final List<Long> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder in(final String in) {
        this.in = in;
        return this;
    }

    public GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder authorId(final Long authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder assigneeId(final String assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder assigneeUsername(final List<String> assigneeUsername) {
        this.assigneeUsername = assigneeUsername;
        return this;
    }

    public GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder notLabels(final List<String> notLabels) {
        this.notLabels = notLabels;
        return this;
    }

    public GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder notMilestone(final String notMilestone) {
        this.notMilestone = notMilestone;
        return this;
    }

    public GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder notMilestoneId(final GitLabInstanceIssuesCallIssuesStatisticsNotMilestoneId notMilestoneId) {
        this.notMilestoneId = notMilestoneId;
        return this;
    }

    public GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder notIids(final List<Long> notIids) {
        this.notIids = notIids;
        return this;
    }

    public GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder notAuthorId(final Long notAuthorId) {
        this.notAuthorId = notAuthorId;
        return this;
    }

    public GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder notAuthorUsername(final String notAuthorUsername) {
        this.notAuthorUsername = notAuthorUsername;
        return this;
    }

    public GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder notAssigneeId(final Long notAssigneeId) {
        this.notAssigneeId = notAssigneeId;
        return this;
    }

    public GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder notAssigneeUsername(final List<String> notAssigneeUsername) {
        this.notAssigneeUsername = notAssigneeUsername;
        return this;
    }

    public GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder notWeight(final Integer notWeight) {
        this.notWeight = notWeight;
        return this;
    }

    public GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder notIterationId(final String notIterationId) {
        this.notIterationId = notIterationId;
        return this;
    }

    public GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder notIterationTitle(final String notIterationTitle) {
        this.notIterationTitle = notIterationTitle;
        return this;
    }

    public GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder scope(final GitLabInstanceIssuesCallIssuesStatisticsScope scope) {
        this.scope = scope;
        return this;
    }

    public GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder weight(final String weight) {
        this.weight = weight;
        return this;
    }

    public GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder epicId(final String epicId) {
        this.epicId = epicId;
        return this;
    }

    public GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder healthStatus(final GitLabInstanceIssuesCallIssuesStatisticsHealthStatus healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    public GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder iterationId(final String iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder iterationTitle(final String iterationTitle) {
        this.iterationTitle = iterationTitle;
        return this;
    }

    public GitLabInstanceIssuesCallIssuesStatisticsFilter build() {
        return new GitLabInstanceIssuesCallIssuesStatisticsFilter(labels, milestone, milestoneId, iids, search, in, authorId, authorUsername, assigneeId, assigneeUsername, createdAfter, createdBefore, updatedAfter, updatedBefore, notLabels, notMilestone, notMilestoneId, notIids, notAuthorId, notAuthorUsername, notAssigneeId, notAssigneeUsername, notWeight, notIterationId, notIterationTitle, scope, myReactionEmoji, confidential, weight, epicId, healthStatus, iterationId, iterationTitle);
    }
}
