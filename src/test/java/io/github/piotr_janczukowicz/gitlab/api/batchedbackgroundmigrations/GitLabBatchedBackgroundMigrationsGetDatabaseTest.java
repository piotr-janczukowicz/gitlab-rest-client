package io.github.piotr_janczukowicz.gitlab.api.batchedbackgroundmigrations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabBatchedBackgroundMigrationsGetDatabaseTest
        extends AbstractClosedStringEnumTest<GitLabBatchedBackgroundMigrationsGetDatabase> {

    GitLabBatchedBackgroundMigrationsGetDatabaseTest() {
        super(
                GitLabBatchedBackgroundMigrationsGetDatabase.class,
                GitLabBatchedBackgroundMigrationsGetDatabase::of,
                GitLabBatchedBackgroundMigrationsGetDatabase::value,
                "unknown-value");
    }
}
