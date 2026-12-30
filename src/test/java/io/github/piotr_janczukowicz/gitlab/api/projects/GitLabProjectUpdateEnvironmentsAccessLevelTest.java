package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectUpdateEnvironmentsAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectUpdateEnvironmentsAccessLevel> {

    GitLabProjectUpdateEnvironmentsAccessLevelTest() {
        super(
                GitLabProjectUpdateEnvironmentsAccessLevel.class,
                GitLabProjectUpdateEnvironmentsAccessLevel::of,
                GitLabProjectUpdateEnvironmentsAccessLevel::value,
                "unknown-value");
    }
}
