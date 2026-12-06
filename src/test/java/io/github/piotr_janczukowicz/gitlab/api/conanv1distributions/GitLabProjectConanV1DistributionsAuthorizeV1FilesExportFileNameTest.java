package io.github.piotr_janczukowicz.gitlab.api.conanv1distributions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectConanV1DistributionsAuthorizeV1FilesExportFileNameTest
        extends AbstractClosedStringEnumTest<GitLabProjectConanV1DistributionsAuthorizeV1FilesExportFileName> {

    GitLabProjectConanV1DistributionsAuthorizeV1FilesExportFileNameTest() {
        super(
                GitLabProjectConanV1DistributionsAuthorizeV1FilesExportFileName.class,
                GitLabProjectConanV1DistributionsAuthorizeV1FilesExportFileName::of,
                GitLabProjectConanV1DistributionsAuthorizeV1FilesExportFileName::value,
                "unknown-value");
    }
}
