package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabSettingsUpdateMldsa44Ed25519KeyRestrictionTest
        extends AbstractClosedEnumTest<GitLabSettingsUpdateMldsa44Ed25519KeyRestriction, Integer> {

    GitLabSettingsUpdateMldsa44Ed25519KeyRestrictionTest() {
        super(
                GitLabSettingsUpdateMldsa44Ed25519KeyRestriction.class,
                GitLabSettingsUpdateMldsa44Ed25519KeyRestriction::of,
                GitLabSettingsUpdateMldsa44Ed25519KeyRestriction::value,
                -12_345);
    }
}
