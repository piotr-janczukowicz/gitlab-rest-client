package io.github.piotr_janczukowicz.gitlab.api.conanv1distributions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectConanV1DistributionsUpdateProjectV1FilesPackageFileNameTest
        extends AbstractClosedStringEnumTest<GitLabProjectConanV1DistributionsUpdateProjectV1FilesPackageFileName> {

    GitLabProjectConanV1DistributionsUpdateProjectV1FilesPackageFileNameTest() {
        super(
                GitLabProjectConanV1DistributionsUpdateProjectV1FilesPackageFileName.class,
                GitLabProjectConanV1DistributionsUpdateProjectV1FilesPackageFileName::of,
                GitLabProjectConanV1DistributionsUpdateProjectV1FilesPackageFileName::value,
                "unknown-value");
    }
}
