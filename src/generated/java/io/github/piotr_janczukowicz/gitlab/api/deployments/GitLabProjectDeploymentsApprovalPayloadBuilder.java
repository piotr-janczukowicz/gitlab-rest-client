package io.github.piotr_janczukowicz.gitlab.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectDeploymentsApprovalPayloadBuilder {

    private GitLabProjectDeploymentsApprovalStatus status;
    private String comment;
    private String representedAs;

    private GitLabProjectDeploymentsApprovalPayloadBuilder() {}

    public static GitLabProjectDeploymentsApprovalPayloadBuilder builder() {
        return new GitLabProjectDeploymentsApprovalPayloadBuilder();
    }

    public static GitLabProjectDeploymentsApprovalPayloadBuilder builder(final GitLabProjectDeploymentsApprovalPayload from) {
        return new GitLabProjectDeploymentsApprovalPayloadBuilder()
                .status(from.status())
                .comment(from.comment())
                .representedAs(from.representedAs());
    }

    public GitLabProjectDeploymentsApprovalPayloadBuilder status(final GitLabProjectDeploymentsApprovalStatus status) {
        this.status = status;
        return this;
    }

    public GitLabProjectDeploymentsApprovalPayloadBuilder comment(final String comment) {
        this.comment = comment;
        return this;
    }

    public GitLabProjectDeploymentsApprovalPayloadBuilder representedAs(final String representedAs) {
        this.representedAs = representedAs;
        return this;
    }

    public GitLabProjectDeploymentsApprovalPayload build() {
        return new GitLabProjectDeploymentsApprovalPayload(status, comment, representedAs);
    }
}
