package io.github.piotr_janczukowicz.gitlab.api.integrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectIntegrationsJiraCloudAppPayloadBuilder {

    private String jiraCloudAppServiceIds;
    private Boolean jiraCloudAppEnableDeploymentGating;
    private String jiraCloudAppDeploymentGatingEnvironments;
    private Boolean useInheritedSettings;

    private GitLabProjectIntegrationsJiraCloudAppPayloadBuilder() {}

    public static GitLabProjectIntegrationsJiraCloudAppPayloadBuilder builder() {
        return new GitLabProjectIntegrationsJiraCloudAppPayloadBuilder();
    }

    public static GitLabProjectIntegrationsJiraCloudAppPayloadBuilder builder(final GitLabProjectIntegrationsJiraCloudAppPayload from) {
        return new GitLabProjectIntegrationsJiraCloudAppPayloadBuilder()
                .jiraCloudAppServiceIds(from.jiraCloudAppServiceIds())
                .jiraCloudAppEnableDeploymentGating(from.jiraCloudAppEnableDeploymentGating())
                .jiraCloudAppDeploymentGatingEnvironments(from.jiraCloudAppDeploymentGatingEnvironments())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabProjectIntegrationsJiraCloudAppPayloadBuilder jiraCloudAppServiceIds(final String jiraCloudAppServiceIds) {
        this.jiraCloudAppServiceIds = jiraCloudAppServiceIds;
        return this;
    }

    public GitLabProjectIntegrationsJiraCloudAppPayloadBuilder jiraCloudAppEnableDeploymentGating(final Boolean jiraCloudAppEnableDeploymentGating) {
        this.jiraCloudAppEnableDeploymentGating = jiraCloudAppEnableDeploymentGating;
        return this;
    }

    public GitLabProjectIntegrationsJiraCloudAppPayloadBuilder jiraCloudAppDeploymentGatingEnvironments(final String jiraCloudAppDeploymentGatingEnvironments) {
        this.jiraCloudAppDeploymentGatingEnvironments = jiraCloudAppDeploymentGatingEnvironments;
        return this;
    }

    public GitLabProjectIntegrationsJiraCloudAppPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabProjectIntegrationsJiraCloudAppPayload build() {
        return new GitLabProjectIntegrationsJiraCloudAppPayload(jiraCloudAppServiceIds, jiraCloudAppEnableDeploymentGating, jiraCloudAppDeploymentGatingEnvironments, useInheritedSettings);
    }
}
