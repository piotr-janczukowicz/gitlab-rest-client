package io.github.piotr_janczukowicz.gitlab.api.protectedpackages;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectProtectedPackagesCreateMinimumAccessLevelForPushTest
        extends AbstractClosedStringEnumTest<GitLabProjectProtectedPackagesCreateMinimumAccessLevelForPush> {

    GitLabProjectProtectedPackagesCreateMinimumAccessLevelForPushTest() {
        super(
                GitLabProjectProtectedPackagesCreateMinimumAccessLevelForPush.class,
                GitLabProjectProtectedPackagesCreateMinimumAccessLevelForPush::of,
                GitLabProjectProtectedPackagesCreateMinimumAccessLevelForPush::value,
                "unknown-value");
    }
}
