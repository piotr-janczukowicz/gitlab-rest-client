package io.github.piotr_janczukowicz.gitlab.api.databasemigrations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabDatabaseMigrationsCreateClickhouseMigrationsMarkDatabaseTest
        extends AbstractClosedStringEnumTest<GitLabDatabaseMigrationsCreateClickhouseMigrationsMarkDatabase> {

    GitLabDatabaseMigrationsCreateClickhouseMigrationsMarkDatabaseTest() {
        super(
                GitLabDatabaseMigrationsCreateClickhouseMigrationsMarkDatabase.class,
                GitLabDatabaseMigrationsCreateClickhouseMigrationsMarkDatabase::of,
                GitLabDatabaseMigrationsCreateClickhouseMigrationsMarkDatabase::value,
                "unknown-value");
    }
}
