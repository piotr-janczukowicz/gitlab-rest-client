package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelExecuteAsyncTest
        extends AbstractClosedEnumTest<GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelExecuteAsync, Integer> {

    GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelExecuteAsyncTest() {
        super(
                GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelExecuteAsync.class,
                GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelExecuteAsync::of,
                GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelExecuteAsync::value,
                -12_345);
    }
}
