package io.github.piotr_janczukowicz.gitlab.api.gitlabduoagentplatformflows;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabDuoWorkflowCheckpointCreateChannelBlobStepActionTest
        extends AbstractClosedStringEnumTest<GitLabDuoWorkflowCheckpointCreateChannelBlobStepAction> {

    GitLabDuoWorkflowCheckpointCreateChannelBlobStepActionTest() {
        super(
                GitLabDuoWorkflowCheckpointCreateChannelBlobStepAction.class,
                GitLabDuoWorkflowCheckpointCreateChannelBlobStepAction::of,
                GitLabDuoWorkflowCheckpointCreateChannelBlobStepAction::value,
                "unknown-value");
    }
}
