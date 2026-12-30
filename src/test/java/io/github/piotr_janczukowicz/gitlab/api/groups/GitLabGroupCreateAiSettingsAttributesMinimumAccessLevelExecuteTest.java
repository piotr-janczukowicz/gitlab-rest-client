package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelExecuteTest
        extends AbstractClosedEnumTest<GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelExecute, Integer> {

    GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelExecuteTest() {
        super(
                GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelExecute.class,
                GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelExecute::of,
                GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelExecute::value,
                -12_345);
    }
}
