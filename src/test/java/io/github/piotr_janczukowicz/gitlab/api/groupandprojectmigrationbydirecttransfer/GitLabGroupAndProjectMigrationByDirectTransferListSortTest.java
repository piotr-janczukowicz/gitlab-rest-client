package io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupAndProjectMigrationByDirectTransferListSortTest
        extends AbstractClosedStringEnumTest<GitLabGroupAndProjectMigrationByDirectTransferListSort> {

    GitLabGroupAndProjectMigrationByDirectTransferListSortTest() {
        super(
                GitLabGroupAndProjectMigrationByDirectTransferListSort.class,
                GitLabGroupAndProjectMigrationByDirectTransferListSort::of,
                GitLabGroupAndProjectMigrationByDirectTransferListSort::value,
                "unknown-value");
    }
}
