package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectUpdateModelExperimentsAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectUpdateModelExperimentsAccessLevel> {

    GitLabProjectUpdateModelExperimentsAccessLevelTest() {
        super(
                GitLabProjectUpdateModelExperimentsAccessLevel.class,
                GitLabProjectUpdateModelExperimentsAccessLevel::of,
                GitLabProjectUpdateModelExperimentsAccessLevel::value,
                "unknown-value");
    }
}
