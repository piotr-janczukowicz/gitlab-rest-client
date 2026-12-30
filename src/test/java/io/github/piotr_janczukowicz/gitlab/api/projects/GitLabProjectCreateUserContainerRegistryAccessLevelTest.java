package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateUserContainerRegistryAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateUserContainerRegistryAccessLevel> {

    GitLabProjectCreateUserContainerRegistryAccessLevelTest() {
        super(
                GitLabProjectCreateUserContainerRegistryAccessLevel.class,
                GitLabProjectCreateUserContainerRegistryAccessLevel::of,
                GitLabProjectCreateUserContainerRegistryAccessLevel::value,
                "unknown-value");
    }
}
