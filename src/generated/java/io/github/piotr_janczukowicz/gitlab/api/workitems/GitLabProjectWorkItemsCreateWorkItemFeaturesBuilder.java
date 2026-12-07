package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectWorkItemsCreateWorkItemFeaturesBuilder {

    private GitLabProjectWorkItemsCreateWorkItemFeaturesDescription description;
    private GitLabProjectWorkItemsCreateWorkItemFeaturesAssignees assignees;
    private GitLabProjectWorkItemsCreateWorkItemFeaturesLabels labels;
    private GitLabProjectWorkItemsCreateWorkItemFeaturesMilestone milestone;
    private GitLabProjectWorkItemsCreateWorkItemFeaturesHierarchy hierarchy;
    private GitLabProjectWorkItemsCreateWorkItemFeaturesStartAndDueDate startAndDueDate;
    private GitLabProjectWorkItemsCreateWorkItemFeaturesLinkedItems linkedItems;
    private GitLabProjectWorkItemsCreateWorkItemFeaturesCrmContacts crmContacts;
    private GitLabProjectWorkItemsCreateWorkItemFeaturesColor color;
    private GitLabProjectWorkItemsCreateWorkItemFeaturesHealthStatus healthStatus;
    private GitLabProjectWorkItemsCreateWorkItemFeaturesIteration iteration;
    private GitLabProjectWorkItemsCreateWorkItemFeaturesWeight weight;
    private GitLabProjectWorkItemsCreateWorkItemFeaturesStatus status;
    private GitLabProjectWorkItemsCreateWorkItemFeaturesAgentPlan agentPlan;
    private List<GitLabProjectWorkItemsCreateWorkItemFeaturesCustomField> customFields;

    private GitLabProjectWorkItemsCreateWorkItemFeaturesBuilder() {}

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesBuilder builder() {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesBuilder();
    }

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesBuilder builder(final GitLabProjectWorkItemsCreateWorkItemFeatures from) {
        return new GitLabProjectWorkItemsCreateWorkItemFeaturesBuilder()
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

    public GitLabProjectWorkItemsCreateWorkItemFeaturesBuilder description(final GitLabProjectWorkItemsCreateWorkItemFeaturesDescription description) {
        this.description = description;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesBuilder assignees(final GitLabProjectWorkItemsCreateWorkItemFeaturesAssignees assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesBuilder labels(final GitLabProjectWorkItemsCreateWorkItemFeaturesLabels labels) {
        this.labels = labels;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesBuilder milestone(final GitLabProjectWorkItemsCreateWorkItemFeaturesMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesBuilder hierarchy(final GitLabProjectWorkItemsCreateWorkItemFeaturesHierarchy hierarchy) {
        this.hierarchy = hierarchy;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesBuilder startAndDueDate(final GitLabProjectWorkItemsCreateWorkItemFeaturesStartAndDueDate startAndDueDate) {
        this.startAndDueDate = startAndDueDate;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesBuilder linkedItems(final GitLabProjectWorkItemsCreateWorkItemFeaturesLinkedItems linkedItems) {
        this.linkedItems = linkedItems;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesBuilder crmContacts(final GitLabProjectWorkItemsCreateWorkItemFeaturesCrmContacts crmContacts) {
        this.crmContacts = crmContacts;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesBuilder color(final GitLabProjectWorkItemsCreateWorkItemFeaturesColor color) {
        this.color = color;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesBuilder healthStatus(final GitLabProjectWorkItemsCreateWorkItemFeaturesHealthStatus healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesBuilder iteration(final GitLabProjectWorkItemsCreateWorkItemFeaturesIteration iteration) {
        this.iteration = iteration;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesBuilder weight(final GitLabProjectWorkItemsCreateWorkItemFeaturesWeight weight) {
        this.weight = weight;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesBuilder status(final GitLabProjectWorkItemsCreateWorkItemFeaturesStatus status) {
        this.status = status;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesBuilder agentPlan(final GitLabProjectWorkItemsCreateWorkItemFeaturesAgentPlan agentPlan) {
        this.agentPlan = agentPlan;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeaturesBuilder customFields(final List<GitLabProjectWorkItemsCreateWorkItemFeaturesCustomField> customFields) {
        this.customFields = customFields;
        return this;
    }

    public GitLabProjectWorkItemsCreateWorkItemFeatures build() {
        return new GitLabProjectWorkItemsCreateWorkItemFeatures(description, assignees, labels, milestone, hierarchy, startAndDueDate, linkedItems, crmContacts, color, healthStatus, iteration, weight, status, agentPlan, customFields);
    }
}
