package io.github.piotr_janczukowicz.gitlab.api.conanv1distributions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectConanV1DistributionsAuthorizeV1FilesPackageFileNameTest
        extends AbstractClosedStringEnumTest<GitLabProjectConanV1DistributionsAuthorizeV1FilesPackageFileName> {

    GitLabProjectConanV1DistributionsAuthorizeV1FilesPackageFileNameTest() {
        super(
                GitLabProjectConanV1DistributionsAuthorizeV1FilesPackageFileName.class,
                GitLabProjectConanV1DistributionsAuthorizeV1FilesPackageFileName::of,
                GitLabProjectConanV1DistributionsAuthorizeV1FilesPackageFileName::value,
                "unknown-value");
    }
}
