package io.github.piotr_janczukowicz.gitlab.api.projectmilestones;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

public final class ProjectMilestonesCatalogFixtures {

    private ProjectMilestonesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabProjectMilestonesCreatePayload projectMilestonesCreatePayload() {
        return GitLabProjectMilestonesCreatePayloadBuilder.builder()
                .title("title")
                .description("description")
                .dueDate(LocalDate.parse("2026-01-01"))
                .startDate(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitLabProjectMilestonesListFilter projectMilestonesListFilter() {
        return GitLabProjectMilestonesListFilterBuilder.builder()
                .state(GitLabProjectMilestonesListState.ACTIVE)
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
                .sort(GitLabProjectMilestonesListSort.DUE_DATE_ASC)
                .build();
    }

    public static GitLabProjectMilestonesUpdatePayload projectMilestonesUpdatePayload() {
        return GitLabProjectMilestonesUpdatePayloadBuilder.builder()
                .title("title")
                .build();
    }
}
