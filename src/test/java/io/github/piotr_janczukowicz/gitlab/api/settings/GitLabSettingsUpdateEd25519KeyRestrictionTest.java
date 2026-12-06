package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabSettingsUpdateEd25519KeyRestrictionTest
        extends AbstractClosedEnumTest<GitLabSettingsUpdateEd25519KeyRestriction, Integer> {

    GitLabSettingsUpdateEd25519KeyRestrictionTest() {
        super(
                GitLabSettingsUpdateEd25519KeyRestriction.class,
                GitLabSettingsUpdateEd25519KeyRestriction::of,
                GitLabSettingsUpdateEd25519KeyRestriction::value,
                -12_345);
    }
}
