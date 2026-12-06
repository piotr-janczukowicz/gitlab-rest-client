package io.github.piotr_janczukowicz.gitlab.api.migrations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabMigrationsCallPendingDatabaseTest
        extends AbstractClosedStringEnumTest<GitLabMigrationsCallPendingDatabase> {

    GitLabMigrationsCallPendingDatabaseTest() {
        super(
                GitLabMigrationsCallPendingDatabase.class,
                GitLabMigrationsCallPendingDatabase::of,
                GitLabMigrationsCallPendingDatabase::value,
                "unknown-value");
    }
}
