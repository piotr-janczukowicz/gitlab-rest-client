package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupWorkItemsUpdateWorkItemFeaturesBuilder {

    private GitLabGroupWorkItemsUpdateWorkItemFeaturesDescription description;
    private GitLabGroupWorkItemsUpdateWorkItemFeaturesAssignees assignees;
    private GitLabGroupWorkItemsUpdateWorkItemFeaturesLabels labels;
    private GitLabGroupWorkItemsUpdateWorkItemFeaturesMilestone milestone;
    private GitLabGroupWorkItemsUpdateWorkItemFeaturesHierarchy hierarchy;
    private GitLabGroupWorkItemsUpdateWorkItemFeaturesStartAndDueDate startAndDueDate;
    private GitLabGroupWorkItemsUpdateWorkItemFeaturesCrmContacts crmContacts;
    private GitLabGroupWorkItemsUpdateWorkItemFeaturesNotes notes;
    private GitLabGroupWorkItemsUpdateWorkItemFeaturesNotifications notifications;
    private GitLabGroupWorkItemsUpdateWorkItemFeaturesCurrentUserTodos currentUserTodos;
    private GitLabGroupWorkItemsUpdateWorkItemFeaturesAwardEmoji awardEmoji;
    private GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTracking timeTracking;
    private GitLabGroupWorkItemsUpdateWorkItemFeaturesColor color;
    private GitLabGroupWorkItemsUpdateWorkItemFeaturesHealthStatus healthStatus;
    private GitLabGroupWorkItemsUpdateWorkItemFeaturesIteration iteration;
    private GitLabGroupWorkItemsUpdateWorkItemFeaturesWeight weight;
    private GitLabGroupWorkItemsUpdateWorkItemFeaturesProgress progress;
    private GitLabGroupWorkItemsUpdateWorkItemFeaturesVerificationStatus verificationStatus;
    private GitLabGroupWorkItemsUpdateWorkItemFeaturesStatus status;
    private GitLabGroupWorkItemsUpdateWorkItemFeaturesAgentPlan agentPlan;
    private List<GitLabGroupWorkItemsUpdateWorkItemFeaturesCustomField> customFields;

    private GitLabGroupWorkItemsUpdateWorkItemFeaturesBuilder() {}

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesBuilder builder() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesBuilder();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesBuilder builder(final GitLabGroupWorkItemsUpdateWorkItemFeatures from) {
        return new GitLabGroupWorkItemsUpdateWorkItemFeaturesBuilder()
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

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesBuilder description(final GitLabGroupWorkItemsUpdateWorkItemFeaturesDescription description) {
        this.description = description;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesBuilder assignees(final GitLabGroupWorkItemsUpdateWorkItemFeaturesAssignees assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesBuilder labels(final GitLabGroupWorkItemsUpdateWorkItemFeaturesLabels labels) {
        this.labels = labels;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesBuilder milestone(final GitLabGroupWorkItemsUpdateWorkItemFeaturesMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesBuilder hierarchy(final GitLabGroupWorkItemsUpdateWorkItemFeaturesHierarchy hierarchy) {
        this.hierarchy = hierarchy;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesBuilder startAndDueDate(final GitLabGroupWorkItemsUpdateWorkItemFeaturesStartAndDueDate startAndDueDate) {
        this.startAndDueDate = startAndDueDate;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesBuilder crmContacts(final GitLabGroupWorkItemsUpdateWorkItemFeaturesCrmContacts crmContacts) {
        this.crmContacts = crmContacts;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesBuilder notes(final GitLabGroupWorkItemsUpdateWorkItemFeaturesNotes notes) {
        this.notes = notes;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesBuilder notifications(final GitLabGroupWorkItemsUpdateWorkItemFeaturesNotifications notifications) {
        this.notifications = notifications;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesBuilder currentUserTodos(final GitLabGroupWorkItemsUpdateWorkItemFeaturesCurrentUserTodos currentUserTodos) {
        this.currentUserTodos = currentUserTodos;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesBuilder awardEmoji(final GitLabGroupWorkItemsUpdateWorkItemFeaturesAwardEmoji awardEmoji) {
        this.awardEmoji = awardEmoji;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesBuilder timeTracking(final GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTracking timeTracking) {
        this.timeTracking = timeTracking;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesBuilder color(final GitLabGroupWorkItemsUpdateWorkItemFeaturesColor color) {
        this.color = color;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesBuilder healthStatus(final GitLabGroupWorkItemsUpdateWorkItemFeaturesHealthStatus healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesBuilder iteration(final GitLabGroupWorkItemsUpdateWorkItemFeaturesIteration iteration) {
        this.iteration = iteration;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesBuilder weight(final GitLabGroupWorkItemsUpdateWorkItemFeaturesWeight weight) {
        this.weight = weight;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesBuilder progress(final GitLabGroupWorkItemsUpdateWorkItemFeaturesProgress progress) {
        this.progress = progress;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesBuilder verificationStatus(final GitLabGroupWorkItemsUpdateWorkItemFeaturesVerificationStatus verificationStatus) {
        this.verificationStatus = verificationStatus;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesBuilder status(final GitLabGroupWorkItemsUpdateWorkItemFeaturesStatus status) {
        this.status = status;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesBuilder agentPlan(final GitLabGroupWorkItemsUpdateWorkItemFeaturesAgentPlan agentPlan) {
        this.agentPlan = agentPlan;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeaturesBuilder customFields(final List<GitLabGroupWorkItemsUpdateWorkItemFeaturesCustomField> customFields) {
        this.customFields = customFields;
        return this;
    }

    public GitLabGroupWorkItemsUpdateWorkItemFeatures build() {
        return new GitLabGroupWorkItemsUpdateWorkItemFeatures(description, assignees, labels, milestone, hierarchy, startAndDueDate, crmContacts, notes, notifications, currentUserTodos, awardEmoji, timeTracking, color, healthStatus, iteration, weight, progress, verificationStatus, status, agentPlan, customFields);
    }
}
