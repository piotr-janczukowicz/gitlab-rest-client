package io.github.piotr_janczukowicz.gitlab.api.advancedsearchrollout;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireBetween;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabAdvancedSearchRolloutUpdateRolloutPayload(
        int percentage, GitLabAdvancedSearchRolloutUpdateRolloutPlan plan) {
    public GitLabAdvancedSearchRolloutUpdateRolloutPayload {
        requireBetween(percentage, 0, 100, "percentage");
        requireNonNull(plan, "plan");
    }
}
