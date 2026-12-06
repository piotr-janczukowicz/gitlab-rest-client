package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabSettingsUpdateRsaKeyRestrictionTest
        extends AbstractClosedEnumTest<GitLabSettingsUpdateRsaKeyRestriction, Integer> {

    GitLabSettingsUpdateRsaKeyRestrictionTest() {
        super(
                GitLabSettingsUpdateRsaKeyRestriction.class,
                GitLabSettingsUpdateRsaKeyRestriction::of,
                GitLabSettingsUpdateRsaKeyRestriction::value,
                -12_345);
    }
}
