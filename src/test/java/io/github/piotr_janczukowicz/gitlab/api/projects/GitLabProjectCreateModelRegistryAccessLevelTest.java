package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateModelRegistryAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateModelRegistryAccessLevel> {

    GitLabProjectCreateModelRegistryAccessLevelTest() {
        super(
                GitLabProjectCreateModelRegistryAccessLevel.class,
                GitLabProjectCreateModelRegistryAccessLevel::of,
                GitLabProjectCreateModelRegistryAccessLevel::value,
                "unknown-value");
    }
}
