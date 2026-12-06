package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectListAiAgentSessionsAgentTypeTest
        extends AbstractClosedStringEnumTest<GitLabProjectListAiAgentSessionsAgentType> {

    GitLabProjectListAiAgentSessionsAgentTypeTest() {
        super(
                GitLabProjectListAiAgentSessionsAgentType.class,
                GitLabProjectListAiAgentSessionsAgentType::of,
                GitLabProjectListAiAgentSessionsAgentType::value,
                "unknown-value");
    }
}
