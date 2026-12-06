package io.github.piotr_janczukowicz.gitlab.api.projectimportexport;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabProjectExportStatusExportStatusTest
        extends AbstractOpenStringEnumTest<GitLabProjectExportStatusExportStatus> {

    GitLabProjectExportStatusExportStatusTest() {
        super(
                GitLabProjectExportStatusExportStatus.class,
                GitLabProjectExportStatusExportStatus::of,
                GitLabProjectExportStatusExportStatus::value,
                "unknown-value",
                GitLabProjectExportStatusExportStatus.UNRECOGNIZED);
    }
}
