package io.github.piotr_janczukowicz.gitlab.api.databasedictionary;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import org.jspecify.annotations.Nullable;

@Generated
public final class GitLabDictionaryTableBuilder {

    private String tableName;
    private List<@Nullable String> featureCategories;
    private String tableSize;

    private GitLabDictionaryTableBuilder() {}

    public static GitLabDictionaryTableBuilder builder() {
        return new GitLabDictionaryTableBuilder();
    }

    public static GitLabDictionaryTableBuilder builder(final GitLabDictionaryTable from) {
        return new GitLabDictionaryTableBuilder()
                .tableName(from.tableName())
                .featureCategories(from.featureCategories())
                .tableSize(from.tableSize());
    }

    public GitLabDictionaryTableBuilder tableName(final String tableName) {
        this.tableName = tableName;
        return this;
    }

    public GitLabDictionaryTableBuilder featureCategories(final List<@Nullable String> featureCategories) {
        this.featureCategories = featureCategories;
        return this;
    }

    public GitLabDictionaryTableBuilder tableSize(final String tableSize) {
        this.tableSize = tableSize;
        return this;
    }

    public GitLabDictionaryTable build() {
        return new GitLabDictionaryTable(tableName, featureCategories, tableSize);
    }
}
