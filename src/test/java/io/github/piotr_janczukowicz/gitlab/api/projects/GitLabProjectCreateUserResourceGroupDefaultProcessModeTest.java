package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateUserResourceGroupDefaultProcessModeTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateUserResourceGroupDefaultProcessMode> {

    GitLabProjectCreateUserResourceGroupDefaultProcessModeTest() {
        super(
                GitLabProjectCreateUserResourceGroupDefaultProcessMode.class,
                GitLabProjectCreateUserResourceGroupDefaultProcessMode::of,
                GitLabProjectCreateUserResourceGroupDefaultProcessMode::value,
                "unknown-value");
    }
}
