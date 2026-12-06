package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabSettingsUpdateWhatsNewVariantTest
        extends AbstractClosedStringEnumTest<GitLabSettingsUpdateWhatsNewVariant> {

    GitLabSettingsUpdateWhatsNewVariantTest() {
        super(
                GitLabSettingsUpdateWhatsNewVariant.class,
                GitLabSettingsUpdateWhatsNewVariant::of,
                GitLabSettingsUpdateWhatsNewVariant::value,
                "unknown-value");
    }
}
