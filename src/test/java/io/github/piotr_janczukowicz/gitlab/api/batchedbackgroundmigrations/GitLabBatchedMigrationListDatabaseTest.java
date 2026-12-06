package io.github.piotr_janczukowicz.gitlab.api.batchedbackgroundmigrations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabBatchedMigrationListDatabaseTest extends AbstractClosedStringEnumTest<GitLabBatchedMigrationListDatabase> {

    GitLabBatchedMigrationListDatabaseTest() {
        super(
                GitLabBatchedMigrationListDatabase.class,
                GitLabBatchedMigrationListDatabase::of,
                GitLabBatchedMigrationListDatabase::value,
                "unknown-value");
    }
}
