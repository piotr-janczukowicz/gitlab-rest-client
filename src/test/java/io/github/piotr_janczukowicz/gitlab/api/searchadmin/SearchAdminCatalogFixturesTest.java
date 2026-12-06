package io.github.piotr_janczukowicz.gitlab.api.searchadmin;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class SearchAdminCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenSearchMigrationIsCopied() {
        final GitLabSearchMigration fixture = SearchAdminCatalogFixtures.searchMigration();

        assertThat(GitLabSearchMigrationBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
