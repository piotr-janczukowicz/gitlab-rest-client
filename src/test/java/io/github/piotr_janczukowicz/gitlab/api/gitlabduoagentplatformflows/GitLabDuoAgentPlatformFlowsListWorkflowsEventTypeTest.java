package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabDuoAgentPlatformFlowsListWorkflowsEventTypeTest
        extends AbstractClosedStringEnumTest<GitLabDuoAgentPlatformFlowsListWorkflowsEventType> {

    GitLabDuoAgentPlatformFlowsListWorkflowsEventTypeTest() {
        super(
                GitLabDuoAgentPlatformFlowsListWorkflowsEventType.class,
                GitLabDuoAgentPlatformFlowsListWorkflowsEventType::of,
                GitLabDuoAgentPlatformFlowsListWorkflowsEventType::value,
                "unknown-value");
    }
}
