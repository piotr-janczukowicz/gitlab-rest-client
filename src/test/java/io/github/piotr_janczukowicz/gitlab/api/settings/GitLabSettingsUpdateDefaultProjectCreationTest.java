package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabSettingsUpdateDefaultProjectCreationTest
        extends AbstractClosedEnumTest<GitLabSettingsUpdateDefaultProjectCreation, Integer> {

    GitLabSettingsUpdateDefaultProjectCreationTest() {
        super(
                GitLabSettingsUpdateDefaultProjectCreation.class,
                GitLabSettingsUpdateDefaultProjectCreation::of,
                GitLabSettingsUpdateDefaultProjectCreation::value,
                -12_345);
    }
}
