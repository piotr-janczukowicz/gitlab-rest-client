package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateForkingAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateForkingAccessLevel> {

    GitLabProjectCreateForkingAccessLevelTest() {
        super(
                GitLabProjectCreateForkingAccessLevel.class,
                GitLabProjectCreateForkingAccessLevel::of,
                GitLabProjectCreateForkingAccessLevel::value,
                "unknown-value");
    }
}
