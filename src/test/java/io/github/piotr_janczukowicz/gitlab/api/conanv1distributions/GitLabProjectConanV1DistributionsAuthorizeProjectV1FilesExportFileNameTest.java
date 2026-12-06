package io.github.piotr_janczukowicz.gitlab.api.conanv1distributions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectConanV1DistributionsAuthorizeProjectV1FilesExportFileNameTest
        extends AbstractClosedStringEnumTest<GitLabProjectConanV1DistributionsAuthorizeProjectV1FilesExportFileName> {

    GitLabProjectConanV1DistributionsAuthorizeProjectV1FilesExportFileNameTest() {
        super(
                GitLabProjectConanV1DistributionsAuthorizeProjectV1FilesExportFileName.class,
                GitLabProjectConanV1DistributionsAuthorizeProjectV1FilesExportFileName::of,
                GitLabProjectConanV1DistributionsAuthorizeProjectV1FilesExportFileName::value,
                "unknown-value");
    }
}
