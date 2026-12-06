package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabSettingsUpdateDsaKeyRestrictionTest
        extends AbstractClosedEnumTest<GitLabSettingsUpdateDsaKeyRestriction, Integer> {

    GitLabSettingsUpdateDsaKeyRestrictionTest() {
        super(
                GitLabSettingsUpdateDsaKeyRestriction.class,
                GitLabSettingsUpdateDsaKeyRestriction::of,
                GitLabSettingsUpdateDsaKeyRestriction::value,
                -12_345);
    }
}
