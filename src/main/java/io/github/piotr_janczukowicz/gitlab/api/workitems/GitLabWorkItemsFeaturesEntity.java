package io.github.piotr_janczukowicz.gitlab.api.workitems;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMilestone;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabWorkItemsFeaturesEntity(
        @Nullable GitLabWorkItemsFeaturesDescription description,
        @Nullable List<GitLabUserBasic> assignees,
        @Nullable GitLabWorkItemsFeaturesLabels labels,
        @Nullable GitLabMilestone milestone,
        @Nullable GitLabWorkItemsFeaturesStartAndDueDate startAndDueDate,
        @Nullable GitLabWorkItemsFeaturesDesigns designs,
        @Nullable GitLabWorkItemsFeaturesTimeTracking timeTracking,
        @Nullable GitLabWorkItemsFeaturesErrorTracking errorTracking,
        @Nullable GitLabWorkItemsFeaturesHierarchy hierarchy,
        @Nullable GitLabWorkItemsFeaturesAwardEmoji awardEmoji,
        @Nullable GitLabWorkItemsFeaturesDevelopment development,
        @Nullable GitLabWorkItemsFeaturesNotifications notifications,
        @Nullable GitLabWorkItemsFeaturesColor color,
        @Nullable GitLabWorkItemsFeaturesProgress progress,
        @Nullable GitLabWorkItemsFeaturesIteration iteration,
        @Nullable GitLabWorkItemsFeaturesHealthStatus healthStatus,
        @Nullable GitLabWorkItemsFeaturesWeight weight,
        @Nullable GitLabWorkItemsFeaturesRequirementLegacy requirementLegacy,
        @Nullable GitLabWorkItemsFeaturesStatus status,
        @Nullable GitLabWorkItemsFeaturesVerificationStatus verificationStatus,
        @Nullable GitLabWorkItemsFeaturesLinkedItems linkedItems,
        @Nullable GitLabWorkItemsFeaturesAgentPresence agentPresence,
        @Nullable GitLabWorkItemsFeaturesAgentPlan agentPlan,
        @Nullable GitLabWorkItemsFeaturesCustomFields customFields) {}
