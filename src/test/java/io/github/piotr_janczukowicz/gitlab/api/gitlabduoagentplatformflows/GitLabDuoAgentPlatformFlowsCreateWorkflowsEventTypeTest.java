package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabDuoAgentPlatformFlowsCreateWorkflowsEventTypeTest
        extends AbstractClosedStringEnumTest<GitLabDuoAgentPlatformFlowsCreateWorkflowsEventType> {

    GitLabDuoAgentPlatformFlowsCreateWorkflowsEventTypeTest() {
        super(
                GitLabDuoAgentPlatformFlowsCreateWorkflowsEventType.class,
                GitLabDuoAgentPlatformFlowsCreateWorkflowsEventType::of,
                GitLabDuoAgentPlatformFlowsCreateWorkflowsEventType::value,
                "unknown-value");
    }
}
