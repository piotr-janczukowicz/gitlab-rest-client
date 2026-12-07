package io.github.piotr_janczukowicz.gitlab.api.issues;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabIssueState;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

public final class IssuesCatalogFixtures {

    private IssuesCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupIssuesListFilter groupIssuesListFilter() {
        return GitLabGroupIssuesListFilterBuilder.builder()
                .withLabelsDetails(true)
                .state(GitLabGroupIssuesListState.OPENED)
                .closedById(3_000_000_000L)
                .orderBy(GitLabGroupIssuesListOrderBy.CREATED_AT)
                .sort(GitLabGroupIssuesListSort.ASC)
                .dueDate(GitLabGroupIssuesListDueDate.N_0)
                .issueType(GitLabGroupIssuesListIssueType.ISSUE)
                .labels(List.of("label"))
                .milestone("milestone")
                .milestoneId(GitLabGroupIssuesListMilestoneId.ANY)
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
                .notMilestoneId(GitLabGroupIssuesListNotMilestoneId.ANY)
                .notIids(List.of(3_000_000_000L))
                .notAuthorId(3_000_000_000L)
                .notAuthorUsername("not[author_username]")
                .notAssigneeId(3_000_000_000L)
                .notAssigneeUsername(List.of("not[assignee_username]"))
                .notWeight(1)
                .notIterationId("text")
                .notIterationTitle("not[iteration_title]")
                .scope(GitLabGroupIssuesListScope.CREATED_BY_ME_DASHED)
                .myReactionEmoji("my_reaction_emoji")
                .confidential(true)
                .weight("text")
                .epicId("text")
                .healthStatus(GitLabGroupIssuesListHealthStatus.ON_TRACK)
                .iterationId("text")
                .iterationTitle("iteration_title")
                .nonArchived(true)
                .build();
    }

    public static GitLabInstanceIssuesCallIssuesStatisticsFilter instanceIssuesCallIssuesStatisticsFilter() {
        return GitLabInstanceIssuesCallIssuesStatisticsFilterBuilder.builder()
                .labels(List.of("label"))
                .milestone("milestone")
                .milestoneId(GitLabInstanceIssuesCallIssuesStatisticsMilestoneId.ANY)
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
                .notMilestoneId(GitLabInstanceIssuesCallIssuesStatisticsNotMilestoneId.ANY)
                .notIids(List.of(3_000_000_000L))
                .notAuthorId(3_000_000_000L)
                .notAuthorUsername("not[author_username]")
                .notAssigneeId(3_000_000_000L)
                .notAssigneeUsername(List.of("not[assignee_username]"))
                .notWeight(1)
                .notIterationId("text")
                .notIterationTitle("not[iteration_title]")
                .scope(GitLabInstanceIssuesCallIssuesStatisticsScope.CREATED_BY_ME)
                .myReactionEmoji("my_reaction_emoji")
                .confidential(true)
                .weight("text")
                .epicId("text")
                .healthStatus(GitLabInstanceIssuesCallIssuesStatisticsHealthStatus.ON_TRACK)
                .iterationId("text")
                .iterationTitle("iteration_title")
                .build();
    }

    public static GitLabInstanceIssuesListFilter instanceIssuesListFilter() {
        return GitLabInstanceIssuesListFilterBuilder.builder()
                .withLabelsDetails(true)
                .state(GitLabInstanceIssuesListState.OPENED)
                .closedById(3_000_000_000L)
                .orderBy(GitLabInstanceIssuesListOrderBy.CREATED_AT)
                .sort(GitLabInstanceIssuesListSort.ASC)
                .dueDate(GitLabInstanceIssuesListDueDate.N_0)
                .issueType(GitLabInstanceIssuesListIssueType.ISSUE)
                .labels(List.of("label"))
                .milestone("milestone")
                .milestoneId(GitLabInstanceIssuesListMilestoneId.ANY)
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
                .notMilestoneId(GitLabInstanceIssuesListNotMilestoneId.ANY)
                .notIids(List.of(3_000_000_000L))
                .notAuthorId(3_000_000_000L)
                .notAuthorUsername("not[author_username]")
                .notAssigneeId(3_000_000_000L)
                .notAssigneeUsername(List.of("not[assignee_username]"))
                .notWeight(1)
                .notIterationId("text")
                .notIterationTitle("not[iteration_title]")
                .scope(GitLabInstanceIssuesListScope.CREATED_BY_ME_DASHED)
                .myReactionEmoji("my_reaction_emoji")
                .confidential(true)
                .weight("text")
                .epicId("text")
                .healthStatus(GitLabInstanceIssuesListHealthStatus.ON_TRACK)
                .iterationId("text")
                .iterationTitle("iteration_title")
                .nonArchived(true)
                .build();
    }

    public static GitLabIssuableMetricImage issuableMetricImage() {
        return GitLabIssuableMetricImageBuilder.builder()
                .id(3_000_000_000L)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .filename("image.png")
                .filePath("/uploads/-/system/issuable_metric_image/file/1/image.png")
                .url("https://gitlab.example.com/example")
                .urlText("Example URL")
                .build();
    }

    public static GitLabIssue issue() {
        return GitLabIssueBuilder.builder()
                .id(3_000_000_000L)
                .iid(3_000_000_000L)
                .projectId(3_000_000_000L)
                .title("Impedit et ut et dolores vero provident ullam est")
                .description("Repellendus impedit et vel velit dignissimos.")
                .state(GitLabIssueState.OPENED)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .closedBy(CommonCatalogFixtures.userBasic())
                .labels(List.of("bug"))
                .milestone(CommonCatalogFixtures.milestone())
                .assignees(List.of(CommonCatalogFixtures.userBasic()))
                .author(CommonCatalogFixtures.userBasic())
                .type(GitLabIssueType.ISSUE)
                .assignee(CommonCatalogFixtures.userBasic())
                .userNotesCount(1)
                .mergeRequestsCount(1)
                .upvotes(1)
                .downvotes(1)
                .startDate(LocalDate.parse("2026-01-01"))
                .dueDate(LocalDate.parse("2026-01-01"))
                .confidential(true)
                .discussionLocked(true)
                .issueType("issue")
                .webUrl("http://example.com/example/example/issues/14")
                .timeStats(CommonCatalogFixtures.issuableTimeStats())
                .taskCompletionStatus(CommonCatalogFixtures.taskCompletionStatus())
                .weight(1)
                .blockingIssuesCount(1)
                .hasTasks(true)
                .taskStatus("2 of 4 tasks completed")
                .links(issueLinks())
                .references(CommonCatalogFixtures.issuableReferences())
                .severity(GitLabIssueSeverity.UNKNOWN)
                .subscribed(true)
                .movedToId(3_000_000_000L)
                .imported(true)
                .importedFrom("github")
                .serviceDeskReplyTo("user@example.com")
                .epicIid(3_000_000_000L)
                .epic(CommonCatalogFixtures.epicBaseEntity())
                .iteration(CommonCatalogFixtures.iteration())
                .healthStatus("health_status")
                .build();
    }

    public static GitLabIssueDetails issueDetails() {
        return GitLabIssueDetailsBuilder.builder()
                .id(3_000_000_000L)
                .iid(3_000_000_000L)
                .projectId(3_000_000_000L)
                .title("Impedit et ut et dolores vero provident ullam est")
                .description("Repellendus impedit et vel velit dignissimos.")
                .state("closed")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .closedBy(CommonCatalogFixtures.userBasic())
                .labels(List.of("bug"))
                .milestone(CommonCatalogFixtures.milestone())
                .assignees(List.of(CommonCatalogFixtures.userBasic()))
                .author(CommonCatalogFixtures.userBasic())
                .type(GitLabIssueDetailsType.ISSUE)
                .assignee(CommonCatalogFixtures.userBasic())
                .userNotesCount(1)
                .mergeRequestsCount(1)
                .upvotes(1)
                .downvotes(1)
                .startDate(LocalDate.parse("2026-01-01"))
                .dueDate(LocalDate.parse("2026-01-01"))
                .confidential(true)
                .discussionLocked(true)
                .issueType("issue")
                .webUrl("http://example.com/example/example/issues/14")
                .timeStats(CommonCatalogFixtures.issuableTimeStats())
                .taskCompletionStatus(CommonCatalogFixtures.taskCompletionStatus())
                .weight(1)
                .blockingIssuesCount(1)
                .hasTasks(true)
                .taskStatus("2 of 4 tasks completed")
                .links(issueDetailsLinks())
                .references(CommonCatalogFixtures.issuableReferences())
                .severity(GitLabIssueDetailsSeverity.UNKNOWN)
                .subscribed(true)
                .movedToId(3_000_000_000L)
                .imported(true)
                .importedFrom("github")
                .serviceDeskReplyTo("user@example.com")
                .epicIid(3_000_000_000L)
                .epic(CommonCatalogFixtures.epicBaseEntity())
                .iteration(CommonCatalogFixtures.iteration())
                .healthStatus("health_status")
                .lockVersion(1)
                .build();
    }

    public static GitLabIssueDetailsLinks issueDetailsLinks() {
        return GitLabIssueDetailsLinksBuilder.builder()
                .self("http://example.com/api/v4/projects/1/issues/2")
                .notes("http://example.com/api/v4/projects/1/issues/2/notes")
                .awardEmoji("http://example.com/api/v4/projects/1/issues/2/award_emoji")
                .project("http://example.com/api/v4/projects/1")
                .closedAsDuplicateOf("http://example.com/api/v4/projects/1/issues/75")
                .build();
    }

    public static GitLabIssueLinks issueLinks() {
        return GitLabIssueLinksBuilder.builder()
                .self("http://example.com/api/v4/projects/1/issues/2")
                .notes("http://example.com/api/v4/projects/1/issues/2/notes")
                .awardEmoji("http://example.com/api/v4/projects/1/issues/2/award_emoji")
                .project("http://example.com/api/v4/projects/1")
                .closedAsDuplicateOf("http://example.com/api/v4/projects/1/issues/75")
                .build();
    }

    public static GitLabProjectIssuesAddSpentTimePayload projectIssuesAddSpentTimePayload() {
        return GitLabProjectIssuesAddSpentTimePayloadBuilder.builder()
                .duration("duration")
                .build();
    }

    public static GitLabProjectIssuesCreatePayload projectIssuesCreatePayload() {
        return GitLabProjectIssuesCreatePayloadBuilder.builder()
                .title("title")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .mergeRequestToResolveDiscussionsOf(1)
                .discussionToResolve("discussion_to_resolve")
                .iid(3_000_000_000L)
                .description("description")
                .assigneeIds(List.of(3_000_000_000L))
                .assigneeId(3_000_000_000L)
                .milestoneId(3_000_000_000L)
                .labels(List.of("label"))
                .addLabels(List.of("add_label"))
                .removeLabels(List.of("remove_label"))
                .dueDate(LocalDate.parse("2026-01-01"))
                .startDate(LocalDate.parse("2026-01-01"))
                .confidential(true)
                .discussionLocked(true)
                .issueType(GitLabProjectIssuesCreateIssueType.ISSUE)
                .severity(GitLabProjectIssuesCreateSeverity.UNKNOWN)
                .weight(1)
                .epicId(3_000_000_000L)
                .build();
    }

    public static GitLabProjectIssuesDoClonePayload projectIssuesDoClonePayload() {
        return GitLabProjectIssuesDoClonePayloadBuilder.builder()
                .toProjectId(3_000_000_000L)
                .withNotes(true)
                .build();
    }

    public static GitLabProjectIssuesListFilter projectIssuesListFilter() {
        return GitLabProjectIssuesListFilterBuilder.builder()
                .withLabelsDetails(true)
                .state(GitLabProjectIssuesListState.OPENED)
                .closedById(3_000_000_000L)
                .dueDate(GitLabProjectIssuesListDueDate.N_0)
                .issueType(GitLabProjectIssuesListIssueType.ISSUE)
                .labels(List.of("label"))
                .milestone("milestone")
                .milestoneId(GitLabProjectIssuesListMilestoneId.ANY)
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
                .notMilestoneId(GitLabProjectIssuesListNotMilestoneId.ANY)
                .notIids(List.of(3_000_000_000L))
                .notAuthorId(3_000_000_000L)
                .notAuthorUsername("not[author_username]")
                .notAssigneeId(3_000_000_000L)
                .notAssigneeUsername(List.of("not[assignee_username]"))
                .notWeight(1)
                .notIterationId("text")
                .notIterationTitle("not[iteration_title]")
                .scope(GitLabProjectIssuesListScope.CREATED_BY_ME_DASHED)
                .myReactionEmoji("my_reaction_emoji")
                .confidential(true)
                .weight("text")
                .epicId("text")
                .healthStatus(GitLabProjectIssuesListHealthStatus.ON_TRACK)
                .iterationId("text")
                .iterationTitle("iteration_title")
                .cursor("cursor")
                .build();
    }

    public static GitLabProjectIssuesMovePayload projectIssuesMovePayload() {
        return GitLabProjectIssuesMovePayloadBuilder.builder()
                .toProjectId(3_000_000_000L)
                .build();
    }

    public static GitLabProjectIssuesReorderPayload projectIssuesReorderPayload() {
        return GitLabProjectIssuesReorderPayloadBuilder.builder()
                .moveAfterId(3_000_000_000L)
                .build();
    }

    public static GitLabProjectIssuesTimeEstimatePayload projectIssuesTimeEstimatePayload() {
        return GitLabProjectIssuesTimeEstimatePayloadBuilder.builder()
                .duration("3h30m")
                .build();
    }

    public static GitLabProjectIssuesUpdateMetricImagePayload projectIssuesUpdateMetricImagePayload() {
        return GitLabProjectIssuesUpdateMetricImagePayloadBuilder.builder()
                .url("url")
                .urlText("url_text")
                .build();
    }

    public static GitLabProjectIssuesUpdatePayload projectIssuesUpdatePayload() {
        return GitLabProjectIssuesUpdatePayloadBuilder.builder()
                .title("title")
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .lockVersion(1)
                .build();
    }
}
