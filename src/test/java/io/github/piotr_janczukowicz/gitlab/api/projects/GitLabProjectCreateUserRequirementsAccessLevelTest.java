package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateUserRequirementsAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateUserRequirementsAccessLevel> {

    GitLabProjectCreateUserRequirementsAccessLevelTest() {
        super(
                GitLabProjectCreateUserRequirementsAccessLevel.class,
                GitLabProjectCreateUserRequirementsAccessLevel::of,
                GitLabProjectCreateUserRequirementsAccessLevel::value,
                "unknown-value");
    }
}
