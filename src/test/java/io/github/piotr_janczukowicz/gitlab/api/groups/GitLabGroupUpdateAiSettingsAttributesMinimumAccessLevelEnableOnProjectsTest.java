package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelEnableOnProjectsTest
        extends AbstractClosedEnumTest<
                GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelEnableOnProjects, Integer> {

    GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelEnableOnProjectsTest() {
        super(
                GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelEnableOnProjects.class,
                GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelEnableOnProjects::of,
                GitLabGroupUpdateAiSettingsAttributesMinimumAccessLevelEnableOnProjects::value,
                -12_345);
    }
}
