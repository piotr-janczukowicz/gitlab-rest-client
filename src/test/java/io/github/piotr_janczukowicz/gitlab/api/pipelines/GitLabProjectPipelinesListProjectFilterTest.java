package io.github.piotr_janczukowicz.gitlab.api.pipelines;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabPipelineStatus;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabProjectPipelinesListProjectFilterTest {

    @Test
    void constructor_shouldCopyIids_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabProjectPipelinesListProjectFilter value = GitLabProjectPipelinesListProjectFilterBuilder.builder(
                        GitLabProjectPipelinesListProjectFilterBuilder.builder()
                                .scope(GitLabProjectPipelinesListProjectScope.RUNNING)
                                .status(GitLabPipelineStatus.CREATED)
                                .ref("ref")
                                .sha("sha")
                                .yamlErrors(true)
                                .username("username")
                                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                .orderBy(GitLabProjectPipelinesListProjectOrderBy.ID)
                                .sort(GitLabProjectPipelinesListProjectSort.ASC)
                                .source(GitLabProjectPipelinesListProjectSource.UNKNOWN)
                                .name("name")
                                .iids(List.of(3_000_000_000L))
                                .ids(List.of(3_000_000_000L))
                                .build())
                .iids(source)
                .build();

        source.clear();

        assertThat(value.iids()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopyIds_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabProjectPipelinesListProjectFilter value = GitLabProjectPipelinesListProjectFilterBuilder.builder(
                        GitLabProjectPipelinesListProjectFilterBuilder.builder()
                                .scope(GitLabProjectPipelinesListProjectScope.RUNNING)
                                .status(GitLabPipelineStatus.CREATED)
                                .ref("ref")
                                .sha("sha")
                                .yamlErrors(true)
                                .username("username")
                                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                .orderBy(GitLabProjectPipelinesListProjectOrderBy.ID)
                                .sort(GitLabProjectPipelinesListProjectSort.ASC)
                                .source(GitLabProjectPipelinesListProjectSource.UNKNOWN)
                                .name("name")
                                .iids(List.of(3_000_000_000L))
                                .ids(List.of(3_000_000_000L))
                                .build())
                .ids(source)
                .build();

        source.clear();

        assertThat(value.ids()).isEqualTo(List.of(1L));
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabProjectPipelinesListProjectFilter filter = GitLabProjectPipelinesListProjectFilterBuilder.builder()
                .scope(GitLabProjectPipelinesListProjectScope.RUNNING)
                .status(GitLabPipelineStatus.CREATED)
                .ref("ref")
                .sha("sha")
                .yamlErrors(true)
                .username("username")
                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .orderBy(GitLabProjectPipelinesListProjectOrderBy.ID)
                .sort(GitLabProjectPipelinesListProjectSort.ASC)
                .source(GitLabProjectPipelinesListProjectSource.UNKNOWN)
                .name("name")
                .iids(List.of(3_000_000_000L))
                .ids(List.of(3_000_000_000L))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("scope", "running"),
                        Map.entry("status", "created"),
                        Map.entry("ref", "ref"),
                        Map.entry("sha", "sha"),
                        Map.entry("yaml_errors", "true"),
                        Map.entry("username", "username"),
                        Map.entry("updated_before", "2026-01-01T00:00:00Z"),
                        Map.entry("updated_after", "2026-01-01T00:00:00Z"),
                        Map.entry("created_before", "2026-01-01T00:00:00Z"),
                        Map.entry("created_after", "2026-01-01T00:00:00Z"),
                        Map.entry("order_by", "id"),
                        Map.entry("sort", "asc"),
                        Map.entry("source", "unknown"),
                        Map.entry("name", "name"),
                        Map.entry("iids", "3000000000"),
                        Map.entry("ids", "3000000000"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabProjectPipelinesListProjectFilter filter = GitLabProjectPipelinesListProjectFilterBuilder.builder()
                .scope(GitLabProjectPipelinesListProjectScope.RUNNING)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("scope", "running"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabProjectPipelinesListProjectFilter filter = GitLabProjectPipelinesListProjectFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }

    @Test
    void toQueryParameters_shouldJoinTheValues_whenIidsHasTwo() {
        final GitLabProjectPipelinesListProjectFilter filter = GitLabProjectPipelinesListProjectFilterBuilder.builder(
                        GitLabProjectPipelinesListProjectFilter.empty())
                .iids(List.of(1L, 2L))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsEntry("iids", "1,2");
    }

    @Test
    void toQueryParameters_shouldJoinTheValues_whenIdsHasTwo() {
        final GitLabProjectPipelinesListProjectFilter filter = GitLabProjectPipelinesListProjectFilterBuilder.builder(
                        GitLabProjectPipelinesListProjectFilter.empty())
                .ids(List.of(1L, 2L))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsEntry("ids", "1,2");
    }
}
