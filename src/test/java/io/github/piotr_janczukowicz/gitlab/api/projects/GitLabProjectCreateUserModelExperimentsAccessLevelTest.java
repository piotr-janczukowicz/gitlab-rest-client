package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateUserModelExperimentsAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateUserModelExperimentsAccessLevel> {

    GitLabProjectCreateUserModelExperimentsAccessLevelTest() {
        super(
                GitLabProjectCreateUserModelExperimentsAccessLevel.class,
                GitLabProjectCreateUserModelExperimentsAccessLevel::of,
                GitLabProjectCreateUserModelExperimentsAccessLevel::value,
                "unknown-value");
    }
}
