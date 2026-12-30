package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectUpdateContainerRegistryAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectUpdateContainerRegistryAccessLevel> {

    GitLabProjectUpdateContainerRegistryAccessLevelTest() {
        super(
                GitLabProjectUpdateContainerRegistryAccessLevel.class,
                GitLabProjectUpdateContainerRegistryAccessLevel::of,
                GitLabProjectUpdateContainerRegistryAccessLevel::value,
                "unknown-value");
    }
}
