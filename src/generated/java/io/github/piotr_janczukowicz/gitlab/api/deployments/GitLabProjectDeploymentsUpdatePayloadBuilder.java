package io.github.piotr_janczukowicz.gitlab.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectDeploymentsUpdatePayloadBuilder {

    private GitLabDeploymentWriteStatus status;

    private GitLabProjectDeploymentsUpdatePayloadBuilder() {}

    public static GitLabProjectDeploymentsUpdatePayloadBuilder builder() {
        return new GitLabProjectDeploymentsUpdatePayloadBuilder();
    }

    public static GitLabProjectDeploymentsUpdatePayloadBuilder builder(final GitLabProjectDeploymentsUpdatePayload from) {
        return new GitLabProjectDeploymentsUpdatePayloadBuilder()
                .status(from.status());
    }

    public GitLabProjectDeploymentsUpdatePayloadBuilder status(final GitLabDeploymentWriteStatus status) {
        this.status = status;
        return this;
    }

    public GitLabProjectDeploymentsUpdatePayload build() {
        return new GitLabProjectDeploymentsUpdatePayload(status);
    }
}
