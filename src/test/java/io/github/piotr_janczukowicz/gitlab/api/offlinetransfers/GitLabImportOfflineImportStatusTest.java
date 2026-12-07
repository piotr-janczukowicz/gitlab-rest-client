package io.github.piotr_janczukowicz.gitlab.api.offlinetransfers;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabImportOfflineImportStatusTest extends AbstractOpenStringEnumTest<GitLabImportOfflineImportStatus> {

    GitLabImportOfflineImportStatusTest() {
        super(
                GitLabImportOfflineImportStatus.class,
                GitLabImportOfflineImportStatus::of,
                GitLabImportOfflineImportStatus::value,
                "unknown-value",
                GitLabImportOfflineImportStatus.UNRECOGNIZED);
    }
}
