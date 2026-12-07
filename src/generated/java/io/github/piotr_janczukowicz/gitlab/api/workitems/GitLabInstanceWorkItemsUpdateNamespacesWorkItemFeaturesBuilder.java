package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesBuilder {

    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesDescription description;
    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAssignees assignees;
    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesLabels labels;
    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesMilestone milestone;
    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHierarchy hierarchy;
    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStartAndDueDate startAndDueDate;
    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContacts crmContacts;
    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotes notes;
    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotifications notifications;
    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCurrentUserTodos currentUserTodos;
    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmoji awardEmoji;
    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTracking timeTracking;
    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesColor color;
    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHealthStatus healthStatus;
    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesIteration iteration;
    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesWeight weight;
    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesProgress progress;
    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesVerificationStatus verificationStatus;
    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStatus status;
    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAgentPlan agentPlan;
    private List<GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField> customFields;

    private GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesBuilder() {}

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesBuilder builder() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesBuilder();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesBuilder builder(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeatures from) {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesBuilder()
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

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesBuilder description(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesDescription description) {
        this.description = description;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesBuilder assignees(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAssignees assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesBuilder labels(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesLabels labels) {
        this.labels = labels;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesBuilder milestone(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesBuilder hierarchy(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHierarchy hierarchy) {
        this.hierarchy = hierarchy;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesBuilder startAndDueDate(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStartAndDueDate startAndDueDate) {
        this.startAndDueDate = startAndDueDate;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesBuilder crmContacts(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContacts crmContacts) {
        this.crmContacts = crmContacts;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesBuilder notes(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotes notes) {
        this.notes = notes;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesBuilder notifications(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotifications notifications) {
        this.notifications = notifications;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesBuilder currentUserTodos(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCurrentUserTodos currentUserTodos) {
        this.currentUserTodos = currentUserTodos;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesBuilder awardEmoji(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmoji awardEmoji) {
        this.awardEmoji = awardEmoji;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesBuilder timeTracking(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTracking timeTracking) {
        this.timeTracking = timeTracking;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesBuilder color(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesColor color) {
        this.color = color;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesBuilder healthStatus(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHealthStatus healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesBuilder iteration(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesIteration iteration) {
        this.iteration = iteration;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesBuilder weight(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesWeight weight) {
        this.weight = weight;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesBuilder progress(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesProgress progress) {
        this.progress = progress;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesBuilder verificationStatus(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesVerificationStatus verificationStatus) {
        this.verificationStatus = verificationStatus;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesBuilder status(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStatus status) {
        this.status = status;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesBuilder agentPlan(final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAgentPlan agentPlan) {
        this.agentPlan = agentPlan;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesBuilder customFields(final List<GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField> customFields) {
        this.customFields = customFields;
        return this;
    }

    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeatures build() {
        return new GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeatures(description, assignees, labels, milestone, hierarchy, startAndDueDate, crmContacts, notes, notifications, currentUserTodos, awardEmoji, timeTracking, color, healthStatus, iteration, weight, progress, verificationStatus, status, agentPlan, customFields);
    }
}
