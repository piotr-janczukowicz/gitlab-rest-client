package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsJiraCloudAppServicePayloadBuilder {

    private String jiraCloudAppServiceIds;
    private Boolean jiraCloudAppEnableDeploymentGating;
    private String jiraCloudAppDeploymentGatingEnvironments;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsJiraCloudAppServicePayloadBuilder() {}

    public static GitLabProjectIntegrationsJiraCloudAppServicePayloadBuilder builder() {
        return new GitLabProjectIntegrationsJiraCloudAppServicePayloadBuilder();
    }

    public static GitLabProjectIntegrationsJiraCloudAppServicePayloadBuilder builder(final GitLabProjectIntegrationsJiraCloudAppServicePayload from) {
        return new GitLabProjectIntegrationsJiraCloudAppServicePayloadBuilder()
                .jiraCloudAppServiceIds(from.jiraCloudAppServiceIds())
                .jiraCloudAppEnableDeploymentGating(from.jiraCloudAppEnableDeploymentGating())
                .jiraCloudAppDeploymentGatingEnvironments(from.jiraCloudAppDeploymentGatingEnvironments())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsJiraCloudAppServicePayloadBuilder jiraCloudAppServiceIds(final String jiraCloudAppServiceIds) {
        this.jiraCloudAppServiceIds = jiraCloudAppServiceIds;
        return this;
    }

    public GitLabProjectIntegrationsJiraCloudAppServicePayloadBuilder jiraCloudAppEnableDeploymentGating(final Boolean jiraCloudAppEnableDeploymentGating) {
        this.jiraCloudAppEnableDeploymentGating = jiraCloudAppEnableDeploymentGating;
        return this;
    }

    public GitLabProjectIntegrationsJiraCloudAppServicePayloadBuilder jiraCloudAppDeploymentGatingEnvironments(final String jiraCloudAppDeploymentGatingEnvironments) {
        this.jiraCloudAppDeploymentGatingEnvironments = jiraCloudAppDeploymentGatingEnvironments;
        return this;
    }

    public GitLabProjectIntegrationsJiraCloudAppServicePayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsJiraCloudAppServicePayload build() {
        return new GitLabProjectIntegrationsJiraCloudAppServicePayload(jiraCloudAppServiceIds, jiraCloudAppEnableDeploymentGating, jiraCloudAppDeploymentGatingEnvironments, useInheritedSettings);
    }
}
