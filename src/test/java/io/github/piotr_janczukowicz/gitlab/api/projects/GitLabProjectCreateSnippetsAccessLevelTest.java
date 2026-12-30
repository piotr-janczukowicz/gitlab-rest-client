package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateSnippetsAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateSnippetsAccessLevel> {

    GitLabProjectCreateSnippetsAccessLevelTest() {
        super(
                GitLabProjectCreateSnippetsAccessLevel.class,
                GitLabProjectCreateSnippetsAccessLevel::of,
                GitLabProjectCreateSnippetsAccessLevel::value,
                "unknown-value");
    }
}
