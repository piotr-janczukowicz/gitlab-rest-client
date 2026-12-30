package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateUserPackageRegistryAccessLevelTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateUserPackageRegistryAccessLevel> {

    GitLabProjectCreateUserPackageRegistryAccessLevelTest() {
        super(
                GitLabProjectCreateUserPackageRegistryAccessLevel.class,
                GitLabProjectCreateUserPackageRegistryAccessLevel::of,
                GitLabProjectCreateUserPackageRegistryAccessLevel::value,
                "unknown-value");
    }
}
