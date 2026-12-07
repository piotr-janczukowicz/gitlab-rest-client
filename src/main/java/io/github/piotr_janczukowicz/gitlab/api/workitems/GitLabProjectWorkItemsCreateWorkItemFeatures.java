package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectWorkItemsCreateWorkItemFeatures(
        @Nullable GitLabProjectWorkItemsCreateWorkItemFeaturesDescription description,
        @Nullable GitLabProjectWorkItemsCreateWorkItemFeaturesAssignees assignees,
        @Nullable GitLabProjectWorkItemsCreateWorkItemFeaturesLabels labels,
        @Nullable GitLabProjectWorkItemsCreateWorkItemFeaturesMilestone milestone,
        @Nullable GitLabProjectWorkItemsCreateWorkItemFeaturesHierarchy hierarchy,
        @Nullable GitLabProjectWorkItemsCreateWorkItemFeaturesStartAndDueDate startAndDueDate,
        @Nullable GitLabProjectWorkItemsCreateWorkItemFeaturesLinkedItems linkedItems,
        @Nullable GitLabProjectWorkItemsCreateWorkItemFeaturesCrmContacts crmContacts,
        @Nullable GitLabProjectWorkItemsCreateWorkItemFeaturesColor color,
        @Nullable GitLabProjectWorkItemsCreateWorkItemFeaturesHealthStatus healthStatus,
        @Nullable GitLabProjectWorkItemsCreateWorkItemFeaturesIteration iteration,
        @Nullable GitLabProjectWorkItemsCreateWorkItemFeaturesWeight weight,
        @Nullable GitLabProjectWorkItemsCreateWorkItemFeaturesStatus status,
        @Nullable GitLabProjectWorkItemsCreateWorkItemFeaturesAgentPlan agentPlan,
        @Nullable List<GitLabProjectWorkItemsCreateWorkItemFeaturesCustomField> customFields) {
    public GitLabProjectWorkItemsCreateWorkItemFeatures {
        customFields = ListUtils.copy(customFields);
    }
}
