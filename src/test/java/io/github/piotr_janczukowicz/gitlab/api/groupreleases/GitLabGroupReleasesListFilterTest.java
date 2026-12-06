package io.github.piotr_janczukowicz.gitlab.api.groupreleases;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupReleasesListFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabGroupReleasesListFilter filter = GitLabGroupReleasesListFilterBuilder.builder()
                .sort(GitLabGroupReleasesListSort.ASC)
                .simple(true)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("sort", "asc"), Map.entry("simple", "true"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabGroupReleasesListFilter filter = GitLabGroupReleasesListFilterBuilder.builder()
                .sort(GitLabGroupReleasesListSort.ASC)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("sort", "asc"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabGroupReleasesListFilter filter = GitLabGroupReleasesListFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
