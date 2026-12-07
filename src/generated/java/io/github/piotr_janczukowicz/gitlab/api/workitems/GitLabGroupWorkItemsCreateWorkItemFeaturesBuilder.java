package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabGroupWorkItemsCreateWorkItemFeaturesBuilder {

    private GitLabGroupWorkItemsCreateWorkItemFeaturesDescription description;
    private GitLabGroupWorkItemsCreateWorkItemFeaturesAssignees assignees;
    private GitLabGroupWorkItemsCreateWorkItemFeaturesLabels labels;
    private GitLabGroupWorkItemsCreateWorkItemFeaturesMilestone milestone;
    private GitLabGroupWorkItemsCreateWorkItemFeaturesHierarchy hierarchy;
    private GitLabGroupWorkItemsCreateWorkItemFeaturesStartAndDueDate startAndDueDate;
    private GitLabGroupWorkItemsCreateWorkItemFeaturesLinkedItems linkedItems;
    private GitLabGroupWorkItemsCreateWorkItemFeaturesCrmContacts crmContacts;
    private GitLabGroupWorkItemsCreateWorkItemFeaturesColor color;
    private GitLabGroupWorkItemsCreateWorkItemFeaturesHealthStatus healthStatus;
    private GitLabGroupWorkItemsCreateWorkItemFeaturesIteration iteration;
    private GitLabGroupWorkItemsCreateWorkItemFeaturesWeight weight;
    private GitLabGroupWorkItemsCreateWorkItemFeaturesStatus status;
    private GitLabGroupWorkItemsCreateWorkItemFeaturesAgentPlan agentPlan;
    private List<GitLabGroupWorkItemsCreateWorkItemFeaturesCustomField> customFields;

    private GitLabGroupWorkItemsCreateWorkItemFeaturesBuilder() {}

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesBuilder builder() {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesBuilder();
    }

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesBuilder builder(final GitLabGroupWorkItemsCreateWorkItemFeatures from) {
        return new GitLabGroupWorkItemsCreateWorkItemFeaturesBuilder()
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

    public GitLabGroupWorkItemsCreateWorkItemFeaturesBuilder description(final GitLabGroupWorkItemsCreateWorkItemFeaturesDescription description) {
        this.description = description;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesBuilder assignees(final GitLabGroupWorkItemsCreateWorkItemFeaturesAssignees assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesBuilder labels(final GitLabGroupWorkItemsCreateWorkItemFeaturesLabels labels) {
        this.labels = labels;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesBuilder milestone(final GitLabGroupWorkItemsCreateWorkItemFeaturesMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesBuilder hierarchy(final GitLabGroupWorkItemsCreateWorkItemFeaturesHierarchy hierarchy) {
        this.hierarchy = hierarchy;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesBuilder startAndDueDate(final GitLabGroupWorkItemsCreateWorkItemFeaturesStartAndDueDate startAndDueDate) {
        this.startAndDueDate = startAndDueDate;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesBuilder linkedItems(final GitLabGroupWorkItemsCreateWorkItemFeaturesLinkedItems linkedItems) {
        this.linkedItems = linkedItems;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesBuilder crmContacts(final GitLabGroupWorkItemsCreateWorkItemFeaturesCrmContacts crmContacts) {
        this.crmContacts = crmContacts;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesBuilder color(final GitLabGroupWorkItemsCreateWorkItemFeaturesColor color) {
        this.color = color;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesBuilder healthStatus(final GitLabGroupWorkItemsCreateWorkItemFeaturesHealthStatus healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesBuilder iteration(final GitLabGroupWorkItemsCreateWorkItemFeaturesIteration iteration) {
        this.iteration = iteration;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesBuilder weight(final GitLabGroupWorkItemsCreateWorkItemFeaturesWeight weight) {
        this.weight = weight;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesBuilder status(final GitLabGroupWorkItemsCreateWorkItemFeaturesStatus status) {
        this.status = status;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesBuilder agentPlan(final GitLabGroupWorkItemsCreateWorkItemFeaturesAgentPlan agentPlan) {
        this.agentPlan = agentPlan;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeaturesBuilder customFields(final List<GitLabGroupWorkItemsCreateWorkItemFeaturesCustomField> customFields) {
        this.customFields = customFields;
        return this;
    }

    public GitLabGroupWorkItemsCreateWorkItemFeatures build() {
        return new GitLabGroupWorkItemsCreateWorkItemFeatures(description, assignees, labels, milestone, hierarchy, startAndDueDate, linkedItems, crmContacts, color, healthStatus, iteration, weight, status, agentPlan, customFields);
    }
}
