package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupUpdateSharedRunnersSettingTest
        extends AbstractClosedStringEnumTest<GitLabGroupUpdateSharedRunnersSetting> {

    GitLabGroupUpdateSharedRunnersSettingTest() {
        super(
                GitLabGroupUpdateSharedRunnersSetting.class,
                GitLabGroupUpdateSharedRunnersSetting::of,
                GitLabGroupUpdateSharedRunnersSetting::value,
                "unknown-value");
    }
}
