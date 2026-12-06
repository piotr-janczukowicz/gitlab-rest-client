package io.github.piotr_janczukowicz.gitlab.api.issuesstatistics;

import java.time.Instant;
import java.util.List;

public final class IssuesStatisticsCatalogFixtures {

    private IssuesStatisticsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupIssuesStatisticsCallFilter groupIssuesStatisticsCallFilter() {
        return GitLabGroupIssuesStatisticsCallFilterBuilder.builder()
                .labels(List.of("label"))
                .milestone("milestone")
                .milestoneId(GitLabGroupIssuesStatisticsCallMilestoneId.ANY)
                .iids(List.of(3_000_000_000L))
                .search("search")
                .in("in")
                .authorId(3_000_000_000L)
                .authorUsername("author_username")
                .assigneeId("text")
                .assigneeUsername(List.of("assignee_username"))
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .notLabels(List.of("not[labels]"))
                .notMilestone("not[milestone]")
                .notMilestoneId(GitLabGroupIssuesStatisticsCallNotMilestoneId.ANY)
                .notIids(List.of(3_000_000_000L))
                .notAuthorId(3_000_000_000L)
                .notAuthorUsername("not[author_username]")
                .notAssigneeId(3_000_000_000L)
                .notAssigneeUsername(List.of("not[assignee_username]"))
                .notWeight(1)
                .notIterationId("text")
                .notIterationTitle("not[iteration_title]")
                .scope(GitLabGroupIssuesStatisticsCallScope.CREATED_BY_ME_DASHED)
                .myReactionEmoji("my_reaction_emoji")
                .confidential(true)
                .weight("text")
                .epicId("text")
                .healthStatus(GitLabGroupIssuesStatisticsCallHealthStatus.ON_TRACK)
                .iterationId("text")
                .iterationTitle("iteration_title")
                .build();
    }

    public static GitLabProjectIssuesStatisticsCallFilter projectIssuesStatisticsCallFilter() {
        return GitLabProjectIssuesStatisticsCallFilterBuilder.builder()
                .labels(List.of("label"))
                .milestone("milestone")
                .milestoneId(GitLabProjectIssuesStatisticsCallMilestoneId.ANY)
                .iids(List.of(3_000_000_000L))
                .search("search")
                .in("in")
                .authorId(3_000_000_000L)
                .authorUsername("author_username")
                .assigneeId("text")
                .assigneeUsername(List.of("assignee_username"))
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .notLabels(List.of("not[labels]"))
                .notMilestone("not[milestone]")
                .notMilestoneId(GitLabProjectIssuesStatisticsCallNotMilestoneId.ANY)
                .notIids(List.of(3_000_000_000L))
                .notAuthorId(3_000_000_000L)
                .notAuthorUsername("not[author_username]")
                .notAssigneeId(3_000_000_000L)
                .notAssigneeUsername(List.of("not[assignee_username]"))
                .notWeight(1)
                .notIterationId("text")
                .notIterationTitle("not[iteration_title]")
                .scope(GitLabProjectIssuesStatisticsCallScope.CREATED_BY_ME_DASHED)
                .myReactionEmoji("my_reaction_emoji")
                .confidential(true)
                .weight("text")
                .epicId("text")
                .healthStatus(GitLabProjectIssuesStatisticsCallHealthStatus.ON_TRACK)
                .iterationId("text")
                .iterationTitle("iteration_title")
                .build();
    }
}
