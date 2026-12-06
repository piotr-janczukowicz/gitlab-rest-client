package io.github.piotr_janczukowicz.gitlab.api.batchedbackgroundmigrations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabBatchedMigrationGetDatabaseTest extends AbstractClosedStringEnumTest<GitLabBatchedMigrationGetDatabase> {

    GitLabBatchedMigrationGetDatabaseTest() {
        super(
                GitLabBatchedMigrationGetDatabase.class,
                GitLabBatchedMigrationGetDatabase::of,
                GitLabBatchedMigrationGetDatabase::value,
                "unknown-value");
    }
}
