package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabApplicationSettingPipelineBuilder {

    private String pipelineLimitPerProjectUserSha;
    private String pipelineLimitPerUser;
    private String pipelineCancelLimitPerUserProject;
    private String pipelineRetryLimitPerUserProject;
    private String pipelineScheduleManagementLimitPerUser;
    private String pipelineTriggerManagementLimitPerUser;
    private String pipelineDeleteLimitPerUserProject;
    private String pipelineExecutionPoliciesPerConfigurationLimit;

    private GitLabApplicationSettingPipelineBuilder() {}

    public static GitLabApplicationSettingPipelineBuilder builder() {
        return new GitLabApplicationSettingPipelineBuilder();
    }

    public static GitLabApplicationSettingPipelineBuilder builder(final GitLabApplicationSettingPipeline from) {
        return new GitLabApplicationSettingPipelineBuilder()
                .pipelineLimitPerProjectUserSha(from.pipelineLimitPerProjectUserSha())
                .pipelineLimitPerUser(from.pipelineLimitPerUser())
                .pipelineCancelLimitPerUserProject(from.pipelineCancelLimitPerUserProject())
                .pipelineRetryLimitPerUserProject(from.pipelineRetryLimitPerUserProject())
                .pipelineScheduleManagementLimitPerUser(from.pipelineScheduleManagementLimitPerUser())
                .pipelineTriggerManagementLimitPerUser(from.pipelineTriggerManagementLimitPerUser())
                .pipelineDeleteLimitPerUserProject(from.pipelineDeleteLimitPerUserProject())
                .pipelineExecutionPoliciesPerConfigurationLimit(from.pipelineExecutionPoliciesPerConfigurationLimit());
    }

    public GitLabApplicationSettingPipelineBuilder pipelineLimitPerProjectUserSha(final String pipelineLimitPerProjectUserSha) {
        this.pipelineLimitPerProjectUserSha = pipelineLimitPerProjectUserSha;
        return this;
    }

    public GitLabApplicationSettingPipelineBuilder pipelineLimitPerUser(final String pipelineLimitPerUser) {
        this.pipelineLimitPerUser = pipelineLimitPerUser;
        return this;
    }

    public GitLabApplicationSettingPipelineBuilder pipelineCancelLimitPerUserProject(final String pipelineCancelLimitPerUserProject) {
        this.pipelineCancelLimitPerUserProject = pipelineCancelLimitPerUserProject;
        return this;
    }

    public GitLabApplicationSettingPipelineBuilder pipelineRetryLimitPerUserProject(final String pipelineRetryLimitPerUserProject) {
        this.pipelineRetryLimitPerUserProject = pipelineRetryLimitPerUserProject;
        return this;
    }

    public GitLabApplicationSettingPipelineBuilder pipelineScheduleManagementLimitPerUser(final String pipelineScheduleManagementLimitPerUser) {
        this.pipelineScheduleManagementLimitPerUser = pipelineScheduleManagementLimitPerUser;
        return this;
    }

    public GitLabApplicationSettingPipelineBuilder pipelineTriggerManagementLimitPerUser(final String pipelineTriggerManagementLimitPerUser) {
        this.pipelineTriggerManagementLimitPerUser = pipelineTriggerManagementLimitPerUser;
        return this;
    }

    public GitLabApplicationSettingPipelineBuilder pipelineDeleteLimitPerUserProject(final String pipelineDeleteLimitPerUserProject) {
        this.pipelineDeleteLimitPerUserProject = pipelineDeleteLimitPerUserProject;
        return this;
    }

    public GitLabApplicationSettingPipelineBuilder pipelineExecutionPoliciesPerConfigurationLimit(final String pipelineExecutionPoliciesPerConfigurationLimit) {
        this.pipelineExecutionPoliciesPerConfigurationLimit = pipelineExecutionPoliciesPerConfigurationLimit;
        return this;
    }

    public GitLabApplicationSettingPipeline build() {
        return new GitLabApplicationSettingPipeline(pipelineLimitPerProjectUserSha, pipelineLimitPerUser, pipelineCancelLimitPerUserProject, pipelineRetryLimitPerUserProject, pipelineScheduleManagementLimitPerUser, pipelineTriggerManagementLimitPerUser, pipelineDeleteLimitPerUserProject, pipelineExecutionPoliciesPerConfigurationLimit);
    }
}
