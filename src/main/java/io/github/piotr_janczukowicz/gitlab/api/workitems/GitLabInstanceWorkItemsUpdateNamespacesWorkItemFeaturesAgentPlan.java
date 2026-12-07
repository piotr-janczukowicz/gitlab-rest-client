package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAgentPlan(
        @Nullable String content,
        @Nullable Integer readinessScore,
        @Nullable String readinessScoreFeedback) {
    public GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAgentPlan {
        requireMaxLength(content, 131_072, "content");
        requireMaxLength(readinessScoreFeedback, 131_072, "readinessScoreFeedback");
    }
}
