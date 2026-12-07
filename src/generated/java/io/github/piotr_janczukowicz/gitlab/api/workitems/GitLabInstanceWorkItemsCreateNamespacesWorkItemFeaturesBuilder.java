package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesBuilder {

    private GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesDescription description;
    private GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAssignees assignees;
    private GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLabels labels;
    private GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesMilestone milestone;
    private GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHierarchy hierarchy;
    private GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStartAndDueDate startAndDueDate;
    private GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItems linkedItems;
    private GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCrmContacts crmContacts;
    private GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesColor color;
    private GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHealthStatus healthStatus;
    private GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesIteration iteration;
    private GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesWeight weight;
    private GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStatus status;
    private GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAgentPlan agentPlan;
    private List<GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCustomField> customFields;

    private GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesBuilder() {}

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesBuilder builder() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesBuilder();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesBuilder builder(final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeatures from) {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesBuilder()
                .description(from.description())
                .assignees(from.assignees())
                .labels(from.labels())
                .milestone(from.milestone())
                .hierarchy(from.hierarchy())
                .startAndDueDate(from.startAndDueDate())
                .linkedItems(from.linkedItems())
                .crmContacts(from.crmContacts())
                .color(from.color())
                .healthStatus(from.healthStatus())
                .iteration(from.iteration())
                .weight(from.weight())
                .status(from.status())
                .agentPlan(from.agentPlan())
                .customFields(from.customFields());
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesBuilder description(final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesDescription description) {
        this.description = description;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesBuilder assignees(final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAssignees assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesBuilder labels(final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLabels labels) {
        this.labels = labels;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesBuilder milestone(final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesBuilder hierarchy(final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHierarchy hierarchy) {
        this.hierarchy = hierarchy;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesBuilder startAndDueDate(final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStartAndDueDate startAndDueDate) {
        this.startAndDueDate = startAndDueDate;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesBuilder linkedItems(final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItems linkedItems) {
        this.linkedItems = linkedItems;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesBuilder crmContacts(final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCrmContacts crmContacts) {
        this.crmContacts = crmContacts;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesBuilder color(final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesColor color) {
        this.color = color;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesBuilder healthStatus(final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHealthStatus healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesBuilder iteration(final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesIteration iteration) {
        this.iteration = iteration;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesBuilder weight(final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesWeight weight) {
        this.weight = weight;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesBuilder status(final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStatus status) {
        this.status = status;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesBuilder agentPlan(final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAgentPlan agentPlan) {
        this.agentPlan = agentPlan;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesBuilder customFields(final List<GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCustomField> customFields) {
        this.customFields = customFields;
        return this;
    }

    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeatures build() {
        return new GitLabInstanceWorkItemsCreateNamespacesWorkItemFeatures(description, assignees, labels, milestone, hierarchy, startAndDueDate, linkedItems, crmContacts, color, healthStatus, iteration, weight, status, agentPlan, customFields);
    }
}
