package io.github.piotr_janczukowicz.gitlab.api.conanv1distributions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectConanV1DistributionsCallV1FilesPackageFileNameTest
        extends AbstractClosedStringEnumTest<GitLabProjectConanV1DistributionsCallV1FilesPackageFileName> {

    GitLabProjectConanV1DistributionsCallV1FilesPackageFileNameTest() {
        super(
                GitLabProjectConanV1DistributionsCallV1FilesPackageFileName.class,
                GitLabProjectConanV1DistributionsCallV1FilesPackageFileName::of,
                GitLabProjectConanV1DistributionsCallV1FilesPackageFileName::value,
                "unknown-value");
    }
}
