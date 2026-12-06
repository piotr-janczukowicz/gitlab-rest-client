package io.github.piotr_janczukowicz.gitlab.api.groupmilestones;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

public final class GroupMilestonesCatalogFixtures {

    private GroupMilestonesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupMilestonesCreatePayload groupMilestonesCreatePayload() {
        return GitLabGroupMilestonesCreatePayloadBuilder.builder()
                .title("title")
                .description("description")
                .dueDate(LocalDate.parse("2026-01-01"))
                .startDate(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitLabGroupMilestonesListFilter groupMilestonesListFilter() {
        return GitLabGroupMilestonesListFilterBuilder.builder()
                .state(GitLabGroupMilestonesListState.ACTIVE)
                .iids(List.of(3_000_000_000L))
                .title("title")
                .search("search")
                .searchTitle("search_title")
                .includeParentMilestones(true)
                .includeAncestors(true)
                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .containingDate(Instant.parse("2026-01-01T00:00:00Z"))
                .startDate(Instant.parse("2026-01-01T00:00:00Z"))
                .endDate(Instant.parse("2026-01-01T00:00:00Z"))
                .sort(GitLabGroupMilestonesListSort.DUE_DATE_ASC)
                .includeDescendants(true)
                .build();
    }

    public static GitLabGroupMilestonesUpdatePayload groupMilestonesUpdatePayload() {
        return GitLabGroupMilestonesUpdatePayloadBuilder.builder()
                .title("title")
                .build();
    }
}
