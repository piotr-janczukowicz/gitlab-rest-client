package io.github.piotr_janczukowicz.gitlab.api.nugetpackages;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectNugetPackagesGetQueryFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectNugetPackagesGetQueryFilter filter =
                GitLabProjectNugetPackagesGetQueryFilterBuilder.builder()
                        .q("q")
                        .skip(1)
                        .take(1)
                        .prerelease(true)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("q", "q"),
                        Map.entry("skip", "1"),
                        Map.entry("take", "1"),
                        Map.entry("prerelease", "true"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectNugetPackagesGetQueryFilter filter =
                GitLabProjectNugetPackagesGetQueryFilterBuilder.builder().q("q").build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("q", "q"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectNugetPackagesGetQueryFilter filter = GitLabProjectNugetPackagesGetQueryFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
