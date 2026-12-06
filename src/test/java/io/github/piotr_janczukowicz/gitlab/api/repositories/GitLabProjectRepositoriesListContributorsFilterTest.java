package io.github.piotr_janczukowicz.gitlab.api.repositories;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectRepositoriesListContributorsFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectRepositoriesListContributorsFilter filter =
                GitLabProjectRepositoriesListContributorsFilterBuilder.builder()
                        .ref("ref")
                        .orderBy(GitLabProjectRepositoriesListContributorsOrderBy.EMAIL)
                        .sort(GitLabProjectRepositoriesListContributorsSort.ASC)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(Map.entry("ref", "ref"), Map.entry("order_by", "email"), Map.entry("sort", "asc"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectRepositoriesListContributorsFilter filter =
                GitLabProjectRepositoriesListContributorsFilterBuilder.builder()
                        .ref("ref")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("ref", "ref"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectRepositoriesListContributorsFilter filter =
                GitLabProjectRepositoriesListContributorsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
