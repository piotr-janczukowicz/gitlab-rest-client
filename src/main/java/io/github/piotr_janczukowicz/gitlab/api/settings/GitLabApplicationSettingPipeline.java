package io.github.piotr_janczukowicz.gitlab.api.settings;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabApplicationSettingPipeline(
        @Nullable String pipelineLimitPerProjectUserSha,
        @Nullable String pipelineLimitPerUser,
        @Nullable String pipelineCancelLimitPerUserProject,
        @Nullable String pipelineRetryLimitPerUserProject,
        @Nullable String pipelineScheduleManagementLimitPerUser,
        @Nullable String pipelineTriggerManagementLimitPerUser,
        @Nullable String pipelineDeleteLimitPerUserProject,
        @Nullable String pipelineExecutionPoliciesPerConfigurationLimit) {}
