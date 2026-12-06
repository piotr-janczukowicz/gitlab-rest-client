package io.github.piotr_janczukowicz.gitlab.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;

@Generated
public final class GitLabDeploymentApprovalBuilder {

    private GitLabUserBasic user;
    private String status;
    private Instant createdAt;
    private String comment;

    private GitLabDeploymentApprovalBuilder() {}

    public static GitLabDeploymentApprovalBuilder builder() {
        return new GitLabDeploymentApprovalBuilder();
    }

    public static GitLabDeploymentApprovalBuilder builder(final GitLabDeploymentApproval from) {
        return new GitLabDeploymentApprovalBuilder()
                .user(from.user())
                .status(from.status())
                .createdAt(from.createdAt())
                .comment(from.comment());
    }

    public GitLabDeploymentApprovalBuilder user(final GitLabUserBasic user) {
        this.user = user;
        return this;
    }

    public GitLabDeploymentApprovalBuilder status(final String status) {
        this.status = status;
        return this;
    }

    public GitLabDeploymentApprovalBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabDeploymentApprovalBuilder comment(final String comment) {
        this.comment = comment;
        return this;
    }

    public GitLabDeploymentApproval build() {
        return new GitLabDeploymentApproval(user, status, createdAt, comment);
    }
}
