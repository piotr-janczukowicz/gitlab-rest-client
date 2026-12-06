package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import io.github.piotr_janczukowicz.util.EnumUtils;

public enum GitLabProjectSuggestedReviewerCreateSuggestionApprovalRuleType {
    MERGE_REQUEST_RULE("merge_request_rule"),
    PROJECT_RULE("project_rule");

    private static final EnumUtils.ValueIndex<GitLabProjectSuggestedReviewerCreateSuggestionApprovalRuleType>
            VALUE_INDEX = EnumUtils.index(
                    GitLabProjectSuggestedReviewerCreateSuggestionApprovalRuleType.class,
                    GitLabProjectSuggestedReviewerCreateSuggestionApprovalRuleType::value);

    private final String value;

    GitLabProjectSuggestedReviewerCreateSuggestionApprovalRuleType(final String value) {
        this.value = value;
    }

    @JsonValue
    public String value() {
        return value;
    }

    /**
     * Resolves the constant that has {@code value}.
     *
     * @param value the value of a constant
     * @return the matching constant
     * @throws NullPointerException if {@code value} is {@code null}
     * @throws IllegalArgumentException if no constant has {@code value}
     */
    @JsonCreator
    public static GitLabProjectSuggestedReviewerCreateSuggestionApprovalRuleType of(final String value) {
        return VALUE_INDEX.require(value, "project suggested reviewer create suggestion approval rule type");
    }
}
