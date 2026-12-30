package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectListAiAgentIdentitiesStatusTest
        extends AbstractClosedStringEnumTest<GitLabProjectListAiAgentIdentitiesStatus> {

    GitLabProjectListAiAgentIdentitiesStatusTest() {
        super(
                GitLabProjectListAiAgentIdentitiesStatus.class,
                GitLabProjectListAiAgentIdentitiesStatus::of,
                GitLabProjectListAiAgentIdentitiesStatus::value,
                "unknown-value");
    }
}
