package io.github.piotr_janczukowicz.gitlab.api.batchedbackgroundmigrations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabBatchedBackgroundMigrationsPauseDatabaseTest
        extends AbstractClosedStringEnumTest<GitLabBatchedBackgroundMigrationsPauseDatabase> {

    GitLabBatchedBackgroundMigrationsPauseDatabaseTest() {
        super(
                GitLabBatchedBackgroundMigrationsPauseDatabase.class,
                GitLabBatchedBackgroundMigrationsPauseDatabase::of,
                GitLabBatchedBackgroundMigrationsPauseDatabase::value,
                "unknown-value");
    }
}
