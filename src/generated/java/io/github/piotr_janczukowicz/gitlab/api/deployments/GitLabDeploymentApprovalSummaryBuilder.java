package io.github.piotr_janczukowicz.gitlab.api.deployments;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabDeploymentApprovalSummaryBuilder {

    private List<GitLabProtectedEnvironmentsApprovalRuleForSummary> rules;

    private GitLabDeploymentApprovalSummaryBuilder() {}

    public static GitLabDeploymentApprovalSummaryBuilder builder() {
        return new GitLabDeploymentApprovalSummaryBuilder();
    }

    public static GitLabDeploymentApprovalSummaryBuilder builder(final GitLabDeploymentApprovalSummary from) {
        return new GitLabDeploymentApprovalSummaryBuilder()
                .rules(from.rules());
    }

    public GitLabDeploymentApprovalSummaryBuilder rules(final List<GitLabProtectedEnvironmentsApprovalRuleForSummary> rules) {
        this.rules = rules;
        return this;
    }

    public GitLabDeploymentApprovalSummary build() {
        return new GitLabDeploymentApprovalSummary(rules);
    }
}
