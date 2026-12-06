package io.github.piotr_janczukowicz.gitlab.api.batchedbackgroundmigrations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabBatchedBackgroundMigrationsResumeDatabaseTest
        extends AbstractClosedStringEnumTest<GitLabBatchedBackgroundMigrationsResumeDatabase> {

    GitLabBatchedBackgroundMigrationsResumeDatabaseTest() {
        super(
                GitLabBatchedBackgroundMigrationsResumeDatabase.class,
                GitLabBatchedBackgroundMigrationsResumeDatabase::of,
                GitLabBatchedBackgroundMigrationsResumeDatabase::value,
                "unknown-value");
    }
}
