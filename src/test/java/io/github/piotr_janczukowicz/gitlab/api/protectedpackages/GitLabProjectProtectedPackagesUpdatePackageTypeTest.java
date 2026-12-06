package io.github.piotr_janczukowicz.gitlab.api.protectedpackages;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectProtectedPackagesUpdatePackageTypeTest
        extends AbstractClosedStringEnumTest<GitLabProjectProtectedPackagesUpdatePackageType> {

    GitLabProjectProtectedPackagesUpdatePackageTypeTest() {
        super(
                GitLabProjectProtectedPackagesUpdatePackageType.class,
                GitLabProjectProtectedPackagesUpdatePackageType::of,
                GitLabProjectProtectedPackagesUpdatePackageType::value,
                "unknown-value");
    }
}
