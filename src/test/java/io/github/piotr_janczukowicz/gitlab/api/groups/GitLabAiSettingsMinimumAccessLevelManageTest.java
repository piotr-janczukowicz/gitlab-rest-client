package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabAiSettingsMinimumAccessLevelManageTest
        extends AbstractOpenStringEnumTest<GitLabAiSettingsMinimumAccessLevelManage> {

    GitLabAiSettingsMinimumAccessLevelManageTest() {
        super(
                GitLabAiSettingsMinimumAccessLevelManage.class,
                GitLabAiSettingsMinimumAccessLevelManage::of,
                GitLabAiSettingsMinimumAccessLevelManage::value,
                "unknown-value",
                GitLabAiSettingsMinimumAccessLevelManage.UNRECOGNIZED);
    }
}
