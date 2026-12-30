package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateEnvironmentsAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateEnvironmentsAccessLevel> {

    GitLabProjectCreateEnvironmentsAccessLevelTest() {
        super(
                GitLabProjectCreateEnvironmentsAccessLevel.class,
                GitLabProjectCreateEnvironmentsAccessLevel::of,
                GitLabProjectCreateEnvironmentsAccessLevel::value,
                "unknown-value");
    }
}
