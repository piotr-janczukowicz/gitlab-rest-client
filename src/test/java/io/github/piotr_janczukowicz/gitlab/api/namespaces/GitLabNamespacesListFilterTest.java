package io.github.piotr_janczukowicz.gitlab.api.namespaces;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabNamespacesListFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabNamespacesListFilter filter = GitLabNamespacesListFilterBuilder.builder()
                .search("search")
                .ownedOnly(true)
                .topLevelOnly(true)
                .fullPathSearch(true)
                .requestedHostedPlan("requested_hosted_plan")
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("search", "search"),
                        Map.entry("owned_only", "true"),
                        Map.entry("top_level_only", "true"),
                        Map.entry("full_path_search", "true"),
                        Map.entry("requested_hosted_plan", "requested_hosted_plan"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabNamespacesListFilter filter =
                GitLabNamespacesListFilterBuilder.builder().search("search").build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("search", "search"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabNamespacesListFilter filter = GitLabNamespacesListFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
