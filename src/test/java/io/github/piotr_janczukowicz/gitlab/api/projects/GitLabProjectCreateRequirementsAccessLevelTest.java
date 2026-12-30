package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateRequirementsAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateRequirementsAccessLevel> {

    GitLabProjectCreateRequirementsAccessLevelTest() {
        super(
                GitLabProjectCreateRequirementsAccessLevel.class,
                GitLabProjectCreateRequirementsAccessLevel::of,
                GitLabProjectCreateRequirementsAccessLevel::value,
                "unknown-value");
    }
}
