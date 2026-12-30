package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectUpdateIssuesAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectUpdateIssuesAccessLevel> {

    GitLabProjectUpdateIssuesAccessLevelTest() {
        super(
                GitLabProjectUpdateIssuesAccessLevel.class,
                GitLabProjectUpdateIssuesAccessLevel::of,
                GitLabProjectUpdateIssuesAccessLevel::value,
                "unknown-value");
    }
}
