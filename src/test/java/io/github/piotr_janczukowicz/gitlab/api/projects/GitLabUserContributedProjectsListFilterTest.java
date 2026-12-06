package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUserContributedProjectsListFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabUserContributedProjectsListFilter filter = GitLabUserContributedProjectsListFilterBuilder.builder()
                .orderBy(GitLabUserContributedProjectsListOrderBy.ID)
                .sort(GitLabUserContributedProjectsListSort.ASC)
                .simple(true)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(Map.entry("order_by", "id"), Map.entry("sort", "asc"), Map.entry("simple", "true"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabUserContributedProjectsListFilter filter = GitLabUserContributedProjectsListFilterBuilder.builder()
                .orderBy(GitLabUserContributedProjectsListOrderBy.ID)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("order_by", "id"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabUserContributedProjectsListFilter filter = GitLabUserContributedProjectsListFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
