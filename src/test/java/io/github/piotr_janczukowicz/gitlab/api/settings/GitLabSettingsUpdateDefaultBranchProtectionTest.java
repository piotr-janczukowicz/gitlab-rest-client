package io.github.piotr_janczukowicz.gitlab.api.settings;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedEnumTest;

@UnitTest
class GitLabSettingsUpdateDefaultBranchProtectionTest
        extends AbstractClosedEnumTest<GitLabSettingsUpdateDefaultBranchProtection, Integer> {

    GitLabSettingsUpdateDefaultBranchProtectionTest() {
        super(
                GitLabSettingsUpdateDefaultBranchProtection.class,
                GitLabSettingsUpdateDefaultBranchProtection::of,
                GitLabSettingsUpdateDefaultBranchProtection::value,
                -12_345);
    }
}
