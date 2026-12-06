package io.github.piotr_janczukowicz.gitlab.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectDeploymentsCreatePayloadBuilder {

    private String environment;
    private String sha;
    private String ref;
    private boolean tag;
    private GitLabDeploymentWriteStatus status;

    private GitLabProjectDeploymentsCreatePayloadBuilder() {}

    public static GitLabProjectDeploymentsCreatePayloadBuilder builder() {
        return new GitLabProjectDeploymentsCreatePayloadBuilder();
    }

    public static GitLabProjectDeploymentsCreatePayloadBuilder builder(final GitLabProjectDeploymentsCreatePayload from) {
        return new GitLabProjectDeploymentsCreatePayloadBuilder()
                .environment(from.environment())
                .sha(from.sha())
                .ref(from.ref())
                .tag(from.tag())
                .status(from.status());
    }

    public GitLabProjectDeploymentsCreatePayloadBuilder environment(final String environment) {
        this.environment = environment;
        return this;
    }

    public GitLabProjectDeploymentsCreatePayloadBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitLabProjectDeploymentsCreatePayloadBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabProjectDeploymentsCreatePayloadBuilder tag(final boolean tag) {
        this.tag = tag;
        return this;
    }

    public GitLabProjectDeploymentsCreatePayloadBuilder status(final GitLabDeploymentWriteStatus status) {
        this.status = status;
        return this;
    }

    public GitLabProjectDeploymentsCreatePayload build() {
        return new GitLabProjectDeploymentsCreatePayload(environment, sha, ref, tag, status);
    }
}
