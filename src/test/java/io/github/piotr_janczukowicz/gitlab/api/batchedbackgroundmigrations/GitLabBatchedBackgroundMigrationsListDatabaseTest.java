package io.github.piotr_janczukowicz.gitlab.api.batchedbackgroundmigrations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabBatchedBackgroundMigrationsListDatabaseTest
        extends AbstractClosedStringEnumTest<GitLabBatchedBackgroundMigrationsListDatabase> {

    GitLabBatchedBackgroundMigrationsListDatabaseTest() {
        super(
                GitLabBatchedBackgroundMigrationsListDatabase.class,
                GitLabBatchedBackgroundMigrationsListDatabase::of,
                GitLabBatchedBackgroundMigrationsListDatabase::value,
                "unknown-value");
    }
}
