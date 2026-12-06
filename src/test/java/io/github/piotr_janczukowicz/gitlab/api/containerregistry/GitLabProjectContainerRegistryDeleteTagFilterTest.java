package io.github.piotr_janczukowicz.gitlab.api.containerregistry;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectContainerRegistryDeleteTagFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectContainerRegistryDeleteTagFilter filter =
                GitLabProjectContainerRegistryDeleteTagFilterBuilder.builder()
                        .nameRegexDelete("name_regex_delete")
                        .nameRegex("name_regex")
                        .nameRegexKeep("name_regex_keep")
                        .keepN(1)
                        .olderThan("older_than")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("name_regex_delete", "name_regex_delete"),
                        Map.entry("name_regex", "name_regex"),
                        Map.entry("name_regex_keep", "name_regex_keep"),
                        Map.entry("keep_n", "1"),
                        Map.entry("older_than", "older_than"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectContainerRegistryDeleteTagFilter filter =
                GitLabProjectContainerRegistryDeleteTagFilterBuilder.builder()
                        .nameRegexDelete("name_regex_delete")
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("name_regex_delete", "name_regex_delete"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectContainerRegistryDeleteTagFilter filter =
                GitLabProjectContainerRegistryDeleteTagFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
