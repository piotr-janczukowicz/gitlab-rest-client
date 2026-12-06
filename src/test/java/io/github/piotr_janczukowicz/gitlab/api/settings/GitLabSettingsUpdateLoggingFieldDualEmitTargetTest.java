package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabSettingsUpdateLoggingFieldDualEmitTargetTest
        extends AbstractClosedEnumTest<GitLabSettingsUpdateLoggingFieldDualEmitTarget, Integer> {

    GitLabSettingsUpdateLoggingFieldDualEmitTargetTest() {
        super(
                GitLabSettingsUpdateLoggingFieldDualEmitTarget.class,
                GitLabSettingsUpdateLoggingFieldDualEmitTarget::of,
                GitLabSettingsUpdateLoggingFieldDualEmitTarget::value,
                -12_345);
    }
}
