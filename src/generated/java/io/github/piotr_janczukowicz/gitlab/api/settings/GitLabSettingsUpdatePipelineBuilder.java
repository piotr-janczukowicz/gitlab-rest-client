package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabSettingsUpdatePipelineBuilder {

    private Integer pipelineLimitPerProjectUserSha;
    private Integer pipelineLimitPerUser;
    private Integer pipelineCancelLimitPerUserProject;
    private Integer pipelineRetryLimitPerUserProject;
    private Integer pipelineScheduleManagementLimitPerUser;
    private Integer pipelineTriggerManagementLimitPerUser;
    private Integer pipelineDeleteLimitPerUserProject;
    private Integer pipelineExecutionPoliciesPerConfigurationLimit;

    private GitLabSettingsUpdatePipelineBuilder() {}

    public static GitLabSettingsUpdatePipelineBuilder builder() {
        return new GitLabSettingsUpdatePipelineBuilder();
    }

    public static GitLabSettingsUpdatePipelineBuilder builder(final GitLabSettingsUpdatePipeline from) {
        return new GitLabSettingsUpdatePipelineBuilder()
                .pipelineLimitPerProjectUserSha(from.pipelineLimitPerProjectUserSha())
                .pipelineLimitPerUser(from.pipelineLimitPerUser())
                .pipelineCancelLimitPerUserProject(from.pipelineCancelLimitPerUserProject())
                .pipelineRetryLimitPerUserProject(from.pipelineRetryLimitPerUserProject())
                .pipelineScheduleManagementLimitPerUser(from.pipelineScheduleManagementLimitPerUser())
                .pipelineTriggerManagementLimitPerUser(from.pipelineTriggerManagementLimitPerUser())
                .pipelineDeleteLimitPerUserProject(from.pipelineDeleteLimitPerUserProject())
                .pipelineExecutionPoliciesPerConfigurationLimit(from.pipelineExecutionPoliciesPerConfigurationLimit());
    }

    public GitLabSettingsUpdatePipelineBuilder pipelineLimitPerProjectUserSha(final Integer pipelineLimitPerProjectUserSha) {
        this.pipelineLimitPerProjectUserSha = pipelineLimitPerProjectUserSha;
        return this;
    }

    public GitLabSettingsUpdatePipelineBuilder pipelineLimitPerUser(final Integer pipelineLimitPerUser) {
        this.pipelineLimitPerUser = pipelineLimitPerUser;
        return this;
    }

    public GitLabSettingsUpdatePipelineBuilder pipelineCancelLimitPerUserProject(final Integer pipelineCancelLimitPerUserProject) {
        this.pipelineCancelLimitPerUserProject = pipelineCancelLimitPerUserProject;
        return this;
    }

    public GitLabSettingsUpdatePipelineBuilder pipelineRetryLimitPerUserProject(final Integer pipelineRetryLimitPerUserProject) {
        this.pipelineRetryLimitPerUserProject = pipelineRetryLimitPerUserProject;
        return this;
    }

    public GitLabSettingsUpdatePipelineBuilder pipelineScheduleManagementLimitPerUser(final Integer pipelineScheduleManagementLimitPerUser) {
        this.pipelineScheduleManagementLimitPerUser = pipelineScheduleManagementLimitPerUser;
        return this;
    }

    public GitLabSettingsUpdatePipelineBuilder pipelineTriggerManagementLimitPerUser(final Integer pipelineTriggerManagementLimitPerUser) {
        this.pipelineTriggerManagementLimitPerUser = pipelineTriggerManagementLimitPerUser;
        return this;
    }

    public GitLabSettingsUpdatePipelineBuilder pipelineDeleteLimitPerUserProject(final Integer pipelineDeleteLimitPerUserProject) {
        this.pipelineDeleteLimitPerUserProject = pipelineDeleteLimitPerUserProject;
        return this;
    }

    public GitLabSettingsUpdatePipelineBuilder pipelineExecutionPoliciesPerConfigurationLimit(final Integer pipelineExecutionPoliciesPerConfigurationLimit) {
        this.pipelineExecutionPoliciesPerConfigurationLimit = pipelineExecutionPoliciesPerConfigurationLimit;
        return this;
    }

    public GitLabSettingsUpdatePipeline build() {
        return new GitLabSettingsUpdatePipeline(pipelineLimitPerProjectUserSha, pipelineLimitPerUser, pipelineCancelLimitPerUserProject, pipelineRetryLimitPerUserProject, pipelineScheduleManagementLimitPerUser, pipelineTriggerManagementLimitPerUser, pipelineDeleteLimitPerUserProject, pipelineExecutionPoliciesPerConfigurationLimit);
    }
}
