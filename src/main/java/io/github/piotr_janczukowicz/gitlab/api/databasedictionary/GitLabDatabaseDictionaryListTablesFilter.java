package io.github.piotr_janczukowicz.gitlab.api.databasedictionary;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDatabaseDictionaryListTablesFilter(
        @Nullable GitLabDatabaseDictionaryListTableSize tableSize) {
    public static GitLabDatabaseDictionaryListTablesFilter empty() {
        return GitLabDatabaseDictionaryListTablesFilterBuilder.builder().build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .value("table_size", tableSize, GitLabDatabaseDictionaryListTableSize::value)
                .build();
    }
}
