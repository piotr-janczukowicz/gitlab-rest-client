package io.github.piotr_janczukowicz.gitlab.api.databasedictionary;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabDatabaseDictionaryListTablesFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabDatabaseDictionaryListTablesFilter filter =
                GitLabDatabaseDictionaryListTablesFilterBuilder.builder()
                        .tableSize(GitLabDatabaseDictionaryListTableSize.SMALL)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("table_size", "small"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabDatabaseDictionaryListTablesFilter filter = GitLabDatabaseDictionaryListTablesFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
