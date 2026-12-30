package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabSettingsUpdatePipeline(
        @Nullable Integer pipelineLimitPerProjectUserSha,
        @Nullable Integer pipelineLimitPerUser,
        @Nullable Integer pipelineCancelLimitPerUserProject,
        @Nullable Integer pipelineRetryLimitPerUserProject,
        @Nullable Integer pipelineScheduleManagementLimitPerUser,
        @Nullable Integer pipelineTriggerManagementLimitPerUser,
        @Nullable Integer pipelineDeleteLimitPerUserProject,
        @Nullable Integer pipelineExecutionPoliciesPerConfigurationLimit) {}
