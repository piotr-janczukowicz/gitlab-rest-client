package io.github.piotr_janczukowicz.gitlab.api.databasedictionary;

import com.fasterxml.jackson.annotation.JsonInclude;
import java.util.List;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabDictionaryTable(
        @Nullable String tableName,
        @Nullable List<@Nullable String> featureCategories,
        @Nullable String tableSize) {}
