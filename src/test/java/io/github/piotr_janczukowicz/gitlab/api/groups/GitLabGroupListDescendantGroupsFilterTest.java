package io.github.piotr_janczukowicz.gitlab.api.groups;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupListDescendantGroupsFilterTest {

    @Test
    void constructor_shouldCopySkipGroups_whenSourceChanges() {
        final List<Integer> source = new ArrayList<>(List.of(1));
        final GitLabGroupListDescendantGroupsFilter value = GitLabGroupListDescendantGroupsFilterBuilder.builder(
                        GitLabGroupListDescendantGroupsFilterBuilder.builder()
                                .statistics(true)
                                .archived(true)
                                .skipGroups(List.of(1))
                                .allAvailable(true)
                                .visibility(GitLabVisibility.PRIVATE)
                                .search("search")
                                .owned(true)
                                .orderBy(GitLabGroupListDescendantGroupsOrderBy.NAME)
                                .sort(GitLabGroupListDescendantGroupsSort.ASC)
                                .minAccessLevel(GitLabGroupListDescendantGroupsMinAccessLevel.GUEST)
                                .topLevelOnly(true)
                                .markedForDeletionOn(LocalDate.parse("2026-01-01"))
                                .active(true)
                                .repositoryStorage("repository_storage")
                                .withCustomAttributes(true)
                                .customAttributes(Map.of("key", "value"))
                                .build())
                .skipGroups(source)
                .build();

        source.clear();

        assertThat(value.skipGroups()).isEqualTo(List.of(1));
    }

    @Test
    void constructor_shouldLeaveCustomAttributesNull_whenCustomAttributesIsNull() {
        final GitLabGroupListDescendantGroupsFilter value = GitLabGroupListDescendantGroupsFilterBuilder.builder(
                        GitLabGroupListDescendantGroupsFilterBuilder.builder()
                                .statistics(true)
                                .archived(true)
                                .skipGroups(List.of(1))
                                .allAvailable(true)
                                .visibility(GitLabVisibility.PRIVATE)
                                .search("search")
                                .owned(true)
                                .orderBy(GitLabGroupListDescendantGroupsOrderBy.NAME)
                                .sort(GitLabGroupListDescendantGroupsSort.ASC)
                                .minAccessLevel(GitLabGroupListDescendantGroupsMinAccessLevel.GUEST)
                                .topLevelOnly(true)
                                .markedForDeletionOn(LocalDate.parse("2026-01-01"))
                                .active(true)
                                .repositoryStorage("repository_storage")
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

        final GitLabGroupListDescendantGroupsFilter value = GitLabGroupListDescendantGroupsFilterBuilder.builder(
                        GitLabGroupListDescendantGroupsFilterBuilder.builder()
                                .statistics(true)
                                .archived(true)
                                .skipGroups(List.of(1))
                                .allAvailable(true)
                                .visibility(GitLabVisibility.PRIVATE)
                                .search("search")
                                .owned(true)
                                .orderBy(GitLabGroupListDescendantGroupsOrderBy.NAME)
                                .sort(GitLabGroupListDescendantGroupsSort.ASC)
                                .minAccessLevel(GitLabGroupListDescendantGroupsMinAccessLevel.GUEST)
                                .topLevelOnly(true)
                                .markedForDeletionOn(LocalDate.parse("2026-01-01"))
                                .active(true)
                                .repositoryStorage("repository_storage")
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
        final GitLabGroupListDescendantGroupsFilter value = GitLabGroupListDescendantGroupsFilterBuilder.builder(
                        GitLabGroupListDescendantGroupsFilterBuilder.builder()
                                .statistics(true)
                                .archived(true)
                                .skipGroups(List.of(1))
                                .allAvailable(true)
                                .visibility(GitLabVisibility.PRIVATE)
                                .search("search")
                                .owned(true)
                                .orderBy(GitLabGroupListDescendantGroupsOrderBy.NAME)
                                .sort(GitLabGroupListDescendantGroupsSort.ASC)
                                .minAccessLevel(GitLabGroupListDescendantGroupsMinAccessLevel.GUEST)
                                .topLevelOnly(true)
                                .markedForDeletionOn(LocalDate.parse("2026-01-01"))
                                .active(true)
                                .repositoryStorage("repository_storage")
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
        final GitLabGroupListDescendantGroupsFilter filter = GitLabGroupListDescendantGroupsFilterBuilder.builder()
                .statistics(true)
                .archived(true)
                .skipGroups(List.of(1))
                .allAvailable(true)
                .visibility(GitLabVisibility.PRIVATE)
                .search("search")
                .owned(true)
                .orderBy(GitLabGroupListDescendantGroupsOrderBy.NAME)
                .sort(GitLabGroupListDescendantGroupsSort.ASC)
                .minAccessLevel(GitLabGroupListDescendantGroupsMinAccessLevel.GUEST)
                .topLevelOnly(true)
                .markedForDeletionOn(LocalDate.parse("2026-01-01"))
                .active(true)
                .repositoryStorage("repository_storage")
                .withCustomAttributes(true)
                .customAttributes(Map.of("key", "value"))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query)
                .containsExactly(
                        Map.entry("statistics", "true"),
                        Map.entry("archived", "true"),
                        Map.entry("skip_groups", "1"),
                        Map.entry("all_available", "true"),
                        Map.entry("visibility", "private"),
                        Map.entry("search", "search"),
                        Map.entry("owned", "true"),
                        Map.entry("order_by", "name"),
                        Map.entry("sort", "asc"),
                        Map.entry("min_access_level", "10"),
                        Map.entry("top_level_only", "true"),
                        Map.entry("marked_for_deletion_on", "2026-01-01"),
                        Map.entry("active", "true"),
                        Map.entry("repository_storage", "repository_storage"),
                        Map.entry("with_custom_attributes", "true"),
                        Map.entry("custom_attributes[key]", "value"));
    }

    @Test
    void toQueryParameters_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabGroupListDescendantGroupsFilter filter = GitLabGroupListDescendantGroupsFilterBuilder.builder()
                .statistics(true)
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsExactly(Map.entry("statistics", "true"));
    }

    @Test
    void toQueryParameters_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabGroupListDescendantGroupsFilter filter = GitLabGroupListDescendantGroupsFilter.empty();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).isEmpty();
    }

    @Test
    void toQueryParameters_shouldJoinTheValues_whenSkipGroupsHasTwo() {
        final GitLabGroupListDescendantGroupsFilter filter = GitLabGroupListDescendantGroupsFilterBuilder.builder(
                        GitLabGroupListDescendantGroupsFilter.empty())
                .skipGroups(List.of(1, 2))
                .build();

        final Map<String, String> query = filter.toQueryParameters();

        assertThat(query).containsEntry("skip_groups", "1,2");
    }
}
