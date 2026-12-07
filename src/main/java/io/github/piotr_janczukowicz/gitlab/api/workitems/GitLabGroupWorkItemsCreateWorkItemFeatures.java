package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupWorkItemsCreateWorkItemFeatures(
        @Nullable GitLabGroupWorkItemsCreateWorkItemFeaturesDescription description,
        @Nullable GitLabGroupWorkItemsCreateWorkItemFeaturesAssignees assignees,
        @Nullable GitLabGroupWorkItemsCreateWorkItemFeaturesLabels labels,
        @Nullable GitLabGroupWorkItemsCreateWorkItemFeaturesMilestone milestone,
        @Nullable GitLabGroupWorkItemsCreateWorkItemFeaturesHierarchy hierarchy,
        @Nullable GitLabGroupWorkItemsCreateWorkItemFeaturesStartAndDueDate startAndDueDate,
        @Nullable GitLabGroupWorkItemsCreateWorkItemFeaturesLinkedItems linkedItems,
        @Nullable GitLabGroupWorkItemsCreateWorkItemFeaturesCrmContacts crmContacts,
        @Nullable GitLabGroupWorkItemsCreateWorkItemFeaturesColor color,
        @Nullable GitLabGroupWorkItemsCreateWorkItemFeaturesHealthStatus healthStatus,
        @Nullable GitLabGroupWorkItemsCreateWorkItemFeaturesIteration iteration,
        @Nullable GitLabGroupWorkItemsCreateWorkItemFeaturesWeight weight,
        @Nullable GitLabGroupWorkItemsCreateWorkItemFeaturesStatus status,
        @Nullable GitLabGroupWorkItemsCreateWorkItemFeaturesAgentPlan agentPlan,
        @Nullable List<GitLabGroupWorkItemsCreateWorkItemFeaturesCustomField> customFields) {
    public GitLabGroupWorkItemsCreateWorkItemFeatures {
        customFields = ListUtils.copy(customFields);
    }
}
