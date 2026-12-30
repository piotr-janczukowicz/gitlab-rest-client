package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectUpdateSnippetsAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectUpdateSnippetsAccessLevel> {

    GitLabProjectUpdateSnippetsAccessLevelTest() {
        super(
                GitLabProjectUpdateSnippetsAccessLevel.class,
                GitLabProjectUpdateSnippetsAccessLevel::of,
                GitLabProjectUpdateSnippetsAccessLevel::value,
                "unknown-value");
    }
}
