package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabDuoAgentPlatformFlowsUpdateWorkflowsEventStatusTest
        extends AbstractClosedStringEnumTest<GitLabDuoAgentPlatformFlowsUpdateWorkflowsEventStatus> {

    GitLabDuoAgentPlatformFlowsUpdateWorkflowsEventStatusTest() {
        super(
                GitLabDuoAgentPlatformFlowsUpdateWorkflowsEventStatus.class,
                GitLabDuoAgentPlatformFlowsUpdateWorkflowsEventStatus::of,
                GitLabDuoAgentPlatformFlowsUpdateWorkflowsEventStatus::value,
                "unknown-value");
    }
}
