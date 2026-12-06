package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateAiAgentSessionAgentTypeTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateAiAgentSessionAgentType> {

    GitLabProjectCreateAiAgentSessionAgentTypeTest() {
        super(
                GitLabProjectCreateAiAgentSessionAgentType.class,
                GitLabProjectCreateAiAgentSessionAgentType::of,
                GitLabProjectCreateAiAgentSessionAgentType::value,
                "unknown-value");
    }
}
