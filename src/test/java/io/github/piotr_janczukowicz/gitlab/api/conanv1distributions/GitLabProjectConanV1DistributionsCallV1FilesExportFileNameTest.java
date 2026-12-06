package io.github.piotr_janczukowicz.gitlab.api.conanv1distributions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectConanV1DistributionsCallV1FilesExportFileNameTest
        extends AbstractClosedStringEnumTest<GitLabProjectConanV1DistributionsCallV1FilesExportFileName> {

    GitLabProjectConanV1DistributionsCallV1FilesExportFileNameTest() {
        super(
                GitLabProjectConanV1DistributionsCallV1FilesExportFileName.class,
                GitLabProjectConanV1DistributionsCallV1FilesExportFileName::of,
                GitLabProjectConanV1DistributionsCallV1FilesExportFileName::value,
                "unknown-value");
    }
}
