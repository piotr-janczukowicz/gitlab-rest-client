package io.github.piotr_janczukowicz.gitlab.api.protectedpackages;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectProtectedPackagesCreateMinimumAccessLevelForDeleteTest
        extends AbstractClosedStringEnumTest<GitLabProjectProtectedPackagesCreateMinimumAccessLevelForDelete> {

    GitLabProjectProtectedPackagesCreateMinimumAccessLevelForDeleteTest() {
        super(
                GitLabProjectProtectedPackagesCreateMinimumAccessLevelForDelete.class,
                GitLabProjectProtectedPackagesCreateMinimumAccessLevelForDelete::of,
                GitLabProjectProtectedPackagesCreateMinimumAccessLevelForDelete::value,
                "unknown-value");
    }
}
