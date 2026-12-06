package io.github.piotr_janczukowicz.gitlab.api.projects;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabUserStarredProjectsListFilterTest {

    @Test
    void constructor_shouldCopyTopic_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabUserStarredProjectsListFilter value = GitLabUserStarredProjectsListFilterBuilder.builder(
                        GitLabUserStarredProjectsListFilterBuilder.builder()
                                .orderBy(GitLabUserStarredProjectsListOrderBy.ID)
                                .sort(GitLabUserStarredProjectsListSort.ASC)
                                .archived(true)
                                .visibility(GitLabVisibility.PRIVATE)
                                .search("search")
                                .searchNamespaces(true)
                                .owned(true)
                                .starred(true)
                                .imported(true)
                                .membership(true)
                                .withIssuesEnabled(true)
                                .withMergeRequestsEnabled(true)
                                .withProgrammingLanguage("with_programming_language")
                                .minAccessLevel(GitLabUserStarredProjectsListMinAccessLevel.GUEST)
                                .idAfter(1)
                                .idBefore(1)
                                .lastActivityAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                .lastActivityBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                .repositoryStorage("repository_storage")
                                .topic(List.of("topic"))
                                .topicId(3_000_000_000L)
                                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                .includePendingDelete(true)
                                .markedForDeletionOn(LocalDate.parse("2026-01-01"))
                                .active(true)
                                .wikiChecksumFailed(true)
                                .repositoryChecksumFailed(true)
                                .includeHidden(true)
                                .simple(true)
                                .statistics(true)
                                .withCustomAttributes(true)
                                .customAttributes(Map.of("key", "value"))
                                .build())
                .topic(source)
                .build();

        source.clear();

        assertThat(value.topic()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldLeaveCustomAttributesNull_whenCustomAttributesIsNull() {
        final GitLabUserStarredProjectsListFilter value = GitLabUserStarredProjectsListFilterBuilder.builder(
                        GitLabUserStarredProjectsListFilterBuilder.builder()
                                .orderBy(GitLabUserStarredProjectsListOrderBy.ID)
                                .sort(GitLabUserStarredProjectsListSort.ASC)
                                .archived(true)
                                .visibility(GitLabVisibility.PRIVATE)
                                .search("search")
                                .searchNamespaces(true)
                                .owned(true)
                                .starred(true)
                                .imported(true)
                                .membership(true)
                                .withIssuesEnabled(true)
                                .withMergeRequestsEnabled(true)
                                .withProgrammingLanguage("with_programming_language")
                                .minAccessLevel(GitLabUserStarredProjectsListMinAccessLevel.GUEST)
                                .idAfter(1)
                                .idBefore(1)
                                .lastActivityAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                .lastActivityBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                .repositoryStorage("repository_storage")
                                .topic(List.of("topic"))
                                .topicId(3_000_000_000L)
                                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                .includePendingDelete(true)
                                .markedForDeletionOn(LocalDate.parse("2026-01-01"))
                                .active(true)
                                .wikiChecksumFailed(true)
                                .repositoryChecksumFailed(true)
                                .includeHidden(true)
                                .simple(true)
                                .statistics(true)
                                .withCustomAttributes(true)
                                .customAttributes(Map.of("key", "value"))
                                .build())
                .customAttributes(null)
                .build();

        assertThat(value.customAttributes()).isNull();
    }

    @Test
    void constructor_shouldKeepANullValue_whenCustomAttributesHasOne() {
        final Map<String, Object> values = new HashMap<>();
        values.put("k", null);

        final GitLabUserStarredProjectsListFilter value = GitLabUserStarredProjectsListFilterBuilder.builder(
                        GitLabUserStarredProjectsListFilterBuilder.builder()
                                .orderBy(GitLabUserStarredProjectsListOrderBy.ID)
                                .sort(GitLabUserStarredProjectsListSort.ASC)
                                .archived(true)
                                .visibility(GitLabVisibility.PRIVATE)
                                .search("search")
                                .searchNamespaces(true)
                                .owned(true)
                                .starred(true)
                                .imported(true)
                                .membership(true)
                                .withIssuesEnabled(true)
                                .withMergeRequestsEnabled(true)
                                .withProgrammingLanguage("with_programming_language")
                                .minAccessLevel(GitLabUserStarredProjectsListMinAccessLevel.GUEST)
                                .idAfter(1)
                                .idBefore(1)
                                .lastActivityAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                .lastActivityBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                .repositoryStorage("repository_storage")
                                .topic(List.of("topic"))
                                .topicId(3_000_000_000L)
                                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                .includePendingDelete(true)
                                .markedForDeletionOn(LocalDate.parse("2026-01-01"))
                                .active(true)
                                .wikiChecksumFailed(true)
                                .repositoryChecksumFailed(true)
                                .includeHidden(true)
                                .simple(true)
                                .statistics(true)
                                .withCustomAttributes(true)
                                .customAttributes(Map.of("key", "value"))
                                .build())
                .customAttributes(values)
                .build();

        assertThat(value.customAttributes()).containsEntry("k", null);
    }

    @Test
    void constructor_shouldCopyCustomAttributes_whenSourceChanges() {
        final Map<String, Object> nested = new HashMap<>(Map.of("key", "value"));
        final Map<String, Object> source = new HashMap<>(Map.of("key", nested));
        final GitLabUserStarredProjectsListFilter value = GitLabUserStarredProjectsListFilterBuilder.builder(
                        GitLabUserStarredProjectsListFilterBuilder.builder()
                                .orderBy(GitLabUserStarredProjectsListOrderBy.ID)
                                .sort(GitLabUserStarredProjectsListSort.ASC)
                                .archived(true)
                                .visibility(GitLabVisibility.PRIVATE)
                                .search("search")
                                .searchNamespaces(true)
                                .owned(true)
                                .starred(true)
                                .imported(true)
                                .membership(true)
                                .withIssuesEnabled(true)
                                .withMergeRequestsEnabled(true)
                                .withProgrammingLanguage("with_programming_language")
                                .minAccessLevel(GitLabUserStarredProjectsListMinAccessLevel.GUEST)
                                .idAfter(1)
                                .idBefore(1)
                                .lastActivityAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                .lastActivityBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                .repositoryStorage("repository_storage")
                                .topic(List.of("topic"))
                                .topicId(3_000_000_000L)
                                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                .includePendingDelete(true)
                                .markedForDeletionOn(LocalDate.parse("2026-01-01"))
                                .active(true)
                                .wikiChecksumFailed(true)
                                .repositoryChecksumFailed(true)
                                .includeHidden(true)
                                .simple(true)
                                .statistics(true)
                                .withCustomAttributes(true)
                                .customAttributes(Map.of("key", "value"))
                                .build())
                .customAttributes(source)
                .build();

        source.clear();
        nested.clear();

        assertThat(value.customAttributes()).isEqualTo(Map.of("key", Map.of("key", "value")));
    }

    @Test
    void toQueryParameters_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabUserStarredProjectsListFilter filter = GitLabUserStarredProjectsListFilterBuilder.builder()
                .orderBy(GitLabUserStarredProjectsListOrderBy.ID)
                .sort(GitLabUserStarredProjectsListSort.ASC)
                .archived(true)
                .visibility(GitLabVisibility.PRIVATE)
                .search("search")
                .searchNamespaces(true)
                .owned(true)
                .starred(true)
                .imported(true)
                .membership(true)
                .withIssuesEnabled(true)
                .withMergeRequestsEnabled(true)
                .withProgrammingLanguage("with_programming_language")
                .minAccessLevel(GitLabUserStarredProjectsListMinAccessLevel.GUEST)
                .idAfter(1)
                .idBefore(1)
                .lastActivityAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .lastActivityBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .repositoryStorage("repository_storage")
                .topic(List.of("topic"))
                .topicId(3_000_000_000L)
                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .includePendingDelete(true)
                .markedForDeletionOn(LocalDate.parse("2026-01-01"))
                .active(true)
                .wikiChecksumFailed(true)
                .repositoryChecksumFailed(true)
                .includeHidden(true)
                .simple(true)
                .statistics(true)
                .withCustomAttributes(true)
                .customAttributes(Map.of("key", "value"))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("order_by", "id"),
                        Map.entry("sort", "asc"),
                        Map.entry("archived", "true"),
                        Map.entry("visibility", "private"),
                        Map.entry("search", "search"),
                        Map.entry("search_namespaces", "true"),
                        Map.entry("owned", "true"),
                        Map.entry("starred", "true"),
                        Map.entry("imported", "true"),
                        Map.entry("membership", "true"),
                        Map.entry("with_issues_enabled", "true"),
                        Map.entry("with_merge_requests_enabled", "true"),
                        Map.entry("with_programming_language", "with_programming_language"),
                        Map.entry("min_access_level", "10"),
                        Map.entry("id_after", "1"),
                        Map.entry("id_before", "1"),
                        Map.entry("last_activity_after", "2026-01-01T00:00:00Z"),
                        Map.entry("last_activity_before", "2026-01-01T00:00:00Z"),
                        Map.entry("repository_storage", "repository_storage"),
                        Map.entry("topic", "topic"),
                        Map.entry("topic_id", "3000000000"),
                        Map.entry("updated_before", "2026-01-01T00:00:00Z"),
                        Map.entry("updated_after", "2026-01-01T00:00:00Z"),
                        Map.entry("include_pending_delete", "true"),
                        Map.entry("marked_for_deletion_on", "2026-01-01"),
                        Map.entry("active", "true"),
                        Map.entry("wiki_checksum_failed", "true"),
                        Map.entry("repository_checksum_failed", "true"),
                        Map.entry("include_hidden", "true"),
                        Map.entry("simple", "true"),
                        Map.entry("statistics", "true"),
                        Map.entry("with_custom_attributes", "true"),
                        Map.entry("custom_attributes[key]", "value"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabUserStarredProjectsListFilter filter = GitLabUserStarredProjectsListFilterBuilder.builder()
                .orderBy(GitLabUserStarredProjectsListOrderBy.ID)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("order_by", "id"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabUserStarredProjectsListFilter filter = GitLabUserStarredProjectsListFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }

    @Test
    void toQueryParameters_shouldJoinTheValues_whenTopicHasTwo() {
        final GitLabUserStarredProjectsListFilter filter = GitLabUserStarredProjectsListFilterBuilder.builder(
                        GitLabUserStarredProjectsListFilter.empty())
                .topic(List.of("a", "b"))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsEntry("topic", "a,b");
    }
}
