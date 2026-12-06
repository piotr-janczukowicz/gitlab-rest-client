package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabSettingsUpdateSidekiqJobLimiterModeTest
        extends AbstractClosedStringEnumTest<GitLabSettingsUpdateSidekiqJobLimiterMode> {

    GitLabSettingsUpdateSidekiqJobLimiterModeTest() {
        super(
                GitLabSettingsUpdateSidekiqJobLimiterMode.class,
                GitLabSettingsUpdateSidekiqJobLimiterMode::of,
                GitLabSettingsUpdateSidekiqJobLimiterMode::value,
                "unknown-value");
    }
}
