package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabBulkImportsExportBatchStatusStatusTest
        extends AbstractOpenStringEnumTest<GitLabBulkImportsExportBatchStatusStatus> {

    GitLabBulkImportsExportBatchStatusStatusTest() {
        super(
                GitLabBulkImportsExportBatchStatusStatus.class,
                GitLabBulkImportsExportBatchStatusStatus::of,
                GitLabBulkImportsExportBatchStatusStatus::value,
                "unknown-value",
                GitLabBulkImportsExportBatchStatusStatus.UNRECOGNIZED);
    }
}
