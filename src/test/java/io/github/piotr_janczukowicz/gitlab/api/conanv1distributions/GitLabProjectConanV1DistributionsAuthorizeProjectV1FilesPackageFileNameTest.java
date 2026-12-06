package io.github.piotr_janczukowicz.gitlab.api.conanv1distributions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectConanV1DistributionsAuthorizeProjectV1FilesPackageFileNameTest
        extends AbstractClosedStringEnumTest<GitLabProjectConanV1DistributionsAuthorizeProjectV1FilesPackageFileName> {

    GitLabProjectConanV1DistributionsAuthorizeProjectV1FilesPackageFileNameTest() {
        super(
                GitLabProjectConanV1DistributionsAuthorizeProjectV1FilesPackageFileName.class,
                GitLabProjectConanV1DistributionsAuthorizeProjectV1FilesPackageFileName::of,
                GitLabProjectConanV1DistributionsAuthorizeProjectV1FilesPackageFileName::value,
                "unknown-value");
    }
}
