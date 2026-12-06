package io.github.piotr_janczukowicz.gitlab.api.databasemigrations;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabDatabaseMigrationsCreateDatabaseTest
        extends AbstractClosedStringEnumTest<GitLabDatabaseMigrationsCreateDatabase> {

    GitLabDatabaseMigrationsCreateDatabaseTest() {
        super(
                GitLabDatabaseMigrationsCreateDatabase.class,
                GitLabDatabaseMigrationsCreateDatabase::of,
                GitLabDatabaseMigrationsCreateDatabase::value,
                "unknown-value");
    }
}
