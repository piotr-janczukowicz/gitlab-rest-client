package io.github.piotr_janczukowicz.gitlab.rest.json;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.api.databasedictionary.GitLabDictionaryTable;
import io.github.piotr_janczukowicz.gitlab.test.BaseMappingTest;
import org.junit.jupiter.api.Test;

class GitLabDictionaryTableMappingTest extends BaseMappingTest {

    @Test
    void decode_shouldKeepTheNullItem_whenAFeatureCategoryIsNull() {
        final String json =
                "{\"table_name\":\"users\",\"feature_categories\":[\"database\",null],\"table_size\":\"small\"}";

        final GitLabDictionaryTable decoded = decodeText(json, GitLabDictionaryTable.class);

        assertThat(decoded.featureCategories()).containsExactly("database", null);
    }
}
