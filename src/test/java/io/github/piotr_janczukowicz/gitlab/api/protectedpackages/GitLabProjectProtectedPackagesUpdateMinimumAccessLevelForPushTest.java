package io.github.piotr_janczukowicz.gitlab.api.protectedpackages;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectProtectedPackagesUpdateMinimumAccessLevelForPushTest
        extends AbstractClosedStringEnumTest<GitLabProjectProtectedPackagesUpdateMinimumAccessLevelForPush> {

    GitLabProjectProtectedPackagesUpdateMinimumAccessLevelForPushTest() {
        super(
                GitLabProjectProtectedPackagesUpdateMinimumAccessLevelForPush.class,
                GitLabProjectProtectedPackagesUpdateMinimumAccessLevelForPush::of,
                GitLabProjectProtectedPackagesUpdateMinimumAccessLevelForPush::value,
                "unknown-value");
    }
}
