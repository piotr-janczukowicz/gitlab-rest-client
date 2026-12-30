package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectUpdatePackageRegistryAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectUpdatePackageRegistryAccessLevel> {

    GitLabProjectUpdatePackageRegistryAccessLevelTest() {
        super(
                GitLabProjectUpdatePackageRegistryAccessLevel.class,
                GitLabProjectUpdatePackageRegistryAccessLevel::of,
                GitLabProjectUpdatePackageRegistryAccessLevel::value,
                "unknown-value");
    }
}
