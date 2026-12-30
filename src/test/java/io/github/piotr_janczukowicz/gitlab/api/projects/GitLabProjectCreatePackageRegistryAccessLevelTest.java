package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreatePackageRegistryAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreatePackageRegistryAccessLevel> {

    GitLabProjectCreatePackageRegistryAccessLevelTest() {
        super(
                GitLabProjectCreatePackageRegistryAccessLevel.class,
                GitLabProjectCreatePackageRegistryAccessLevel::of,
                GitLabProjectCreatePackageRegistryAccessLevel::value,
                "unknown-value");
    }
}
