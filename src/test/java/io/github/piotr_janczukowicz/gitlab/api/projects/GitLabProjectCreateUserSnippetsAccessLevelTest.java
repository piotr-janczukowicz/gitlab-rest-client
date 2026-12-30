package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateUserSnippetsAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateUserSnippetsAccessLevel> {

    GitLabProjectCreateUserSnippetsAccessLevelTest() {
        super(
                GitLabProjectCreateUserSnippetsAccessLevel.class,
                GitLabProjectCreateUserSnippetsAccessLevel::of,
                GitLabProjectCreateUserSnippetsAccessLevel::value,
                "unknown-value");
    }
}
