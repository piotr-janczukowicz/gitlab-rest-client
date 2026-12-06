package io.github.piotr_janczukowicz.gitlab.api.issues;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabInstanceIssuesListFilterTest {

    @Test
    void constructor_shouldCopyLabels_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabInstanceIssuesListFilter value = GitLabInstanceIssuesListFilterBuilder.builder(
                        GitLabInstanceIssuesListFilterBuilder.builder()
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
                                .build())
                .labels(source)
                .build();

        source.clear();

        assertThat(value.labels()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyIids_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabInstanceIssuesListFilter value = GitLabInstanceIssuesListFilterBuilder.builder(
                        GitLabInstanceIssuesListFilterBuilder.builder()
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
                                .build())
                .iids(source)
                .build();

        source.clear();

        assertThat(value.iids()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopyAssigneeUsername_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabInstanceIssuesListFilter value = GitLabInstanceIssuesListFilterBuilder.builder(
                        GitLabInstanceIssuesListFilterBuilder.builder()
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
                                .build())
                .assigneeUsername(source)
                .build();

        source.clear();

        assertThat(value.assigneeUsername()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyNotLabels_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabInstanceIssuesListFilter value = GitLabInstanceIssuesListFilterBuilder.builder(
                        GitLabInstanceIssuesListFilterBuilder.builder()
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
                                .build())
                .notLabels(source)
                .build();

        source.clear();

        assertThat(value.notLabels()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyNotIids_whenSourceChanges() {
        final List<Long> source = new ArrayList<>(List.of(1L));
        final GitLabInstanceIssuesListFilter value = GitLabInstanceIssuesListFilterBuilder.builder(
                        GitLabInstanceIssuesListFilterBuilder.builder()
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
                                .build())
                .notIids(source)
                .build();

        source.clear();

        assertThat(value.notIids()).isEqualTo(List.of(1L));
    }

    @Test
    void constructor_shouldCopyNotAssigneeUsername_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabInstanceIssuesListFilter value = GitLabInstanceIssuesListFilterBuilder.builder(
                        GitLabInstanceIssuesListFilterBuilder.builder()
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
                                .build())
                .notAssigneeUsername(source)
                .build();

        source.clear();

        assertThat(value.notAssigneeUsername()).isEqualTo(List.of("item-0"));
    }

    @Test
    void toQueryValues_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabInstanceIssuesListFilter filter = GitLabInstanceIssuesListFilterBuilder.builder()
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

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query)
                .containsExactly(
                        Map.entry("with_labels_details", List.of("true")),
                        Map.entry("state", List.of("opened")),
                        Map.entry("closed_by_id", List.of("3000000000")),
                        Map.entry("order_by", List.of("created_at")),
                        Map.entry("sort", List.of("asc")),
                        Map.entry("due_date", List.of("0")),
                        Map.entry("issue_type", List.of("issue")),
                        Map.entry("labels", List.of("label")),
                        Map.entry("milestone", List.of("milestone")),
                        Map.entry("milestone_id", List.of("Any")),
                        Map.entry("iids", List.of("3000000000")),
                        Map.entry("search", List.of("search")),
                        Map.entry("in", List.of("in")),
                        Map.entry("author_id", List.of("3000000000")),
                        Map.entry("author_username", List.of("author_username")),
                        Map.entry("assignee_id", List.of("text")),
                        Map.entry("assignee_username[]", List.of("assignee_username")),
                        Map.entry("created_after", List.of("2026-01-01T00:00:00Z")),
                        Map.entry("created_before", List.of("2026-01-01T00:00:00Z")),
                        Map.entry("updated_after", List.of("2026-01-01T00:00:00Z")),
                        Map.entry("updated_before", List.of("2026-01-01T00:00:00Z")),
                        Map.entry("not[labels][]", List.of("not[labels]")),
                        Map.entry("not[milestone]", List.of("not[milestone]")),
                        Map.entry("not[milestone_id]", List.of("Any")),
                        Map.entry("not[iids][]", List.of("3000000000")),
                        Map.entry("not[author_id]", List.of("3000000000")),
                        Map.entry("not[author_username]", List.of("not[author_username]")),
                        Map.entry("not[assignee_id]", List.of("3000000000")),
                        Map.entry("not[assignee_username][]", List.of("not[assignee_username]")),
                        Map.entry("not[weight]", List.of("1")),
                        Map.entry("not[iteration_id]", List.of("text")),
                        Map.entry("not[iteration_title]", List.of("not[iteration_title]")),
                        Map.entry("scope", List.of("created-by-me")),
                        Map.entry("my_reaction_emoji", List.of("my_reaction_emoji")),
                        Map.entry("confidential", List.of("true")),
                        Map.entry("weight", List.of("text")),
                        Map.entry("epic_id", List.of("text")),
                        Map.entry("health_status", List.of("on_track")),
                        Map.entry("iteration_id", List.of("text")),
                        Map.entry("iteration_title", List.of("iteration_title")),
                        Map.entry("non_archived", List.of("true")));
    }

    @Test
    void toQueryValues_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabInstanceIssuesListFilter filter = GitLabInstanceIssuesListFilterBuilder.builder()
                .withLabelsDetails(true)
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsExactly(Map.entry("with_labels_details", List.of("true")));
    }

    @Test
    void toQueryValues_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabInstanceIssuesListFilter filter = GitLabInstanceIssuesListFilter.empty();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).isEmpty();
    }

    @Test
    void toQueryValues_shouldJoinTheValues_whenLabelsHasTwo() {
        final GitLabInstanceIssuesListFilter filter = GitLabInstanceIssuesListFilterBuilder.builder(
                        GitLabInstanceIssuesListFilter.empty())
                .labels(List.of("a", "b"))
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsEntry("labels", List.of("a,b"));
    }

    @Test
    void toQueryValues_shouldJoinTheValues_whenIidsHasTwo() {
        final GitLabInstanceIssuesListFilter filter = GitLabInstanceIssuesListFilterBuilder.builder(
                        GitLabInstanceIssuesListFilter.empty())
                .iids(List.of(1L, 2L))
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsEntry("iids", List.of("1,2"));
    }

    @Test
    void toQueryValues_shouldSendEachValue_whenAssigneeUsernameHasTwo() {
        final GitLabInstanceIssuesListFilter filter = GitLabInstanceIssuesListFilterBuilder.builder(
                        GitLabInstanceIssuesListFilter.empty())
                .assigneeUsername(List.of("a", "b"))
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsEntry("assignee_username[]", List.of("a", "b"));
    }

    @Test
    void toQueryValues_shouldSendEachValue_whenNotLabelsHasTwo() {
        final GitLabInstanceIssuesListFilter filter = GitLabInstanceIssuesListFilterBuilder.builder(
                        GitLabInstanceIssuesListFilter.empty())
                .notLabels(List.of("a", "b"))
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsEntry("not[labels][]", List.of("a", "b"));
    }

    @Test
    void toQueryValues_shouldSendEachValue_whenNotIidsHasTwo() {
        final GitLabInstanceIssuesListFilter filter = GitLabInstanceIssuesListFilterBuilder.builder(
                        GitLabInstanceIssuesListFilter.empty())
                .notIids(List.of(1L, 2L))
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsEntry("not[iids][]", List.of("1", "2"));
    }

    @Test
    void toQueryValues_shouldSendEachValue_whenNotAssigneeUsernameHasTwo() {
        final GitLabInstanceIssuesListFilter filter = GitLabInstanceIssuesListFilterBuilder.builder(
                        GitLabInstanceIssuesListFilter.empty())
                .notAssigneeUsername(List.of("a", "b"))
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsEntry("not[assignee_username][]", List.of("a", "b"));
    }
}
