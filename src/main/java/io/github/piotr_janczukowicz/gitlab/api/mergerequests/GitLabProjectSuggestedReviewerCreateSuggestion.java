package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectSuggestedReviewerCreateSuggestion(
        long userId,
        @Nullable String reason,
        @Nullable Long approvalRuleId,
        GitLabProjectSuggestedReviewerCreateSuggestionApprovalRuleType approvalRuleType) {
    public GitLabProjectSuggestedReviewerCreateSuggestion {
        requireMaxLength(reason, 2048, "reason");
        requireNonNull(approvalRuleType, "approvalRuleType");
    }
}
