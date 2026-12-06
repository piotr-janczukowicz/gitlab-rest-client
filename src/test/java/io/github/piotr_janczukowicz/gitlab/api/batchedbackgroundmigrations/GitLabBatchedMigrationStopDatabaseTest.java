package io.github.piotr_janczukowicz.gitlab.api.batchedbackgroundmigrations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabBatchedMigrationStopDatabaseTest extends AbstractClosedStringEnumTest<GitLabBatchedMigrationStopDatabase> {

    GitLabBatchedMigrationStopDatabaseTest() {
        super(
                GitLabBatchedMigrationStopDatabase.class,
                GitLabBatchedMigrationStopDatabase::of,
                GitLabBatchedMigrationStopDatabase::value,
                "unknown-value");
    }
}
