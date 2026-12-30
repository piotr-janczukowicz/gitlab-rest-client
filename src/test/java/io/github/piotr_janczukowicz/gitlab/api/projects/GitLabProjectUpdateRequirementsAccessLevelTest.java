package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectUpdateRequirementsAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectUpdateRequirementsAccessLevel> {

    GitLabProjectUpdateRequirementsAccessLevelTest() {
        super(
                GitLabProjectUpdateRequirementsAccessLevel.class,
                GitLabProjectUpdateRequirementsAccessLevel::of,
                GitLabProjectUpdateRequirementsAccessLevel::value,
                "unknown-value");
    }
}
