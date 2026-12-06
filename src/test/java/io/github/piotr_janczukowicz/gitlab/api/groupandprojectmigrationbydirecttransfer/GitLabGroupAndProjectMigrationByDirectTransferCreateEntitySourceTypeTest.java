package io.github.piotr_janczukowicz.gitlab.api.groupandprojectmigrationbydirecttransfer;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabGroupAndProjectMigrationByDirectTransferCreateEntitySourceTypeTest
        extends AbstractClosedStringEnumTest<GitLabGroupAndProjectMigrationByDirectTransferCreateEntitySourceType> {

    GitLabGroupAndProjectMigrationByDirectTransferCreateEntitySourceTypeTest() {
        super(
                GitLabGroupAndProjectMigrationByDirectTransferCreateEntitySourceType.class,
                GitLabGroupAndProjectMigrationByDirectTransferCreateEntitySourceType::of,
                GitLabGroupAndProjectMigrationByDirectTransferCreateEntitySourceType::value,
                "unknown-value");
    }
}
