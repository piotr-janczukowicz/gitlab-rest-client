package io.github.piotr_janczukowicz.gitlab.api.grouplabels;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupLabelsListFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabGroupLabelsListFilter filter = GitLabGroupLabelsListFilterBuilder.builder()
                .withCounts(true)
                .includeAncestorGroups(true)
                .includeDescendantGroups(true)
                .onlyGroupLabels(true)
                .search("search")
                .archived(true)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("with_counts", "true"),
                        Map.entry("include_ancestor_groups", "true"),
                        Map.entry("include_descendant_groups", "true"),
                        Map.entry("only_group_labels", "true"),
                        Map.entry("search", "search"),
                        Map.entry("archived", "true"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabGroupLabelsListFilter filter =
                GitLabGroupLabelsListFilterBuilder.builder().withCounts(true).build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("with_counts", "true"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabGroupLabelsListFilter filter = GitLabGroupLabelsListFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
