package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabDuoAgentPlatformFlowsCreateAgentWorkflowEnvironmentTest
        extends AbstractClosedStringEnumTest<GitLabDuoAgentPlatformFlowsCreateAgentWorkflowEnvironment> {

    GitLabDuoAgentPlatformFlowsCreateAgentWorkflowEnvironmentTest() {
        super(
                GitLabDuoAgentPlatformFlowsCreateAgentWorkflowEnvironment.class,
                GitLabDuoAgentPlatformFlowsCreateAgentWorkflowEnvironment::of,
                GitLabDuoAgentPlatformFlowsCreateAgentWorkflowEnvironment::value,
                "unknown-value");
    }
}
