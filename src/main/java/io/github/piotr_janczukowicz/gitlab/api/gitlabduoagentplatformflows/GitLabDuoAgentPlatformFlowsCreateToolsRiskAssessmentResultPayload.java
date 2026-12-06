package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMatches;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.gitlab.api.GitLabSchemaPatterns;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.util.List;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayload(
        String projectId,
        long mergeRequestIid,
        long workflowId,
        String diffSha,
        List<GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultArea> areas) {
    private static final String PARAM_DIFF_SHA = "diffSha";

    public GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultPayload {
        requireNonNull(projectId, "projectId");
        requireNonNull(diffSha, PARAM_DIFF_SHA);
        requireMatches(requireMinLength(diffSha, 1, PARAM_DIFF_SHA), GitLabSchemaPatterns.DIFF_SHA, PARAM_DIFF_SHA);
        areas = ListUtils.copyOf(areas, "areas");
    }
}
