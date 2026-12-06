package io.github.piotr_janczukowicz.gitlab.api.groupintegrations;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupIntegrationsJiraCloudAppPayloadBuilder {

    private String jiraCloudAppServiceIds;
    private Boolean jiraCloudAppEnableDeploymentGating;
    private String jiraCloudAppDeploymentGatingEnvironments;
    private Boolean useInheritedSettings;

    private GitLabGroupIntegrationsJiraCloudAppPayloadBuilder() {}

    public static GitLabGroupIntegrationsJiraCloudAppPayloadBuilder builder() {
        return new GitLabGroupIntegrationsJiraCloudAppPayloadBuilder();
    }

    public static GitLabGroupIntegrationsJiraCloudAppPayloadBuilder builder(final GitLabGroupIntegrationsJiraCloudAppPayload from) {
        return new GitLabGroupIntegrationsJiraCloudAppPayloadBuilder()
                .jiraCloudAppServiceIds(from.jiraCloudAppServiceIds())
                .jiraCloudAppEnableDeploymentGating(from.jiraCloudAppEnableDeploymentGating())
                .jiraCloudAppDeploymentGatingEnvironments(from.jiraCloudAppDeploymentGatingEnvironments())
                .useInheritedSettings(from.useInheritedSettings());
    }

    public GitLabGroupIntegrationsJiraCloudAppPayloadBuilder jiraCloudAppServiceIds(final String jiraCloudAppServiceIds) {
        this.jiraCloudAppServiceIds = jiraCloudAppServiceIds;
        return this;
    }

    public GitLabGroupIntegrationsJiraCloudAppPayloadBuilder jiraCloudAppEnableDeploymentGating(final Boolean jiraCloudAppEnableDeploymentGating) {
        this.jiraCloudAppEnableDeploymentGating = jiraCloudAppEnableDeploymentGating;
        return this;
    }

    public GitLabGroupIntegrationsJiraCloudAppPayloadBuilder jiraCloudAppDeploymentGatingEnvironments(final String jiraCloudAppDeploymentGatingEnvironments) {
        this.jiraCloudAppDeploymentGatingEnvironments = jiraCloudAppDeploymentGatingEnvironments;
        return this;
    }

    public GitLabGroupIntegrationsJiraCloudAppPayloadBuilder useInheritedSettings(final Boolean useInheritedSettings) {
        this.useInheritedSettings = useInheritedSettings;
        return this;
    }

    public GitLabGroupIntegrationsJiraCloudAppPayload build() {
        return new GitLabGroupIntegrationsJiraCloudAppPayload(jiraCloudAppServiceIds, jiraCloudAppEnableDeploymentGating, jiraCloudAppDeploymentGatingEnvironments, useInheritedSettings);
    }
}
