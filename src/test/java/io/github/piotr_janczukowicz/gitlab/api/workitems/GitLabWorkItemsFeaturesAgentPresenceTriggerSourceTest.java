package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabWorkItemsFeaturesAgentPresenceTriggerSourceTest
        extends AbstractOpenStringEnumTest<GitLabWorkItemsFeaturesAgentPresenceTriggerSource> {

    GitLabWorkItemsFeaturesAgentPresenceTriggerSourceTest() {
        super(
                GitLabWorkItemsFeaturesAgentPresenceTriggerSource.class,
                GitLabWorkItemsFeaturesAgentPresenceTriggerSource::of,
                GitLabWorkItemsFeaturesAgentPresenceTriggerSource::value,
                "unknown-value",
                GitLabWorkItemsFeaturesAgentPresenceTriggerSource.UNRECOGNIZED);
    }
}
