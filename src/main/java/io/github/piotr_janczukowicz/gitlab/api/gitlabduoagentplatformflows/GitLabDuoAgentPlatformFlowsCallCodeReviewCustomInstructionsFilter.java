package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNotBlank;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDuoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilter(
        String projectId, long mergeRequestIid) {
    public GitLabDuoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilter {
        requireNotBlank(projectId, "projectId");
    }

    public static GitLabDuoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilter of(
            final String projectId, final long mergeRequestIid) {
        return GitLabDuoAgentPlatformFlowsCallCodeReviewCustomInstructionsFilterBuilder.builder()
                .projectId(projectId)
                .mergeRequestIid(mergeRequestIid)
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("project_id", projectId)
                .value("merge_request_iid", mergeRequestIid)
                .build();
    }
}
