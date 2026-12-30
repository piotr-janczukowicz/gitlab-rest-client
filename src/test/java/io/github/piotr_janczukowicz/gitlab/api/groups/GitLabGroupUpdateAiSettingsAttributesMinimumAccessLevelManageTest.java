package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelManageTest
        extends AbstractClosedEnumTest<GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelManage, Integer> {

    GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelManageTest() {
        super(
                GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelManage.class,
                GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelManage::of,
                GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelManage::value,
                -12_345);
    }
}
