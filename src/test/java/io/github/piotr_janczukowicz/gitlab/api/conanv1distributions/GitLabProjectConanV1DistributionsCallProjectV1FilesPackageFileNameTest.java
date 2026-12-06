package io.github.piotr_janczukowicz.gitlab.api.conanv1distributions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectConanV1DistributionsCallProjectV1FilesPackageFileNameTest
        extends AbstractClosedStringEnumTest<GitLabProjectConanV1DistributionsCallProjectV1FilesPackageFileName> {

    GitLabProjectConanV1DistributionsCallProjectV1FilesPackageFileNameTest() {
        super(
                GitLabProjectConanV1DistributionsCallProjectV1FilesPackageFileName.class,
                GitLabProjectConanV1DistributionsCallProjectV1FilesPackageFileName::of,
                GitLabProjectConanV1DistributionsCallProjectV1FilesPackageFileName::value,
                "unknown-value");
    }
}
