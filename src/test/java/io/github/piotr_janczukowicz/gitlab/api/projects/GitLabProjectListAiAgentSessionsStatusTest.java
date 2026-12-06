package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectListAiAgentSessionsStatusTest
        extends AbstractClosedStringEnumTest<GitLabProjectListAiAgentSessionsStatus> {

    GitLabProjectListAiAgentSessionsStatusTest() {
        super(
                GitLabProjectListAiAgentSessionsStatus.class,
                GitLabProjectListAiAgentSessionsStatus::of,
                GitLabProjectListAiAgentSessionsStatus::value,
                "unknown-value");
    }
}
