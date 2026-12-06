package io.github.piotr_janczukowicz.gitlab.api.resourcegroup;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectResourceGroupUpdateProcessModeTest
        extends AbstractClosedStringEnumTest<GitLabProjectResourceGroupUpdateProcessMode> {

    GitLabProjectResourceGroupUpdateProcessModeTest() {
        super(
                GitLabProjectResourceGroupUpdateProcessMode.class,
                GitLabProjectResourceGroupUpdateProcessMode::of,
                GitLabProjectResourceGroupUpdateProcessMode::value,
                "unknown-value");
    }
}
