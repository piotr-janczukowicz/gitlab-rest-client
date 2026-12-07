package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeatures(
        @Nullable GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesDescription description,
        @Nullable GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAssignees assignees,
        @Nullable GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesLabels labels,
        @Nullable GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesMilestone milestone,
        @Nullable GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHierarchy hierarchy,
        @Nullable GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStartAndDueDate startAndDueDate,
        @Nullable GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContacts crmContacts,
        @Nullable GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotes notes,
        @Nullable GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotifications notifications,
        @Nullable GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCurrentUserTodos currentUserTodos,
        @Nullable GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmoji awardEmoji,
        @Nullable GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTracking timeTracking,
        @Nullable GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesColor color,
        @Nullable GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHealthStatus healthStatus,
        @Nullable GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesIteration iteration,
        @Nullable GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesWeight weight,
        @Nullable GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesProgress progress,
        @Nullable GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesVerificationStatus verificationStatus,
        @Nullable GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStatus status,
        @Nullable GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAgentPlan agentPlan,
        @Nullable List<GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField> customFields) {
    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeatures {
        customFields = ListUtils.copy(requireSizeAtMost(customFields, 30, "customFields"));
    }
}
