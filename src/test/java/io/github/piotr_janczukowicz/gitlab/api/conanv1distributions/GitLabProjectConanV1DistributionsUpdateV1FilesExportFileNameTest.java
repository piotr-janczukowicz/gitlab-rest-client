package io.github.piotr_janczukowicz.gitlab.api.conanv1distributions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectConanV1DistributionsUpdateV1FilesExportFileNameTest
        extends AbstractClosedStringEnumTest<GitLabProjectConanV1DistributionsUpdateV1FilesExportFileName> {

    GitLabProjectConanV1DistributionsUpdateV1FilesExportFileNameTest() {
        super(
                GitLabProjectConanV1DistributionsUpdateV1FilesExportFileName.class,
                GitLabProjectConanV1DistributionsUpdateV1FilesExportFileName::of,
                GitLabProjectConanV1DistributionsUpdateV1FilesExportFileName::value,
                "unknown-value");
    }
}
