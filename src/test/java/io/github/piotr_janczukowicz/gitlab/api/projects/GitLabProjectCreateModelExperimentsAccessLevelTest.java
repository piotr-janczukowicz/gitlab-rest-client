package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateModelExperimentsAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateModelExperimentsAccessLevel> {

    GitLabProjectCreateModelExperimentsAccessLevelTest() {
        super(
                GitLabProjectCreateModelExperimentsAccessLevel.class,
                GitLabProjectCreateModelExperimentsAccessLevel::of,
                GitLabProjectCreateModelExperimentsAccessLevel::value,
                "unknown-value");
    }
}
