package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectWorkItemsUpdateWorkItemFeaturesBuilder {

    private GitLabProjectWorkItemsUpdateWorkItemFeaturesDescription description;
    private GitLabProjectWorkItemsUpdateWorkItemFeaturesAssignees assignees;
    private GitLabProjectWorkItemsUpdateWorkItemFeaturesLabels labels;
    private GitLabProjectWorkItemsUpdateWorkItemFeaturesMilestone milestone;
    private GitLabProjectWorkItemsUpdateWorkItemFeaturesHierarchy hierarchy;
    private GitLabProjectWorkItemsUpdateWorkItemFeaturesStartAndDueDate startAndDueDate;
    private GitLabProjectWorkItemsUpdateWorkItemFeaturesCrmContacts crmContacts;
    private GitLabProjectWorkItemsUpdateWorkItemFeaturesNotes notes;
    private GitLabProjectWorkItemsUpdateWorkItemFeaturesNotifications notifications;
    private GitLabProjectWorkItemsUpdateWorkItemFeaturesCurrentUserTodos currentUserTodos;
    private GitLabProjectWorkItemsUpdateWorkItemFeaturesAwardEmoji awardEmoji;
    private GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTracking timeTracking;
    private GitLabProjectWorkItemsUpdateWorkItemFeaturesColor color;
    private GitLabProjectWorkItemsUpdateWorkItemFeaturesHealthStatus healthStatus;
    private GitLabProjectWorkItemsUpdateWorkItemFeaturesIteration iteration;
    private GitLabProjectWorkItemsUpdateWorkItemFeaturesWeight weight;
    private GitLabProjectWorkItemsUpdateWorkItemFeaturesProgress progress;
    private GitLabProjectWorkItemsUpdateWorkItemFeaturesVerificationStatus verificationStatus;
    private GitLabProjectWorkItemsUpdateWorkItemFeaturesStatus status;
    private GitLabProjectWorkItemsUpdateWorkItemFeaturesAgentPlan agentPlan;
    private List<GitLabProjectWorkItemsUpdateWorkItemFeaturesCustomField> customFields;

    private GitLabProjectWorkItemsUpdateWorkItemFeaturesBuilder() {}

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesBuilder builder() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesBuilder();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesBuilder builder(final GitLabProjectWorkItemsUpdateWorkItemFeatures from) {
        return new GitLabProjectWorkItemsUpdateWorkItemFeaturesBuilder()
                .description(from.description())
                .assignees(from.assignees())
                .labels(from.labels())
                .milestone(from.milestone())
                .hierarchy(from.hierarchy())
                .startAndDueDate(from.startAndDueDate())
                .crmContacts(from.crmContacts())
                .notes(from.notes())
                .notifications(from.notifications())
                .currentUserTodos(from.currentUserTodos())
                .awardEmoji(from.awardEmoji())
                .timeTracking(from.timeTracking())
                .color(from.color())
                .healthStatus(from.healthStatus())
                .iteration(from.iteration())
                .weight(from.weight())
                .progress(from.progress())
                .verificationStatus(from.verificationStatus())
                .status(from.status())
                .agentPlan(from.agentPlan())
                .customFields(from.customFields());
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesBuilder description(final GitLabProjectWorkItemsUpdateWorkItemFeaturesDescription description) {
        this.description = description;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesBuilder assignees(final GitLabProjectWorkItemsUpdateWorkItemFeaturesAssignees assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesBuilder labels(final GitLabProjectWorkItemsUpdateWorkItemFeaturesLabels labels) {
        this.labels = labels;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesBuilder milestone(final GitLabProjectWorkItemsUpdateWorkItemFeaturesMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesBuilder hierarchy(final GitLabProjectWorkItemsUpdateWorkItemFeaturesHierarchy hierarchy) {
        this.hierarchy = hierarchy;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesBuilder startAndDueDate(final GitLabProjectWorkItemsUpdateWorkItemFeaturesStartAndDueDate startAndDueDate) {
        this.startAndDueDate = startAndDueDate;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesBuilder crmContacts(final GitLabProjectWorkItemsUpdateWorkItemFeaturesCrmContacts crmContacts) {
        this.crmContacts = crmContacts;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesBuilder notes(final GitLabProjectWorkItemsUpdateWorkItemFeaturesNotes notes) {
        this.notes = notes;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesBuilder notifications(final GitLabProjectWorkItemsUpdateWorkItemFeaturesNotifications notifications) {
        this.notifications = notifications;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesBuilder currentUserTodos(final GitLabProjectWorkItemsUpdateWorkItemFeaturesCurrentUserTodos currentUserTodos) {
        this.currentUserTodos = currentUserTodos;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesBuilder awardEmoji(final GitLabProjectWorkItemsUpdateWorkItemFeaturesAwardEmoji awardEmoji) {
        this.awardEmoji = awardEmoji;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesBuilder timeTracking(final GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTracking timeTracking) {
        this.timeTracking = timeTracking;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesBuilder color(final GitLabProjectWorkItemsUpdateWorkItemFeaturesColor color) {
        this.color = color;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesBuilder healthStatus(final GitLabProjectWorkItemsUpdateWorkItemFeaturesHealthStatus healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesBuilder iteration(final GitLabProjectWorkItemsUpdateWorkItemFeaturesIteration iteration) {
        this.iteration = iteration;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesBuilder weight(final GitLabProjectWorkItemsUpdateWorkItemFeaturesWeight weight) {
        this.weight = weight;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesBuilder progress(final GitLabProjectWorkItemsUpdateWorkItemFeaturesProgress progress) {
        this.progress = progress;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesBuilder verificationStatus(final GitLabProjectWorkItemsUpdateWorkItemFeaturesVerificationStatus verificationStatus) {
        this.verificationStatus = verificationStatus;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesBuilder status(final GitLabProjectWorkItemsUpdateWorkItemFeaturesStatus status) {
        this.status = status;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesBuilder agentPlan(final GitLabProjectWorkItemsUpdateWorkItemFeaturesAgentPlan agentPlan) {
        this.agentPlan = agentPlan;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeaturesBuilder customFields(final List<GitLabProjectWorkItemsUpdateWorkItemFeaturesCustomField> customFields) {
        this.customFields = customFields;
        return this;
    }

    public GitLabProjectWorkItemsUpdateWorkItemFeatures build() {
        return new GitLabProjectWorkItemsUpdateWorkItemFeatures(description, assignees, labels, milestone, hierarchy, startAndDueDate, crmContacts, notes, notifications, currentUserTodos, awardEmoji, timeTracking, color, healthStatus, iteration, weight, progress, verificationStatus, status, agentPlan, customFields);
    }
}
