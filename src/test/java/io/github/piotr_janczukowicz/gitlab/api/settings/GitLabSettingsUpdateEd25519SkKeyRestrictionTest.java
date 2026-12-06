package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabSettingsUpdateEd25519SkKeyRestrictionTest
        extends AbstractClosedEnumTest<GitLabSettingsUpdateEd25519SkKeyRestriction, Integer> {

    GitLabSettingsUpdateEd25519SkKeyRestrictionTest() {
        super(
                GitLabSettingsUpdateEd25519SkKeyRestriction.class,
                GitLabSettingsUpdateEd25519SkKeyRestriction::of,
                GitLabSettingsUpdateEd25519SkKeyRestriction::value,
                -12_345);
    }
}
