package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabBulkImportsExportStatusStatusTest extends AbstractOpenStringEnumTest<GitLabBulkImportsExportStatusStatus> {

    GitLabBulkImportsExportStatusStatusTest() {
        super(
                GitLabBulkImportsExportStatusStatus.class,
                GitLabBulkImportsExportStatusStatus::of,
                GitLabBulkImportsExportStatusStatus::value,
                "unknown-value",
                GitLabBulkImportsExportStatusStatus.UNRECOGNIZED);
    }
}
