package io.github.piotr_janczukowicz.gitlab.api.databasedictionary;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.testsupport.enums.AbstractClosedStringEnumTest;

@UnitTest
class GitLabDatabaseDictionaryListTableSizeTest
        extends AbstractClosedStringEnumTest<GitLabDatabaseDictionaryListTableSize> {

    GitLabDatabaseDictionaryListTableSizeTest() {
        super(
                GitLabDatabaseDictionaryListTableSize.class,
                GitLabDatabaseDictionaryListTableSize::of,
                GitLabDatabaseDictionaryListTableSize::value,
                "unknown-value");
    }
}
