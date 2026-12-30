package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelExecuteAsyncTest
        extends AbstractClosedEnumTest<GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelExecuteAsync, Integer> {

    GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelExecuteAsyncTest() {
        super(
                GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelExecuteAsync.class,
                GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelExecuteAsync::of,
                GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelExecuteAsync::value,
                -12_345);
    }
}
