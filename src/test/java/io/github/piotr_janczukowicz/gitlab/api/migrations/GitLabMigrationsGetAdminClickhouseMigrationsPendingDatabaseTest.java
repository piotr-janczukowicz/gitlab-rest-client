package io.github.piotr_janczukowicz.gitlab.api.migrations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabMigrationsGetAdminClickhouseMigrationsPendingDatabaseTest
        extends AbstractClosedStringEnumTest<GitLabMigrationsGetAdminClickhouseMigrationsPendingDatabase> {

    GitLabMigrationsGetAdminClickhouseMigrationsPendingDatabaseTest() {
        super(
                GitLabMigrationsGetAdminClickhouseMigrationsPendingDatabase.class,
                GitLabMigrationsGetAdminClickhouseMigrationsPendingDatabase::of,
                GitLabMigrationsGetAdminClickhouseMigrationsPendingDatabase::value,
                "unknown-value");
    }
}
