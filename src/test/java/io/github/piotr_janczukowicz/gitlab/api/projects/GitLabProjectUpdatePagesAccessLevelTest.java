package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectUpdatePagesAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectUpdatePagesAccessLevel> {

    GitLabProjectUpdatePagesAccessLevelTest() {
        super(
                GitLabProjectUpdatePagesAccessLevel.class,
                GitLabProjectUpdatePagesAccessLevel::of,
                GitLabProjectUpdatePagesAccessLevel::value,
                "unknown-value");
    }
}
