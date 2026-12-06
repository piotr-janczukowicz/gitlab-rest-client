package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabMergeRequestApprovalRuleSourceRuleBuilder {

    private Integer approvalsRequired;

    private GitLabMergeRequestApprovalRuleSourceRuleBuilder() {}

    public static GitLabMergeRequestApprovalRuleSourceRuleBuilder builder() {
        return new GitLabMergeRequestApprovalRuleSourceRuleBuilder();
    }

    public static GitLabMergeRequestApprovalRuleSourceRuleBuilder builder(final GitLabMergeRequestApprovalRuleSourceRule from) {
        return new GitLabMergeRequestApprovalRuleSourceRuleBuilder()
                .approvalsRequired(from.approvalsRequired());
    }

    public GitLabMergeRequestApprovalRuleSourceRuleBuilder approvalsRequired(final Integer approvalsRequired) {
        this.approvalsRequired = approvalsRequired;
        return this;
    }

    public GitLabMergeRequestApprovalRuleSourceRule build() {
        return new GitLabMergeRequestApprovalRuleSourceRule(approvalsRequired);
    }
}
