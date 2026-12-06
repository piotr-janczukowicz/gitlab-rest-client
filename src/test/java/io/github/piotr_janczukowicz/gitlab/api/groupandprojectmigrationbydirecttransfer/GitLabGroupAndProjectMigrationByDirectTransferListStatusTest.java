package io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupAndProjectMigrationByDirectTransferListStatusTest
        extends AbstractClosedStringEnumTest<GitLabGroupAndProjectMigrationByDirectTransferListStatus> {

    GitLabGroupAndProjectMigrationByDirectTransferListStatusTest() {
        super(
                GitLabGroupAndProjectMigrationByDirectTransferListStatus.class,
                GitLabGroupAndProjectMigrationByDirectTransferListStatus::of,
                GitLabGroupAndProjectMigrationByDirectTransferListStatus::value,
                "unknown-value");
    }
}
