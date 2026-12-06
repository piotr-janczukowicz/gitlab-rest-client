package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabAiSettingsMinimumAccessLevelExecuteTest
        extends AbstractOpenStringEnumTest<GitLabAiSettingsMinimumAccessLevelExecute> {

    GitLabAiSettingsMinimumAccessLevelExecuteTest() {
        super(
                GitLabAiSettingsMinimumAccessLevelExecute.class,
                GitLabAiSettingsMinimumAccessLevelExecute::of,
                GitLabAiSettingsMinimumAccessLevelExecute::value,
                "unknown-value",
                GitLabAiSettingsMinimumAccessLevelExecute.UNRECOGNIZED);
    }
}
