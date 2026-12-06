package io.github.piotr_janczukowicz.gitlab.api.batchedbackgroundmigrations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabBatchedMigrationRestartDatabaseTest
        extends AbstractClosedStringEnumTest<GitLabBatchedMigrationRestartDatabase> {

    GitLabBatchedMigrationRestartDatabaseTest() {
        super(
                GitLabBatchedMigrationRestartDatabase.class,
                GitLabBatchedMigrationRestartDatabase::of,
                GitLabBatchedMigrationRestartDatabase::value,
                "unknown-value");
    }
}
