package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectWorkItemsUpdateWorkItemFeatures(
        @Nullable GitLabProjectWorkItemsUpdateWorkItemFeaturesDescription description,
        @Nullable GitLabProjectWorkItemsUpdateWorkItemFeaturesAssignees assignees,
        @Nullable GitLabProjectWorkItemsUpdateWorkItemFeaturesLabels labels,
        @Nullable GitLabProjectWorkItemsUpdateWorkItemFeaturesMilestone milestone,
        @Nullable GitLabProjectWorkItemsUpdateWorkItemFeaturesHierarchy hierarchy,
        @Nullable GitLabProjectWorkItemsUpdateWorkItemFeaturesStartAndDueDate startAndDueDate,
        @Nullable GitLabProjectWorkItemsUpdateWorkItemFeaturesCrmContacts crmContacts,
        @Nullable GitLabProjectWorkItemsUpdateWorkItemFeaturesNotes notes,
        @Nullable GitLabProjectWorkItemsUpdateWorkItemFeaturesNotifications notifications,
        @Nullable GitLabProjectWorkItemsUpdateWorkItemFeaturesCurrentUserTodos currentUserTodos,
        @Nullable GitLabProjectWorkItemsUpdateWorkItemFeaturesAwardEmoji awardEmoji,
        @Nullable GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTracking timeTracking,
        @Nullable GitLabProjectWorkItemsUpdateWorkItemFeaturesColor color,
        @Nullable GitLabProjectWorkItemsUpdateWorkItemFeaturesHealthStatus healthStatus,
        @Nullable GitLabProjectWorkItemsUpdateWorkItemFeaturesIteration iteration,
        @Nullable GitLabProjectWorkItemsUpdateWorkItemFeaturesWeight weight,
        @Nullable GitLabProjectWorkItemsUpdateWorkItemFeaturesProgress progress,
        @Nullable GitLabProjectWorkItemsUpdateWorkItemFeaturesVerificationStatus verificationStatus,
        @Nullable GitLabProjectWorkItemsUpdateWorkItemFeaturesStatus status,
        @Nullable GitLabProjectWorkItemsUpdateWorkItemFeaturesAgentPlan agentPlan,
        @Nullable List<GitLabProjectWorkItemsUpdateWorkItemFeaturesCustomField> customFields) {
    public GitLabProjectWorkItemsUpdateWorkItemFeatures {
        customFields = ListUtils.copy(requireSizeAtMost(customFields, 30, "customFields"));
    }
}
