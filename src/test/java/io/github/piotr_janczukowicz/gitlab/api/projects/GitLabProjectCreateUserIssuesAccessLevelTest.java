package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateUserIssuesAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateUserIssuesAccessLevel> {

    GitLabProjectCreateUserIssuesAccessLevelTest() {
        super(
                GitLabProjectCreateUserIssuesAccessLevel.class,
                GitLabProjectCreateUserIssuesAccessLevel::of,
                GitLabProjectCreateUserIssuesAccessLevel::value,
                "unknown-value");
    }
}
