package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectUpdateAiAgentSessionStatusTest
        extends AbstractClosedStringEnumTest<GitLabProjectUpdateAiAgentSessionStatus> {

    GitLabProjectUpdateAiAgentSessionStatusTest() {
        super(
                GitLabProjectUpdateAiAgentSessionStatus.class,
                GitLabProjectUpdateAiAgentSessionStatus::of,
                GitLabProjectUpdateAiAgentSessionStatus::value,
                "unknown-value");
    }
}
