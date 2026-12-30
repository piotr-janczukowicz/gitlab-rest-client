package io.github.piotr_janczukowicz.gitlab.api.databasemigrations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabDatabaseMigrationsCreateAdminMigrationsMarkDatabaseTest
        extends AbstractClosedStringEnumTest<GitLabDatabaseMigrationsCreateAdminMigrationsMarkDatabase> {

    GitLabDatabaseMigrationsCreateAdminMigrationsMarkDatabaseTest() {
        super(
                GitLabDatabaseMigrationsCreateAdminMigrationsMarkDatabase.class,
                GitLabDatabaseMigrationsCreateAdminMigrationsMarkDatabase::of,
                GitLabDatabaseMigrationsCreateAdminMigrationsMarkDatabase::value,
                "unknown-value");
    }
}
