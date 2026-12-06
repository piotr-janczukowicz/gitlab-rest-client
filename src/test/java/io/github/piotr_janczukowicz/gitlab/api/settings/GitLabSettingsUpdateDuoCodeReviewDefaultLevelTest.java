package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabSettingsUpdateDuoCodeReviewDefaultLevelTest
        extends AbstractClosedStringEnumTest<GitLabSettingsUpdateDuoCodeReviewDefaultLevel> {

    GitLabSettingsUpdateDuoCodeReviewDefaultLevelTest() {
        super(
                GitLabSettingsUpdateDuoCodeReviewDefaultLevel.class,
                GitLabSettingsUpdateDuoCodeReviewDefaultLevel::of,
                GitLabSettingsUpdateDuoCodeReviewDefaultLevel::value,
                "unknown-value");
    }
}
