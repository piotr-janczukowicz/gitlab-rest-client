package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabProjectImportEntityImportStatusTest
        extends AbstractOpenStringEnumTest<GitLabProjectImportEntityImportStatus> {

    GitLabProjectImportEntityImportStatusTest() {
        super(
                GitLabProjectImportEntityImportStatus.class,
                GitLabProjectImportEntityImportStatus::of,
                GitLabProjectImportEntityImportStatus::value,
                "unknown-value",
                GitLabProjectImportEntityImportStatus.UNRECOGNIZED);
    }
}
