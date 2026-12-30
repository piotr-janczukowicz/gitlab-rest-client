package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelManageTest
        extends AbstractClosedEnumTest<GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelManage, Integer> {

    GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelManageTest() {
        super(
                GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelManage.class,
                GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelManage::of,
                GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelManage::value,
                -12_345);
    }
}
