package io.github.piotr_janczukowicz.gitlab.api.cicatalog;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabCiCatalogListBundledComponentsFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabCiCatalogListBundledComponentsFilter filter =
                GitLabCiCatalogListBundledComponentsFilterBuilder.builder()
                        .cursor("cursor")
                        .orderBy(GitLabCiCatalogListBundledComponentsOrderBy.ID)
                        .sort(GitLabCiCatalogListBundledComponentsSort.ASC)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(Map.entry("cursor", "cursor"), Map.entry("order_by", "id"), Map.entry("sort", "asc"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabCiCatalogListBundledComponentsFilter filter =
                GitLabCiCatalogListBundledComponentsFilterBuilder.builder()
                        .cursor("cursor")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("cursor", "cursor"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabCiCatalogListBundledComponentsFilter filter = GitLabCiCatalogListBundledComponentsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
