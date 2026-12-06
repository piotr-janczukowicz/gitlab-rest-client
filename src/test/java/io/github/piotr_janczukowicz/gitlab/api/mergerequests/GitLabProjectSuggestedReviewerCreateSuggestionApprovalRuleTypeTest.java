package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectSuggestedReviewerCreateSuggestionApprovalRuleTypeTest
        extends AbstractClosedStringEnumTest<GitLabProjectSuggestedReviewerCreateSuggestionApprovalRuleType> {

    GitLabProjectSuggestedReviewerCreateSuggestionApprovalRuleTypeTest() {
        super(
                GitLabProjectSuggestedReviewerCreateSuggestionApprovalRuleType.class,
                GitLabProjectSuggestedReviewerCreateSuggestionApprovalRuleType::of,
                GitLabProjectSuggestedReviewerCreateSuggestionApprovalRuleType::value,
                "unknown-value");
    }
}
