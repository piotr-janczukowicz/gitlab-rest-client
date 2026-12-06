package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabAiSettingsMinimumAccessLevelExecuteAsyncTest
        extends AbstractOpenStringEnumTest<GitLabAiSettingsMinimumAccessLevelExecuteAsync> {

    GitLabAiSettingsMinimumAccessLevelExecuteAsyncTest() {
        super(
                GitLabAiSettingsMinimumAccessLevelExecuteAsync.class,
                GitLabAiSettingsMinimumAccessLevelExecuteAsync::of,
                GitLabAiSettingsMinimumAccessLevelExecuteAsync::value,
                "unknown-value",
                GitLabAiSettingsMinimumAccessLevelExecuteAsync.UNRECOGNIZED);
    }
}
