package io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabBulkImportEntityListStatusTest extends AbstractClosedStringEnumTest<GitLabBulkImportEntityListStatus> {

    GitLabBulkImportEntityListStatusTest() {
        super(
                GitLabBulkImportEntityListStatus.class,
                GitLabBulkImportEntityListStatus::of,
                GitLabBulkImportEntityListStatus::value,
                "unknown-value");
    }
}
