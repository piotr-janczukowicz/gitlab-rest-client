package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateIssuesAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateIssuesAccessLevel> {

    GitLabProjectCreateIssuesAccessLevelTest() {
        super(
                GitLabProjectCreateIssuesAccessLevel.class,
                GitLabProjectCreateIssuesAccessLevel::of,
                GitLabProjectCreateIssuesAccessLevel::value,
                "unknown-value");
    }
}
