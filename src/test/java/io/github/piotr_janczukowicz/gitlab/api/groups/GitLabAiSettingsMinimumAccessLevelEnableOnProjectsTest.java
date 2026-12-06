package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabAiSettingsMinimumAccessLevelEnableOnProjectsTest
        extends AbstractOpenStringEnumTest<GitLabAiSettingsMinimumAccessLevelEnableOnProjects> {

    GitLabAiSettingsMinimumAccessLevelEnableOnProjectsTest() {
        super(
                GitLabAiSettingsMinimumAccessLevelEnableOnProjects.class,
                GitLabAiSettingsMinimumAccessLevelEnableOnProjects::of,
                GitLabAiSettingsMinimumAccessLevelEnableOnProjects::value,
                "unknown-value",
                GitLabAiSettingsMinimumAccessLevelEnableOnProjects.UNRECOGNIZED);
    }
}
