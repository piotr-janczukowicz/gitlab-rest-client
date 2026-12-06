package io.github.piotr_janczukowicz.gitlab.api.conanv1distributions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectConanV1DistributionsCallProjectV1FilesExportFileNameTest
        extends AbstractClosedStringEnumTest<GitLabProjectConanV1DistributionsCallProjectV1FilesExportFileName> {

    GitLabProjectConanV1DistributionsCallProjectV1FilesExportFileNameTest() {
        super(
                GitLabProjectConanV1DistributionsCallProjectV1FilesExportFileName.class,
                GitLabProjectConanV1DistributionsCallProjectV1FilesExportFileName::of,
                GitLabProjectConanV1DistributionsCallProjectV1FilesExportFileName::value,
                "unknown-value");
    }
}
