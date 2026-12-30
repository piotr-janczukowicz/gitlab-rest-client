package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelEnableOnProjectsTest
        extends AbstractClosedEnumTest<
                GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelEnableOnProjects, Integer> {

    GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelEnableOnProjectsTest() {
        super(
                GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelEnableOnProjects.class,
                GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelEnableOnProjects::of,
                GitLabGroupCreateAiSettingsAttributesMinimumAccessLevelEnableOnProjects::value,
                -12_345);
    }
}
