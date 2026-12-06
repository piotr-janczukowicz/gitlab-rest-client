package io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabBulkImportsEntityStatusTest extends AbstractOpenStringEnumTest<GitLabBulkImportsEntityStatus> {

    GitLabBulkImportsEntityStatusTest() {
        super(
                GitLabBulkImportsEntityStatus.class,
                GitLabBulkImportsEntityStatus::of,
                GitLabBulkImportsEntityStatus::value,
                "unknown-value",
                GitLabBulkImportsEntityStatus.UNRECOGNIZED);
    }
}
