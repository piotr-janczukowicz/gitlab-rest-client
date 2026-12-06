package io.github.piotr_janczukowicz.gitlab.api.databasedictionary;

import java.util.List;

public final class DatabaseDictionaryCatalogFixtures {

    private DatabaseDictionaryCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabDatabaseDictionaryListTablesFilter databaseDictionaryListTablesFilter() {
        return GitLabDatabaseDictionaryListTablesFilterBuilder.builder()
                .tableSize(GitLabDatabaseDictionaryListTableSize.SMALL)
                .build();
    }

    public static GitLabDictionaryTable dictionaryTable() {
        return GitLabDictionaryTableBuilder.builder()
                .tableName("users")
                .featureCategories(List.of("database"))
                .tableSize("small")
                .build();
    }
}
