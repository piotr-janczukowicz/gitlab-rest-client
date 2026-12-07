package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabGroupWorkItemsUpdateWorkItemFeatures(
        @Nullable GitLabGroupWorkItemsUpdateWorkItemFeaturesDescription description,
        @Nullable GitLabGroupWorkItemsUpdateWorkItemFeaturesAssignees assignees,
        @Nullable GitLabGroupWorkItemsUpdateWorkItemFeaturesLabels labels,
        @Nullable GitLabGroupWorkItemsUpdateWorkItemFeaturesMilestone milestone,
        @Nullable GitLabGroupWorkItemsUpdateWorkItemFeaturesHierarchy hierarchy,
        @Nullable GitLabGroupWorkItemsUpdateWorkItemFeaturesStartAndDueDate startAndDueDate,
        @Nullable GitLabGroupWorkItemsUpdateWorkItemFeaturesCrmContacts crmContacts,
        @Nullable GitLabGroupWorkItemsUpdateWorkItemFeaturesNotes notes,
        @Nullable GitLabGroupWorkItemsUpdateWorkItemFeaturesNotifications notifications,
        @Nullable GitLabGroupWorkItemsUpdateWorkItemFeaturesCurrentUserTodos currentUserTodos,
        @Nullable GitLabGroupWorkItemsUpdateWorkItemFeaturesAwardEmoji awardEmoji,
        @Nullable GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTracking timeTracking,
        @Nullable GitLabGroupWorkItemsUpdateWorkItemFeaturesColor color,
        @Nullable GitLabGroupWorkItemsUpdateWorkItemFeaturesHealthStatus healthStatus,
        @Nullable GitLabGroupWorkItemsUpdateWorkItemFeaturesIteration iteration,
        @Nullable GitLabGroupWorkItemsUpdateWorkItemFeaturesWeight weight,
        @Nullable GitLabGroupWorkItemsUpdateWorkItemFeaturesProgress progress,
        @Nullable GitLabGroupWorkItemsUpdateWorkItemFeaturesVerificationStatus verificationStatus,
        @Nullable GitLabGroupWorkItemsUpdateWorkItemFeaturesStatus status,
        @Nullable GitLabGroupWorkItemsUpdateWorkItemFeaturesAgentPlan agentPlan,
        @Nullable List<GitLabGroupWorkItemsUpdateWorkItemFeaturesCustomField> customFields) {
    public GitLabGroupWorkItemsUpdateWorkItemFeatures {
        customFields = ListUtils.copy(requireSizeAtMost(customFields, 30, "customFields"));
    }
}
