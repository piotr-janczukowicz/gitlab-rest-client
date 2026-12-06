package io.github.piotr_janczukowicz.gitlab.api.databasedictionary;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabDatabaseDictionaryListTablesDatabaseNameTest
        extends AbstractClosedStringEnumTest<GitLabDatabaseDictionaryListTablesDatabaseName> {

    GitLabDatabaseDictionaryListTablesDatabaseNameTest() {
        super(
                GitLabDatabaseDictionaryListTablesDatabaseName.class,
                GitLabDatabaseDictionaryListTablesDatabaseName::of,
                GitLabDatabaseDictionaryListTablesDatabaseName::value,
                "unknown-value");
    }
}
