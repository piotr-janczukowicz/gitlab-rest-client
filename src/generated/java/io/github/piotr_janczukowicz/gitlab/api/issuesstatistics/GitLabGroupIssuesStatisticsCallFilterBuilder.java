package io.github.piotr_janczukowicz.gitlab.api.issuesstatistics;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabGroupIssuesStatisticsCallFilterBuilder {

    private List<String> labels;
    private String milestone;
    private GitLabGroupIssuesStatisticsCallMilestoneId milestoneId;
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
    private GitLabGroupIssuesStatisticsCallNotMilestoneId notMilestoneId;
    private List<Long> notIids;
    private Long notAuthorId;
    private String notAuthorUsername;
    private Long notAssigneeId;
    private List<String> notAssigneeUsername;
    private Integer notWeight;
    private String notIterationId;
    private String notIterationTitle;
    private GitLabGroupIssuesStatisticsCallScope scope;
    private String myReactionEmoji;
    private Boolean confidential;
    private String weight;
    private String epicId;
    private GitLabGroupIssuesStatisticsCallHealthStatus healthStatus;
    private String iterationId;
    private String iterationTitle;

    private GitLabGroupIssuesStatisticsCallFilterBuilder() {}

    public static GitLabGroupIssuesStatisticsCallFilterBuilder builder() {
        return new GitLabGroupIssuesStatisticsCallFilterBuilder();
    }

    public static GitLabGroupIssuesStatisticsCallFilterBuilder builder(final GitLabGroupIssuesStatisticsCallFilter from) {
        return new GitLabGroupIssuesStatisticsCallFilterBuilder()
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

    public GitLabGroupIssuesStatisticsCallFilterBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabGroupIssuesStatisticsCallFilterBuilder milestone(final String milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitLabGroupIssuesStatisticsCallFilterBuilder milestoneId(final GitLabGroupIssuesStatisticsCallMilestoneId milestoneId) {
        this.milestoneId = milestoneId;
        return this;
    }

    public GitLabGroupIssuesStatisticsCallFilterBuilder iids(final List<Long> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabGroupIssuesStatisticsCallFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupIssuesStatisticsCallFilterBuilder in(final String in) {
        this.in = in;
        return this;
    }

    public GitLabGroupIssuesStatisticsCallFilterBuilder authorId(final Long authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabGroupIssuesStatisticsCallFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabGroupIssuesStatisticsCallFilterBuilder assigneeId(final String assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabGroupIssuesStatisticsCallFilterBuilder assigneeUsername(final List<String> assigneeUsername) {
        this.assigneeUsername = assigneeUsername;
        return this;
    }

    public GitLabGroupIssuesStatisticsCallFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabGroupIssuesStatisticsCallFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabGroupIssuesStatisticsCallFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabGroupIssuesStatisticsCallFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabGroupIssuesStatisticsCallFilterBuilder notLabels(final List<String> notLabels) {
        this.notLabels = notLabels;
        return this;
    }

    public GitLabGroupIssuesStatisticsCallFilterBuilder notMilestone(final String notMilestone) {
        this.notMilestone = notMilestone;
        return this;
    }

    public GitLabGroupIssuesStatisticsCallFilterBuilder notMilestoneId(final GitLabGroupIssuesStatisticsCallNotMilestoneId notMilestoneId) {
        this.notMilestoneId = notMilestoneId;
        return this;
    }

    public GitLabGroupIssuesStatisticsCallFilterBuilder notIids(final List<Long> notIids) {
        this.notIids = notIids;
        return this;
    }

    public GitLabGroupIssuesStatisticsCallFilterBuilder notAuthorId(final Long notAuthorId) {
        this.notAuthorId = notAuthorId;
        return this;
    }

    public GitLabGroupIssuesStatisticsCallFilterBuilder notAuthorUsername(final String notAuthorUsername) {
        this.notAuthorUsername = notAuthorUsername;
        return this;
    }

    public GitLabGroupIssuesStatisticsCallFilterBuilder notAssigneeId(final Long notAssigneeId) {
        this.notAssigneeId = notAssigneeId;
        return this;
    }

    public GitLabGroupIssuesStatisticsCallFilterBuilder notAssigneeUsername(final List<String> notAssigneeUsername) {
        this.notAssigneeUsername = notAssigneeUsername;
        return this;
    }

    public GitLabGroupIssuesStatisticsCallFilterBuilder notWeight(final Integer notWeight) {
        this.notWeight = notWeight;
        return this;
    }

    public GitLabGroupIssuesStatisticsCallFilterBuilder notIterationId(final String notIterationId) {
        this.notIterationId = notIterationId;
        return this;
    }

    public GitLabGroupIssuesStatisticsCallFilterBuilder notIterationTitle(final String notIterationTitle) {
        this.notIterationTitle = notIterationTitle;
        return this;
    }

    public GitLabGroupIssuesStatisticsCallFilterBuilder scope(final GitLabGroupIssuesStatisticsCallScope scope) {
        this.scope = scope;
        return this;
    }

    public GitLabGroupIssuesStatisticsCallFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabGroupIssuesStatisticsCallFilterBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabGroupIssuesStatisticsCallFilterBuilder weight(final String weight) {
        this.weight = weight;
        return this;
    }

    public GitLabGroupIssuesStatisticsCallFilterBuilder epicId(final String epicId) {
        this.epicId = epicId;
        return this;
    }

    public GitLabGroupIssuesStatisticsCallFilterBuilder healthStatus(final GitLabGroupIssuesStatisticsCallHealthStatus healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    public GitLabGroupIssuesStatisticsCallFilterBuilder iterationId(final String iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabGroupIssuesStatisticsCallFilterBuilder iterationTitle(final String iterationTitle) {
        this.iterationTitle = iterationTitle;
        return this;
    }

    public GitLabGroupIssuesStatisticsCallFilter build() {
        return new GitLabGroupIssuesStatisticsCallFilter(labels, milestone, milestoneId, iids, search, in, authorId, authorUsername, assigneeId, assigneeUsername, createdAfter, createdBefore, updatedAfter, updatedBefore, notLabels, notMilestone, notMilestoneId, notIids, notAuthorId, notAuthorUsername, notAssigneeId, notAssigneeUsername, notWeight, notIterationId, notIterationTitle, scope, myReactionEmoji, confidential, weight, epicId, healthStatus, iterationId, iterationTitle);
    }
}
