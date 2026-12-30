package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectCreateResourceGroupDefaultProcessModeTest
        extends AbstractClosedStringEnumTest<GitLabProjectCreateResourceGroupDefaultProcessMode> {

    GitLabProjectCreateResourceGroupDefaultProcessModeTest() {
        super(
                GitLabProjectCreateResourceGroupDefaultProcessMode.class,
                GitLabProjectCreateResourceGroupDefaultProcessMode::of,
                GitLabProjectCreateResourceGroupDefaultProcessMode::value,
                "unknown-value");
    }
}
