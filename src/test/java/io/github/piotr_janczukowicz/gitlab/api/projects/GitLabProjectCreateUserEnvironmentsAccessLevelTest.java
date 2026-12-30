package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateUserEnvironmentsAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateUserEnvironmentsAccessLevel> {

    GitLabProjectCreateUserEnvironmentsAccessLevelTest() {
        super(
                GitLabProjectCreateUserEnvironmentsAccessLevel.class,
                GitLabProjectCreateUserEnvironmentsAccessLevel::of,
                GitLabProjectCreateUserEnvironmentsAccessLevel::value,
                "unknown-value");
    }
}
