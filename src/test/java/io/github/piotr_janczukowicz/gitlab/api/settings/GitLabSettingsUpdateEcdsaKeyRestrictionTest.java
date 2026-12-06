package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabSettingsUpdateEcdsaKeyRestrictionTest
        extends AbstractClosedEnumTest<GitLabSettingsUpdateEcdsaKeyRestriction, Integer> {

    GitLabSettingsUpdateEcdsaKeyRestrictionTest() {
        super(
                GitLabSettingsUpdateEcdsaKeyRestriction.class,
                GitLabSettingsUpdateEcdsaKeyRestriction::of,
                GitLabSettingsUpdateEcdsaKeyRestriction::value,
                -12_345);
    }
}
