package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabImportOfflineExportStatusTest extends AbstractOpenStringEnumTest<GitLabImportOfflineExportStatus> {

    GitLabImportOfflineExportStatusTest() {
        super(
                GitLabImportOfflineExportStatus.class,
                GitLabImportOfflineExportStatus::of,
                GitLabImportOfflineExportStatus::value,
                "unknown-value",
                GitLabImportOfflineExportStatus.UNRECOGNIZED);
    }
}
