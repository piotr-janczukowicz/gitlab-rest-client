package io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupAndProjectMigrationByDirectTransferListEntitiesSortTest
        extends AbstractClosedStringEnumTest<GitLabGroupAndProjectMigrationByDirectTransferListEntitiesSort> {

    GitLabGroupAndProjectMigrationByDirectTransferListEntitiesSortTest() {
        super(
                GitLabGroupAndProjectMigrationByDirectTransferListEntitiesSort.class,
                GitLabGroupAndProjectMigrationByDirectTransferListEntitiesSort::of,
                GitLabGroupAndProjectMigrationByDirectTransferListEntitiesSort::value,
                "unknown-value");
    }
}
