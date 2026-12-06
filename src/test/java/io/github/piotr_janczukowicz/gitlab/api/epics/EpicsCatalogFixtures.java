package io.github.piotr_janczukowicz.gitlab.api.epics;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

public final class EpicsCatalogFixtures {

    private EpicsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupEpicsCreateAwardEmojiPayload groupEpicsCreateAwardEmojiPayload() {
        return GitLabGroupEpicsCreateAwardEmojiPayloadBuilder.builder()
                .name("name")
                .build();
    }

    public static GitLabGroupEpicsCreatePayload groupEpicsCreatePayload() {
        return GitLabGroupEpicsCreatePayloadBuilder.builder()
                .title("My Epic")
                .description("Epic description")
                .color("#1068bf")
                .confidential(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .startDate(LocalDate.parse("2026-01-01"))
                .startDateFixed(LocalDate.parse("2026-01-01"))
                .startDateIsFixed(true)
                .endDate(LocalDate.parse("2026-01-01"))
                .dueDateFixed(LocalDate.parse("2026-01-01"))
                .dueDateIsFixed(true)
                .labels(List.of("label"))
                .parentId(3_000_000_000L)
                .build();
    }

    public static GitLabGroupEpicsListDashedFilter groupEpicsListDashedFilter() {
        return GitLabGroupEpicsListDashedFilterBuilder.builder()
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
    }

    public static GitLabGroupEpicsListFilter groupEpicsListFilter() {
        return GitLabGroupEpicsListFilterBuilder.builder()
                .orderBy(GitLabGroupEpicsListOrderBy.CREATED_AT)
                .sort(GitLabGroupEpicsListSort.ASC)
                .search("search")
                .state(GitLabGroupEpicsListState.OPENED)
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
    }

    public static GitLabGroupEpicsListRelatedEpicLinksFilter groupEpicsListRelatedEpicLinksFilter() {
        return GitLabGroupEpicsListRelatedEpicLinksFilterBuilder.builder()
                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabGroupEpicsUpdatePayload groupEpicsUpdatePayload() {
        return GitLabGroupEpicsUpdatePayloadBuilder.builder()
                .title("My Epic")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }
}
