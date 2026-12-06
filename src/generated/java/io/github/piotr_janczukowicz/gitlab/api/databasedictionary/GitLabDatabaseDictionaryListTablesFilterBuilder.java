package io.github.piotr_janczukowicz.gitlab.api.databasedictionary;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabDatabaseDictionaryListTablesFilterBuilder {

    private GitLabDatabaseDictionaryListTableSize tableSize;

    private GitLabDatabaseDictionaryListTablesFilterBuilder() {}

    public static GitLabDatabaseDictionaryListTablesFilterBuilder builder() {
        return new GitLabDatabaseDictionaryListTablesFilterBuilder();
    }

    public static GitLabDatabaseDictionaryListTablesFilterBuilder builder(final GitLabDatabaseDictionaryListTablesFilter from) {
        return new GitLabDatabaseDictionaryListTablesFilterBuilder()
                .tableSize(from.tableSize());
    }

    public GitLabDatabaseDictionaryListTablesFilterBuilder tableSize(final GitLabDatabaseDictionaryListTableSize tableSize) {
        this.tableSize = tableSize;
        return this;
    }

    public GitLabDatabaseDictionaryListTablesFilter build() {
        return new GitLabDatabaseDictionaryListTablesFilter(tableSize);
    }
}
