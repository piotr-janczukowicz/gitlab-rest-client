package io.github.piotr_janczukowicz.gitlab.api.issuesstatistics;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabProjectIssuesStatisticsCallFilterBuilder {

    private List<String> labels;
    private String milestone;
    private GitLabProjectIssuesStatisticsCallMilestoneId milestoneId;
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
    private GitLabProjectIssuesStatisticsCallNotMilestoneId notMilestoneId;
    private List<Long> notIids;
    private Long notAuthorId;
    private String notAuthorUsername;
    private Long notAssigneeId;
    private List<String> notAssigneeUsername;
    private Integer notWeight;
    private String notIterationId;
    private String notIterationTitle;
    private GitLabProjectIssuesStatisticsCallScope scope;
    private String myReactionEmoji;
    private Boolean confidential;
    private String weight;
    private String epicId;
    private GitLabProjectIssuesStatisticsCallHealthStatus healthStatus;
    private String iterationId;
    private String iterationTitle;

    private GitLabProjectIssuesStatisticsCallFilterBuilder() {}

    public static GitLabProjectIssuesStatisticsCallFilterBuilder builder() {
        return new GitLabProjectIssuesStatisticsCallFilterBuilder();
    }

    public static GitLabProjectIssuesStatisticsCallFilterBuilder builder(final GitLabProjectIssuesStatisticsCallFilter from) {
        return new GitLabProjectIssuesStatisticsCallFilterBuilder()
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

    public GitLabProjectIssuesStatisticsCallFilterBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabProjectIssuesStatisticsCallFilterBuilder milestone(final String milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitLabProjectIssuesStatisticsCallFilterBuilder milestoneId(final GitLabProjectIssuesStatisticsCallMilestoneId milestoneId) {
        this.milestoneId = milestoneId;
        return this;
    }

    public GitLabProjectIssuesStatisticsCallFilterBuilder iids(final List<Long> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabProjectIssuesStatisticsCallFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectIssuesStatisticsCallFilterBuilder in(final String in) {
        this.in = in;
        return this;
    }

    public GitLabProjectIssuesStatisticsCallFilterBuilder authorId(final Long authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabProjectIssuesStatisticsCallFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabProjectIssuesStatisticsCallFilterBuilder assigneeId(final String assigneeId) {
        this.assigneeId = assigneeId;
        return this;
    }

    public GitLabProjectIssuesStatisticsCallFilterBuilder assigneeUsername(final List<String> assigneeUsername) {
        this.assigneeUsername = assigneeUsername;
        return this;
    }

    public GitLabProjectIssuesStatisticsCallFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabProjectIssuesStatisticsCallFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabProjectIssuesStatisticsCallFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabProjectIssuesStatisticsCallFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabProjectIssuesStatisticsCallFilterBuilder notLabels(final List<String> notLabels) {
        this.notLabels = notLabels;
        return this;
    }

    public GitLabProjectIssuesStatisticsCallFilterBuilder notMilestone(final String notMilestone) {
        this.notMilestone = notMilestone;
        return this;
    }

    public GitLabProjectIssuesStatisticsCallFilterBuilder notMilestoneId(final GitLabProjectIssuesStatisticsCallNotMilestoneId notMilestoneId) {
        this.notMilestoneId = notMilestoneId;
        return this;
    }

    public GitLabProjectIssuesStatisticsCallFilterBuilder notIids(final List<Long> notIids) {
        this.notIids = notIids;
        return this;
    }

    public GitLabProjectIssuesStatisticsCallFilterBuilder notAuthorId(final Long notAuthorId) {
        this.notAuthorId = notAuthorId;
        return this;
    }

    public GitLabProjectIssuesStatisticsCallFilterBuilder notAuthorUsername(final String notAuthorUsername) {
        this.notAuthorUsername = notAuthorUsername;
        return this;
    }

    public GitLabProjectIssuesStatisticsCallFilterBuilder notAssigneeId(final Long notAssigneeId) {
        this.notAssigneeId = notAssigneeId;
        return this;
    }

    public GitLabProjectIssuesStatisticsCallFilterBuilder notAssigneeUsername(final List<String> notAssigneeUsername) {
        this.notAssigneeUsername = notAssigneeUsername;
        return this;
    }

    public GitLabProjectIssuesStatisticsCallFilterBuilder notWeight(final Integer notWeight) {
        this.notWeight = notWeight;
        return this;
    }

    public GitLabProjectIssuesStatisticsCallFilterBuilder notIterationId(final String notIterationId) {
        this.notIterationId = notIterationId;
        return this;
    }

    public GitLabProjectIssuesStatisticsCallFilterBuilder notIterationTitle(final String notIterationTitle) {
        this.notIterationTitle = notIterationTitle;
        return this;
    }

    public GitLabProjectIssuesStatisticsCallFilterBuilder scope(final GitLabProjectIssuesStatisticsCallScope scope) {
        this.scope = scope;
        return this;
    }

    public GitLabProjectIssuesStatisticsCallFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabProjectIssuesStatisticsCallFilterBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabProjectIssuesStatisticsCallFilterBuilder weight(final String weight) {
        this.weight = weight;
        return this;
    }

    public GitLabProjectIssuesStatisticsCallFilterBuilder epicId(final String epicId) {
        this.epicId = epicId;
        return this;
    }

    public GitLabProjectIssuesStatisticsCallFilterBuilder healthStatus(final GitLabProjectIssuesStatisticsCallHealthStatus healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    public GitLabProjectIssuesStatisticsCallFilterBuilder iterationId(final String iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabProjectIssuesStatisticsCallFilterBuilder iterationTitle(final String iterationTitle) {
        this.iterationTitle = iterationTitle;
        return this;
    }

    public GitLabProjectIssuesStatisticsCallFilter build() {
        return new GitLabProjectIssuesStatisticsCallFilter(labels, milestone, milestoneId, iids, search, in, authorId, authorUsername, assigneeId, assigneeUsername, createdAfter, createdBefore, updatedAfter, updatedBefore, notLabels, notMilestone, notMilestoneId, notIids, notAuthorId, notAuthorUsername, notAssigneeId, notAssigneeUsername, notWeight, notIterationId, notIterationTitle, scope, myReactionEmoji, confidential, weight, epicId, healthStatus, iterationId, iterationTitle);
    }
}
