package io.github.piotr_janczukowicz.gitlab.api.epics;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabGroupEpicsListDashedFilterTest {

    @Test
    void constructor_shouldCopyLabels_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabGroupEpicsListDashedFilter value = GitLabGroupEpicsListDashedFilterBuilder.builder(
                        GitLabGroupEpicsListDashedFilterBuilder.builder()
                                .orderBy(GitLabGroupEpicsListDashedOrderBy.CREATED_AT)
                                .sort(GitLabGroupEpicsListDashedSort.ASC)
                                .search("search")
                                .state(GitLabGroupEpicsListDashedState.OPENED)
                                .authorId(3_000_000_000L)
                                .authorUsername("author_username")
                                .labels(List.of("label"))
                                .withLabelsDetails(true)
                                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                .includeAncestorGroups(true)
                                .includeDescendantGroups(true)
                                .myReactionEmoji("my_reaction_emoji")
                                .confidential(true)
                                .notLabels(List.of("not[labels]"))
                                .notAuthorId(3_000_000_000L)
                                .notAuthorUsername("not[author_username]")
                                .build())
                .labels(source)
                .build();

        source.clear();

        assertThat(value.labels()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyNotLabels_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabGroupEpicsListDashedFilter value = GitLabGroupEpicsListDashedFilterBuilder.builder(
                        GitLabGroupEpicsListDashedFilterBuilder.builder()
                                .orderBy(GitLabGroupEpicsListDashedOrderBy.CREATED_AT)
                                .sort(GitLabGroupEpicsListDashedSort.ASC)
                                .search("search")
                                .state(GitLabGroupEpicsListDashedState.OPENED)
                                .authorId(3_000_000_000L)
                                .authorUsername("author_username")
                                .labels(List.of("label"))
                                .withLabelsDetails(true)
                                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                .includeAncestorGroups(true)
                                .includeDescendantGroups(true)
                                .myReactionEmoji("my_reaction_emoji")
                                .confidential(true)
                                .notLabels(List.of("not[labels]"))
                                .notAuthorId(3_000_000_000L)
                                .notAuthorUsername("not[author_username]")
                                .build())
                .notLabels(source)
                .build();

        source.clear();

        assertThat(value.notLabels()).isEqualTo(List.of("item-0"));
    }

    @Test
    void toQueryValues_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabGroupEpicsListDashedFilter filter = GitLabGroupEpicsListDashedFilterBuilder.builder()
                .orderBy(GitLabGroupEpicsListDashedOrderBy.CREATED_AT)
                .sort(GitLabGroupEpicsListDashedSort.ASC)
                .search("search")
                .state(GitLabGroupEpicsListDashedState.OPENED)
                .authorId(3_000_000_000L)
                .authorUsername("author_username")
                .labels(List.of("label"))
                .withLabelsDetails(true)
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .includeAncestorGroups(true)
                .includeDescendantGroups(true)
                .myReactionEmoji("my_reaction_emoji")
                .confidential(true)
                .notLabels(List.of("not[labels]"))
                .notAuthorId(3_000_000_000L)
                .notAuthorUsername("not[author_username]")
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query)
                .containsExactly(
                        Map.entry("order_by", List.of("created_at")),
                        Map.entry("sort", List.of("asc")),
                        Map.entry("search", List.of("search")),
                        Map.entry("state", List.of("opened")),
                        Map.entry("author_id", List.of("3000000000")),
                        Map.entry("author_username", List.of("author_username")),
                        Map.entry("labels", List.of("label")),
                        Map.entry("with_labels_details", List.of("true")),
                        Map.entry("created_after", List.of("2026-01-01T00:00:00Z")),
                        Map.entry("created_before", List.of("2026-01-01T00:00:00Z")),
                        Map.entry("updated_after", List.of("2026-01-01T00:00:00Z")),
                        Map.entry("updated_before", List.of("2026-01-01T00:00:00Z")),
                        Map.entry("include_ancestor_groups", List.of("true")),
                        Map.entry("include_descendant_groups", List.of("true")),
                        Map.entry("my_reaction_emoji", List.of("my_reaction_emoji")),
                        Map.entry("confidential", List.of("true")),
                        Map.entry("not[labels][]", List.of("not[labels]")),
                        Map.entry("not[author_id]", List.of("3000000000")),
                        Map.entry("not[author_username]", List.of("not[author_username]")));
    }

    @Test
    void toQueryValues_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabGroupEpicsListDashedFilter filter = GitLabGroupEpicsListDashedFilterBuilder.builder()
                .orderBy(GitLabGroupEpicsListDashedOrderBy.CREATED_AT)
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsExactly(Map.entry("order_by", List.of("created_at")));
    }

    @Test
    void toQueryValues_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabGroupEpicsListDashedFilter filter = GitLabGroupEpicsListDashedFilter.empty();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).isEmpty();
    }

    @Test
    void toQueryValues_shouldJoinTheValues_whenLabelsHasTwo() {
        final GitLabGroupEpicsListDashedFilter filter = GitLabGroupEpicsListDashedFilterBuilder.builder(
                        GitLabGroupEpicsListDashedFilter.empty())
                .labels(List.of("a", "b"))
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsEntry("labels", List.of("a,b"));
    }

    @Test
    void toQueryValues_shouldSendEachValue_whenNotLabelsHasTwo() {
        final GitLabGroupEpicsListDashedFilter filter = GitLabGroupEpicsListDashedFilterBuilder.builder(
                        GitLabGroupEpicsListDashedFilter.empty())
                .notLabels(List.of("a", "b"))
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsEntry("not[labels][]", List.of("a", "b"));
    }
}
