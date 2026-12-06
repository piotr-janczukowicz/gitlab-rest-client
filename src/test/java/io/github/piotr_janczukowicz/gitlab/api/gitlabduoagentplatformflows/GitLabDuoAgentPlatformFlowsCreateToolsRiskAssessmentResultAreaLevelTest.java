package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaLevelTest
        extends AbstractClosedStringEnumTest<GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaLevel> {

    GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaLevelTest() {
        super(
                GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaLevel.class,
                GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaLevel::of,
                GitLabDuoAgentPlatformFlowsCreateToolsRiskAssessmentResultAreaLevel::value,
                "unknown-value");
    }
}
