package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectUpdateForkingAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectUpdateForkingAccessLevel> {

    GitLabProjectUpdateForkingAccessLevelTest() {
        super(
                GitLabProjectUpdateForkingAccessLevel.class,
                GitLabProjectUpdateForkingAccessLevel::of,
                GitLabProjectUpdateForkingAccessLevel::value,
                "unknown-value");
    }
}
