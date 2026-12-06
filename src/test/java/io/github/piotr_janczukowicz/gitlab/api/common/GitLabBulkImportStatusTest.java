package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabBulkImportStatusTest extends AbstractOpenStringEnumTest<GitLabBulkImportStatus> {

    GitLabBulkImportStatusTest() {
        super(
                GitLabBulkImportStatus.class,
                GitLabBulkImportStatus::of,
                GitLabBulkImportStatus::value,
                "unknown-value",
                GitLabBulkImportStatus.UNRECOGNIZED);
    }
}
