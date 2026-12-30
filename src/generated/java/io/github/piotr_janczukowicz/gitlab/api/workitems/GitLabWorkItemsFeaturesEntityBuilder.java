package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMilestone;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.util.List;

@Generated
public final class GitLabWorkItemsFeaturesEntityBuilder {

    private GitLabWorkItemsFeaturesDescription description;
    private List<GitLabUserBasic> assignees;
    private GitLabWorkItemsFeaturesLabels labels;
    private GitLabMilestone milestone;
    private GitLabWorkItemsFeaturesStartAndDueDate startAndDueDate;
    private GitLabWorkItemsFeaturesDesigns designs;
    private GitLabWorkItemsFeaturesTimeTracking timeTracking;
    private GitLabWorkItemsFeaturesErrorTracking errorTracking;
    private GitLabWorkItemsFeaturesHierarchy hierarchy;
    private GitLabWorkItemsFeaturesAwardEmoji awardEmoji;
    private GitLabWorkItemsFeaturesDevelopment development;
    private GitLabWorkItemsFeaturesNotifications notifications;
    private GitLabWorkItemsFeaturesColor color;
    private GitLabWorkItemsFeaturesProgress progress;
    private GitLabWorkItemsFeaturesIteration iteration;
    private GitLabWorkItemsFeaturesHealthStatus healthStatus;
    private GitLabWorkItemsFeaturesWeight weight;
    private GitLabWorkItemsFeaturesRequirementLegacy requirementLegacy;
    private GitLabWorkItemsFeaturesStatus status;
    private GitLabWorkItemsFeaturesVerificationStatus verificationStatus;
    private GitLabWorkItemsFeaturesLinkedItems linkedItems;
    private GitLabWorkItemsFeaturesAgentPresence agentPresence;
    private GitLabWorkItemsFeaturesAgentPlan agentPlan;
    private GitLabWorkItemsFeaturesCustomFields customFields;

    private GitLabWorkItemsFeaturesEntityBuilder() {}

    public static GitLabWorkItemsFeaturesEntityBuilder builder() {
        return new GitLabWorkItemsFeaturesEntityBuilder();
    }

    public static GitLabWorkItemsFeaturesEntityBuilder builder(final GitLabWorkItemsFeaturesEntity from) {
        return new GitLabWorkItemsFeaturesEntityBuilder()
                .description(from.description())
                .assignees(from.assignees())
                .labels(from.labels())
                .milestone(from.milestone())
                .startAndDueDate(from.startAndDueDate())
                .designs(from.designs())
                .timeTracking(from.timeTracking())
                .errorTracking(from.errorTracking())
                .hierarchy(from.hierarchy())
                .awardEmoji(from.awardEmoji())
                .development(from.development())
                .notifications(from.notifications())
                .color(from.color())
                .progress(from.progress())
                .iteration(from.iteration())
                .healthStatus(from.healthStatus())
                .weight(from.weight())
                .requirementLegacy(from.requirementLegacy())
                .status(from.status())
                .verificationStatus(from.verificationStatus())
                .linkedItems(from.linkedItems())
                .agentPresence(from.agentPresence())
                .agentPlan(from.agentPlan())
                .customFields(from.customFields());
    }

    public GitLabWorkItemsFeaturesEntityBuilder description(final GitLabWorkItemsFeaturesDescription description) {
        this.description = description;
        return this;
    }

    public GitLabWorkItemsFeaturesEntityBuilder assignees(final List<GitLabUserBasic> assignees) {
        this.assignees = assignees;
        return this;
    }

    public GitLabWorkItemsFeaturesEntityBuilder labels(final GitLabWorkItemsFeaturesLabels labels) {
        this.labels = labels;
        return this;
    }

    public GitLabWorkItemsFeaturesEntityBuilder milestone(final GitLabMilestone milestone) {
        this.milestone = milestone;
        return this;
    }

    public GitLabWorkItemsFeaturesEntityBuilder startAndDueDate(final GitLabWorkItemsFeaturesStartAndDueDate startAndDueDate) {
        this.startAndDueDate = startAndDueDate;
        return this;
    }

    public GitLabWorkItemsFeaturesEntityBuilder designs(final GitLabWorkItemsFeaturesDesigns designs) {
        this.designs = designs;
        return this;
    }

    public GitLabWorkItemsFeaturesEntityBuilder timeTracking(final GitLabWorkItemsFeaturesTimeTracking timeTracking) {
        this.timeTracking = timeTracking;
        return this;
    }

    public GitLabWorkItemsFeaturesEntityBuilder errorTracking(final GitLabWorkItemsFeaturesErrorTracking errorTracking) {
        this.errorTracking = errorTracking;
        return this;
    }

    public GitLabWorkItemsFeaturesEntityBuilder hierarchy(final GitLabWorkItemsFeaturesHierarchy hierarchy) {
        this.hierarchy = hierarchy;
        return this;
    }

    public GitLabWorkItemsFeaturesEntityBuilder awardEmoji(final GitLabWorkItemsFeaturesAwardEmoji awardEmoji) {
        this.awardEmoji = awardEmoji;
        return this;
    }

    public GitLabWorkItemsFeaturesEntityBuilder development(final GitLabWorkItemsFeaturesDevelopment development) {
        this.development = development;
        return this;
    }

    public GitLabWorkItemsFeaturesEntityBuilder notifications(final GitLabWorkItemsFeaturesNotifications notifications) {
        this.notifications = notifications;
        return this;
    }

    public GitLabWorkItemsFeaturesEntityBuilder color(final GitLabWorkItemsFeaturesColor color) {
        this.color = color;
        return this;
    }

    public GitLabWorkItemsFeaturesEntityBuilder progress(final GitLabWorkItemsFeaturesProgress progress) {
        this.progress = progress;
        return this;
    }

    public GitLabWorkItemsFeaturesEntityBuilder iteration(final GitLabWorkItemsFeaturesIteration iteration) {
        this.iteration = iteration;
        return this;
    }

    public GitLabWorkItemsFeaturesEntityBuilder healthStatus(final GitLabWorkItemsFeaturesHealthStatus healthStatus) {
        this.healthStatus = healthStatus;
        return this;
    }

    public GitLabWorkItemsFeaturesEntityBuilder weight(final GitLabWorkItemsFeaturesWeight weight) {
        this.weight = weight;
        return this;
    }

    public GitLabWorkItemsFeaturesEntityBuilder requirementLegacy(final GitLabWorkItemsFeaturesRequirementLegacy requirementLegacy) {
        this.requirementLegacy = requirementLegacy;
        return this;
    }

    public GitLabWorkItemsFeaturesEntityBuilder status(final GitLabWorkItemsFeaturesStatus status) {
        this.status = status;
        return this;
    }

    public GitLabWorkItemsFeaturesEntityBuilder verificationStatus(final GitLabWorkItemsFeaturesVerificationStatus verificationStatus) {
        this.verificationStatus = verificationStatus;
        return this;
    }

    public GitLabWorkItemsFeaturesEntityBuilder linkedItems(final GitLabWorkItemsFeaturesLinkedItems linkedItems) {
        this.linkedItems = linkedItems;
        return this;
    }

    public GitLabWorkItemsFeaturesEntityBuilder agentPresence(final GitLabWorkItemsFeaturesAgentPresence agentPresence) {
        this.agentPresence = agentPresence;
        return this;
    }

    public GitLabWorkItemsFeaturesEntityBuilder agentPlan(final GitLabWorkItemsFeaturesAgentPlan agentPlan) {
        this.agentPlan = agentPlan;
        return this;
    }

    public GitLabWorkItemsFeaturesEntityBuilder customFields(final GitLabWorkItemsFeaturesCustomFields customFields) {
        this.customFields = customFields;
        return this;
    }

    public GitLabWorkItemsFeaturesEntity build() {
        return new GitLabWorkItemsFeaturesEntity(description, assignees, labels, milestone, startAndDueDate, designs, timeTracking, errorTracking, hierarchy, awardEmoji, development, notifications, color, progress, iteration, healthStatus, weight, requirementLegacy, status, verificationStatus, linkedItems, agentPresence, agentPlan, customFields);
    }
}
