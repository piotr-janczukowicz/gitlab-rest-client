package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceWorkItemsCreateNamespacesWorkItemFeatures(
        @Nullable GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesDescription description,
        @Nullable GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAssignees assignees,
        @Nullable GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLabels labels,
        @Nullable GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesMilestone milestone,
        @Nullable GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHierarchy hierarchy,
        @Nullable GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStartAndDueDate startAndDueDate,
        @Nullable GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItems linkedItems,
        @Nullable GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCrmContacts crmContacts,
        @Nullable GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesColor color,
        @Nullable GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHealthStatus healthStatus,
        @Nullable GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesIteration iteration,
        @Nullable GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesWeight weight,
        @Nullable GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStatus status,
        @Nullable GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAgentPlan agentPlan,
        @Nullable List<GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCustomField> customFields) {
    public GitLabInstanceWorkItemsCreateNamespacesWorkItemFeatures {
        customFields = ListUtils.copy(customFields);
    }
}
