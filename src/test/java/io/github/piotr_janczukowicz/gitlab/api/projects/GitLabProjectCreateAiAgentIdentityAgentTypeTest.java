package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateAiAgentIdentityAgentTypeTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateAiAgentIdentityAgentType> {

    GitLabProjectCreateAiAgentIdentityAgentTypeTest() {
        super(
                GitLabProjectCreateAiAgentIdentityAgentType.class,
                GitLabProjectCreateAiAgentIdentityAgentType::of,
                GitLabProjectCreateAiAgentIdentityAgentType::value,
                "unknown-value");
    }
}
