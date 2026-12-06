package io.github.piotr_janczukowicz.gitlab.api.batchedbackgroundmigrations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractOpenStringEnumTest;

@UnitTest
class GitLabBatchedBackgroundMigrationStatusTest
        extends AbstractOpenStringEnumTest<GitLabBatchedBackgroundMigrationStatus> {

    GitLabBatchedBackgroundMigrationStatusTest() {
        super(
                GitLabBatchedBackgroundMigrationStatus.class,
                GitLabBatchedBackgroundMigrationStatus::of,
                GitLabBatchedBackgroundMigrationStatus::value,
                "unknown-value",
                GitLabBatchedBackgroundMigrationStatus.UNRECOGNIZED);
    }
}
