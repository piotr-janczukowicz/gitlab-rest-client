package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabMergeRequestApprovalStateBuilder {

    private Boolean approvalRulesOverwritten;
    private List<GitLabMergeRequestApprovalStateRule> rules;

    private GitLabMergeRequestApprovalStateBuilder() {}

    public static GitLabMergeRequestApprovalStateBuilder builder() {
        return new GitLabMergeRequestApprovalStateBuilder();
    }

    public static GitLabMergeRequestApprovalStateBuilder builder(final GitLabMergeRequestApprovalState from) {
        return new GitLabMergeRequestApprovalStateBuilder()
                .approvalRulesOverwritten(from.approvalRulesOverwritten())
                .rules(from.rules());
    }

    public GitLabMergeRequestApprovalStateBuilder approvalRulesOverwritten(final Boolean approvalRulesOverwritten) {
        this.approvalRulesOverwritten = approvalRulesOverwritten;
        return this;
    }

    public GitLabMergeRequestApprovalStateBuilder rules(final List<GitLabMergeRequestApprovalStateRule> rules) {
        this.rules = rules;
        return this;
    }

    public GitLabMergeRequestApprovalState build() {
        return new GitLabMergeRequestApprovalState(approvalRulesOverwritten, rules);
    }
}
