package io.github.piotr_janczukowicz.gitlab.api.protectedpackages;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectProtectedPackagesUpdateMinimumAccessLevelForDeleteTest
        extends AbstractClosedStringEnumTest<GitLabProjectProtectedPackagesUpdateMinimumAccessLevelForDelete> {

    GitLabProjectProtectedPackagesUpdateMinimumAccessLevelForDeleteTest() {
        super(
                GitLabProjectProtectedPackagesUpdateMinimumAccessLevelForDelete.class,
                GitLabProjectProtectedPackagesUpdateMinimumAccessLevelForDelete::of,
                GitLabProjectProtectedPackagesUpdateMinimumAccessLevelForDelete::value,
                "unknown-value");
    }
}
