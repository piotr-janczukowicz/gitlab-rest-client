package io.github.piotr_janczukowicz.gitlab.api.conanv1distributions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectConanV1DistributionsUpdateV1FilesPackageFileNameTest
        extends AbstractClosedStringEnumTest<GitLabProjectConanV1DistributionsUpdateV1FilesPackageFileName> {

    GitLabProjectConanV1DistributionsUpdateV1FilesPackageFileNameTest() {
        super(
                GitLabProjectConanV1DistributionsUpdateV1FilesPackageFileName.class,
                GitLabProjectConanV1DistributionsUpdateV1FilesPackageFileName::of,
                GitLabProjectConanV1DistributionsUpdateV1FilesPackageFileName::value,
                "unknown-value");
    }
}
