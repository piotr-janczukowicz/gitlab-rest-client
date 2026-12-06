package io.github.piotr_janczukowicz.gitlab.api.googlecloudintegration;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilterBuilder {

    private String googleCloudProjectId;

    private GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilterBuilder() {}

    public static GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilterBuilder builder() {
        return new GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilterBuilder();
    }

    public static GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilterBuilder builder(final GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilter from) {
        return new GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilterBuilder()
                .googleCloudProjectId(from.googleCloudProjectId());
    }

    public GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilterBuilder googleCloudProjectId(final String googleCloudProjectId) {
        this.googleCloudProjectId = googleCloudProjectId;
        return this;
    }

    public GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilter build() {
        return new GitLabProjectGoogleCloudIntegrationGetRunnerDeploymentProjectShFilter(googleCloudProjectId);
    }
}
