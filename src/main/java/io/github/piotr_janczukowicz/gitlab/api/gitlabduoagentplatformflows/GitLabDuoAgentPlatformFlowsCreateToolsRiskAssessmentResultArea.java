package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireNonNull;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultArea(
        String name, GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaLevel level, String reason) {
    private static final String PARAM_NAME = "name";
    private static final String PARAM_REASON = "reason";

    public GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultArea {
        requireNonNull(name, PARAM_NAME);
        requireMaxLength(requireMinLength(name, 1, PARAM_NAME), 255, PARAM_NAME);
        requireNonNull(level, "level");
        requireNonNull(reason, PARAM_REASON);
        requireMaxLength(requireMinLength(reason, 1, PARAM_REASON), 1024, PARAM_REASON);
    }
}
