package io.github.piotr_janczukowicz.gitlab.api.conanv1distributions;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabProjectConanV1DistributionsUpdateProjectV1FilesExportFileNameTest
        extends AbstractClosedStringEnumTest<GitLabProjectConanV1DistributionsUpdateProjectV1FilesExportFileName> {

    GitLabProjectConanV1DistributionsUpdateProjectV1FilesExportFileNameTest() {
        super(
                GitLabProjectConanV1DistributionsUpdateProjectV1FilesExportFileName.class,
                GitLabProjectConanV1DistributionsUpdateProjectV1FilesExportFileName::of,
                GitLabProjectConanV1DistributionsUpdateProjectV1FilesExportFileName::value,
                "unknown-value");
    }
}
