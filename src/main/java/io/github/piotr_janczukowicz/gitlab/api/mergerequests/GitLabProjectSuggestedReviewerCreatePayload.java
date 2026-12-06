package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectSuggestedReviewerCreatePayload(
        List<GitLabProjectSuggestedReviewerCreateSuggestion> suggestions) {
    public GitLabProjectSuggestedReviewerCreatePayload {
        suggestions = ListUtils.copyOf(suggestions, "suggestions");
    }
}
