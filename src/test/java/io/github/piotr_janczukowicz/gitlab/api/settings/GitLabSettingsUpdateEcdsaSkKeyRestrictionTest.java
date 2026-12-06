package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabSettingsUpdateEcdsaSkKeyRestrictionTest
        extends AbstractClosedEnumTest<GitLabSettingsUpdateEcdsaSkKeyRestriction, Integer> {

    GitLabSettingsUpdateEcdsaSkKeyRestrictionTest() {
        super(
                GitLabSettingsUpdateEcdsaSkKeyRestriction.class,
                GitLabSettingsUpdateEcdsaSkKeyRestriction::of,
                GitLabSettingsUpdateEcdsaSkKeyRestriction::value,
                -12_345);
    }
}
