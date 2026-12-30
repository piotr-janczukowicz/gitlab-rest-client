package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelExecuteTest
        extends AbstractClosedEnumTest<GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelExecute, Integer> {

    GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelExecuteTest() {
        super(
                GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelExecute.class,
                GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelExecute::of,
                GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelExecute::value,
                -12_345);
    }
}
