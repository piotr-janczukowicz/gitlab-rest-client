package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateUserModelRegistryAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateUserModelRegistryAccessLevel> {

    GitLabProjectCreateUserModelRegistryAccessLevelTest() {
        super(
                GitLabProjectCreateUserModelRegistryAccessLevel.class,
                GitLabProjectCreateUserModelRegistryAccessLevel::of,
                GitLabProjectCreateUserModelRegistryAccessLevel::value,
                "unknown-value");
    }
}
