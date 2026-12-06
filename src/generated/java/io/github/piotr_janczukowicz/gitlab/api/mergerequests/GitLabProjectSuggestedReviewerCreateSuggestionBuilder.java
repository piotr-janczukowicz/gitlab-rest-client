package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectSuggestedReviewerCreateSuggestionBuilder {

    private long userId;
    private String reason;
    private Long approvalRuleId;
    private GitLabProjectSuggestedReviewerCreateSuggestionApprovalRuleType approvalRuleType;

    private GitLabProjectSuggestedReviewerCreateSuggestionBuilder() {}

    public static GitLabProjectSuggestedReviewerCreateSuggestionBuilder builder() {
        return new GitLabProjectSuggestedReviewerCreateSuggestionBuilder();
    }

    public static GitLabProjectSuggestedReviewerCreateSuggestionBuilder builder(final GitLabProjectSuggestedReviewerCreateSuggestion from) {
        return new GitLabProjectSuggestedReviewerCreateSuggestionBuilder()
                .userId(from.userId())
                .reason(from.reason())
                .approvalRuleId(from.approvalRuleId())
                .approvalRuleType(from.approvalRuleType());
    }

    public GitLabProjectSuggestedReviewerCreateSuggestionBuilder userId(final long userId) {
        this.userId = userId;
        return this;
    }

    public GitLabProjectSuggestedReviewerCreateSuggestionBuilder reason(final String reason) {
        this.reason = reason;
        return this;
    }

    public GitLabProjectSuggestedReviewerCreateSuggestionBuilder approvalRuleId(final Long approvalRuleId) {
        this.approvalRuleId = approvalRuleId;
        return this;
    }

    public GitLabProjectSuggestedReviewerCreateSuggestionBuilder approvalRuleType(final GitLabProjectSuggestedReviewerCreateSuggestionApprovalRuleType approvalRuleType) {
        this.approvalRuleType = approvalRuleType;
        return this;
    }

    public GitLabProjectSuggestedReviewerCreateSuggestion build() {
        return new GitLabProjectSuggestedReviewerCreateSuggestion(userId, reason, approvalRuleId, approvalRuleType);
    }
}
