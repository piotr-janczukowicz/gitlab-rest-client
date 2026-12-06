package io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupAndProjectMigrationByDirectTransferListEntitiesStatusTest
        extends AbstractClosedStringEnumTest<GitLabGroupAndProjectMigrationByDirectTransferListEntitiesStatus> {

    GitLabGroupAndProjectMigrationByDirectTransferListEntitiesStatusTest() {
        super(
                GitLabGroupAndProjectMigrationByDirectTransferListEntitiesStatus.class,
                GitLabGroupAndProjectMigrationByDirectTransferListEntitiesStatus::of,
                GitLabGroupAndProjectMigrationByDirectTransferListEntitiesStatus::value,
                "unknown-value");
    }
}
