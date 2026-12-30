package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectUpdateResourceGroupDefaultProcessModeTest
        extends AbstractClosedStringEnumTest<GitLabProjectUpdateResourceGroupDefaultProcessMode> {

    GitLabProjectUpdateResourceGroupDefaultProcessModeTest() {
        super(
                GitLabProjectUpdateResourceGroupDefaultProcessMode.class,
                GitLabProjectUpdateResourceGroupDefaultProcessMode::of,
                GitLabProjectUpdateResourceGroupDefaultProcessMode::value,
                "unknown-value");
    }
}
