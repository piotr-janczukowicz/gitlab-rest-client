package io.github.piotr_janczukowicz.gitlab.api.databasedictionary;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class DatabaseDictionaryCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenDatabaseDictionaryListTablesFilterIsCopied() {
        final GitLabDatabaseDictionaryListTablesFilter fixture =
                DatabaseDictionaryCatalogFixtures.databaseDictionaryListTablesFilter();

        assertThat(GitLabDatabaseDictionaryListTablesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenDictionaryTableIsCopied() {
        final GitLabDictionaryTable fixture = DatabaseDictionaryCatalogFixtures.dictionaryTable();

        assertThat(GitLabDictionaryTableBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
