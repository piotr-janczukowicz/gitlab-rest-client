package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateAiAgentSessionSyncTypeTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateAiAgentSessionSyncType> {

    GitLabProjectCreateAiAgentSessionSyncTypeTest() {
        super(
                GitLabProjectCreateAiAgentSessionSyncType.class,
                GitLabProjectCreateAiAgentSessionSyncType::of,
                GitLabProjectCreateAiAgentSessionSyncType::value,
                "unknown-value");
    }
}
