package io.github.piotr_janczukowicz.gitlab.api.jobs;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectJobsListPipelinesJobsFilterTest {

    @Test
    void constructor_shouldCopyScope_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabProjectJobsListPipelinesJobsFilter value = GitLabProjectJobsListPipelinesJobsFilterBuilder.builder(
                        GitLabProjectJobsListPipelinesJobsFilterBuilder.builder()
                                .includeRetried(true)
                                .scope(List.of("created"))
                                .build())
                .scope(source)
                .build();

        source.clear();

        assertThat(value.scope()).isEqualTo(List.of("item-0"));
    }

    @Test
    void toQueryValues_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectJobsListPipelinesJobsFilter filter =
                GitLabProjectJobsListPipelinesJobsFilterBuilder.builder()
                        .includeRetried(true)
                        .scope(List.of("created"))
                        .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query)
                .containsExactly(
                        Map.entry("include_retried", List.of("true")), Map.entry("scope[]", List.of("created")));
    }

    @Test
    void toQueryValues_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectJobsListPipelinesJobsFilter filter =
                GitLabProjectJobsListPipelinesJobsFilterBuilder.builder()
                        .includeRetried(true)
                        .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsExactly(Map.entry("include_retried", List.of("true")));
    }

    @Test
    void toQueryValues_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectJobsListPipelinesJobsFilter filter = GitLabProjectJobsListPipelinesJobsFilter.empty();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).isEmpty();
    }

    @Test
    void toQueryValues_shouldSendEachValue_whenScopeHasTwo() {
        final GitLabProjectJobsListPipelinesJobsFilter filter = GitLabProjectJobsListPipelinesJobsFilterBuilder.builder(
                        GitLabProjectJobsListPipelinesJobsFilter.empty())
                .scope(List.of("a", "b"))
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsEntry("scope[]", List.of("a", "b"));
    }
}
