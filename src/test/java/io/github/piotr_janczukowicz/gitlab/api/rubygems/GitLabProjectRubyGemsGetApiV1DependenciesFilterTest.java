package io.github.piotr_janczukowicz.gitlab.api.rubygems;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectRubyGemsGetApiV1DependenciesFilterTest {

    @Test
    void constructor_shouldCopyGems_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectRubyGemsGetApiV1DependenciesFilter value =
                GitLabProjectRubyGemsGetApiV1DependenciesFilterBuilder.builder(
                                GitLabProjectRubyGemsGetApiV1DependenciesFilterBuilder.builder()
                                        .gems(List.of("gem"))
                                        .build())
                        .gems(source)
                        .build();

        source.clear();

        assertThat(value.gems()).isEqualTo(List.of("item-0"));
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectRubyGemsGetApiV1DependenciesFilter filter =
                GitLabProjectRubyGemsGetApiV1DependenciesFilterBuilder.builder()
                        .gems(List.of("gem"))
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("gems", "gem"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectRubyGemsGetApiV1DependenciesFilter filter =
                GitLabProjectRubyGemsGetApiV1DependenciesFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }

    @Test
    void toQueryParameters_shouldJoinTheValues_whenGemsHasTwo() {
        final GitLabProjectRubyGemsGetApiV1DependenciesFilter filter =
                GitLabProjectRubyGemsGetApiV1DependenciesFilterBuilder.builder(
                                GitLabProjectRubyGemsGetApiV1DependenciesFilter.empty())
                        .gems(List.of("a", "b"))
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsEntry("gems", "a,b");
    }
}
