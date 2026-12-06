package io.github.piotr_janczukowicz.gitlab.api.databasedictionary;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabDatabaseDictionaryGetDictionaryTableDatabaseNameTest
        extends AbstractClosedStringEnumTest<GitLabDatabaseDictionaryGetDictionaryTableDatabaseName> {

    GitLabDatabaseDictionaryGetDictionaryTableDatabaseNameTest() {
        super(
                GitLabDatabaseDictionaryGetDictionaryTableDatabaseName.class,
                GitLabDatabaseDictionaryGetDictionaryTableDatabaseName::of,
                GitLabDatabaseDictionaryGetDictionaryTableDatabaseName::value,
                "unknown-value");
    }
}
