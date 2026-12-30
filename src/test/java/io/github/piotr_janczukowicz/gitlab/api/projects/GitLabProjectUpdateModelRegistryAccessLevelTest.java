package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectUpdateModelRegistryAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectUpdateModelRegistryAccessLevel> {

    GitLabProjectUpdateModelRegistryAccessLevelTest() {
        super(
                GitLabProjectUpdateModelRegistryAccessLevel.class,
                GitLabProjectUpdateModelRegistryAccessLevel::of,
                GitLabProjectUpdateModelRegistryAccessLevel::value,
                "unknown-value");
    }
}
