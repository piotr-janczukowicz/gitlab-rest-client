package io.github.piotr_janczukowicz.gitlab.api.protectedpackages;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectProtectedPackagesCreatePackageTypeTest
        extends AbstractClosedStringEnumTest<GitLabProjectProtectedPackagesCreatePackageType> {

    GitLabProjectProtectedPackagesCreatePackageTypeTest() {
        super(
                GitLabProjectProtectedPackagesCreatePackageType.class,
                GitLabProjectProtectedPackagesCreatePackageType::of,
                GitLabProjectProtectedPackagesCreatePackageType::value,
                "unknown-value");
    }
}
