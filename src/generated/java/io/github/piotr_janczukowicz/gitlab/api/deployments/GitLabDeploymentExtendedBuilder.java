package io.github.piotr_janczukowicz.gitlab.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiJob;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabDeploymentStatus;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabEnvironmentBasic;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabUserBasic;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabDeploymentExtendedBuilder {

    private Long id;
    private Long iid;
    private String ref;
    private String sha;
    private Instant createdAt;
    private Instant updatedAt;
    private GitLabUserBasic user;
    private GitLabEnvironmentBasic environment;
    private GitLabCiJob deployable;
    private GitLabDeploymentStatus status;
    private Integer pendingApprovalCount;
    private List<GitLabDeploymentApproval> approvals;
    private GitLabDeploymentApprovalSummary approvalSummary;

    private GitLabDeploymentExtendedBuilder() {}

    public static GitLabDeploymentExtendedBuilder builder() {
        return new GitLabDeploymentExtendedBuilder();
    }

    public static GitLabDeploymentExtendedBuilder builder(final GitLabDeploymentExtended from) {
        return new GitLabDeploymentExtendedBuilder()
                .id(from.id())
                .iid(from.iid())
                .ref(from.ref())
                .sha(from.sha())
                .createdAt(from.createdAt())
                .updatedAt(from.updatedAt())
                .user(from.user())
                .environment(from.environment())
                .deployable(from.deployable())
                .status(from.status())
                .pendingApprovalCount(from.pendingApprovalCount())
                .approvals(from.approvals())
                .approvalSummary(from.approvalSummary());
    }

    public GitLabDeploymentExtendedBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabDeploymentExtendedBuilder iid(final Long iid) {
        this.iid = iid;
        return this;
    }

    public GitLabDeploymentExtendedBuilder ref(final String ref) {
        this.ref = ref;
        return this;
    }

    public GitLabDeploymentExtendedBuilder sha(final String sha) {
        this.sha = sha;
        return this;
    }

    public GitLabDeploymentExtendedBuilder createdAt(final Instant createdAt) {
        this.createdAt = createdAt;
        return this;
    }

    public GitLabDeploymentExtendedBuilder updatedAt(final Instant updatedAt) {
        this.updatedAt = updatedAt;
        return this;
    }

    public GitLabDeploymentExtendedBuilder user(final GitLabUserBasic user) {
        this.user = user;
        return this;
    }

    public GitLabDeploymentExtendedBuilder environment(final GitLabEnvironmentBasic environment) {
        this.environment = environment;
        return this;
    }

    public GitLabDeploymentExtendedBuilder deployable(final GitLabCiJob deployable) {
        this.deployable = deployable;
        return this;
    }

    public GitLabDeploymentExtendedBuilder status(final GitLabDeploymentStatus status) {
        this.status = status;
        return this;
    }

    public GitLabDeploymentExtendedBuilder pendingApprovalCount(final Integer pendingApprovalCount) {
        this.pendingApprovalCount = pendingApprovalCount;
        return this;
    }

    public GitLabDeploymentExtendedBuilder approvals(final List<GitLabDeploymentApproval> approvals) {
        this.approvals = approvals;
        return this;
    }

    public GitLabDeploymentExtendedBuilder approvalSummary(final GitLabDeploymentApprovalSummary approvalSummary) {
        this.approvalSummary = approvalSummary;
        return this;
    }

    public GitLabDeploymentExtended build() {
        return new GitLabDeploymentExtended(id, iid, ref, sha, createdAt, updatedAt, user, environment, deployable, status, pendingApprovalCount, approvals, approvalSummary);
    }
}
