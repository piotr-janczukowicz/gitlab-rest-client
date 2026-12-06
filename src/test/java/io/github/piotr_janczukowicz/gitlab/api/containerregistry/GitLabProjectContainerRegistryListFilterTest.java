package io.github.piotr_janczukowicz.gitlab.api.containerregistry;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectContainerRegistryListFilterTest {

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectContainerRegistryListFilter filter =
                GitLabProjectContainerRegistryListFilterBuilder.builder()
                        .tags(true)
                        .tagsCount(true)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("tags", "true"), Map.entry("tags_count", "true"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectContainerRegistryListFilter filter =
                GitLabProjectContainerRegistryListFilterBuilder.builder()
                        .tags(true)
                        .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("tags", "true"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectContainerRegistryListFilter filter = GitLabProjectContainerRegistryListFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }
}
