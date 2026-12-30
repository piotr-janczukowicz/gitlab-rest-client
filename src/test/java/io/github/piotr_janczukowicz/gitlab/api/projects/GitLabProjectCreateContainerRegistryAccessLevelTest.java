package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateContainerRegistryAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateContainerRegistryAccessLevel> {

    GitLabProjectCreateContainerRegistryAccessLevelTest() {
        super(
                GitLabProjectCreateContainerRegistryAccessLevel.class,
                GitLabProjectCreateContainerRegistryAccessLevel::of,
                GitLabProjectCreateContainerRegistryAccessLevel::value,
                "unknown-value");
    }
}
