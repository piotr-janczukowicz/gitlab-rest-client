package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;

@UnitTest
class GitLabInstanceMergeRequestsListFilterTest {

    @Test
    void constructor_shouldCopyAssigneeUsername_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabInstanceMergeRequestsListFilter value = GitLabInstanceMergeRequestsListFilterBuilder.builder(
                        GitLabInstanceMergeRequestsListFilterBuilder.builder()
                                .authorId(3_000_000_000L)
                                .authorUsername("author_username")
                                .assigneeId("text")
                                .assigneeUsername(List.of("assignee_username"))
                                .reviewerUsername("reviewer_username")
                                .labels(List.of("label"))
                                .milestone("milestone")
                                .myReactionEmoji("my_reaction_emoji")
                                .reviewerId("text")
                                .state(GitLabInstanceMergeRequestsListState.OPENED)
                                .orderBy(GitLabInstanceMergeRequestsListOrderBy.CREATED_AT)
                                .sort(GitLabInstanceMergeRequestsListSort.ASC)
                                .withLabelsDetails(true)
                                .withMergeStatusRecheck(true)
                                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                .mergedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                .mergedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                .view(GitLabInstanceMergeRequestsListView.SIMPLE)
                                .scope(GitLabInstanceMergeRequestsListScope.CREATED_BY_ME_DASHED)
                                .sourceBranch("source_branch")
                                .sourceProjectId(3_000_000_000L)
                                .targetBranch("target_branch")
                                .search("search")
                                .in("in")
                                .wip(GitLabInstanceMergeRequestsListWip.YES)
                                .draft(true)
                                .notAuthorId(3_000_000_000L)
                                .notAuthorUsername("not[author_username]")
                                .notAssigneeId("text")
                                .notAssigneeUsername(List.of("not[assignee_username]"))
                                .notReviewerUsername("not[reviewer_username]")
                                .notLabels(List.of("not[labels]"))
                                .notMilestone("not[milestone]")
                                .notMyReactionEmoji("not[my_reaction_emoji]")
                                .notReviewerId(3_000_000_000L)
                                .deployedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                .deployedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                .environment("environment")
                                .mergeUserId(3_000_000_000L)
                                .mergeUserUsername("merge_user_username")
                                .approverIds(GitLabInstanceMergeRequestsListApproverIds.of("text"))
                                .approvedByIds(GitLabInstanceMergeRequestsListApprovedByIds.of("text"))
                                .approvedByUsernames(GitLabInstanceMergeRequestsListApprovedByUsernames.of("text"))
                                .nonArchived(true)
                                .build())
                .assigneeUsername(source)
                .build();

        source.clear();

        assertThat(value.assigneeUsername()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyLabels_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabInstanceMergeRequestsListFilter value = GitLabInstanceMergeRequestsListFilterBuilder.builder(
                        GitLabInstanceMergeRequestsListFilterBuilder.builder()
                                .authorId(3_000_000_000L)
                                .authorUsername("author_username")
                                .assigneeId("text")
                                .assigneeUsername(List.of("assignee_username"))
                                .reviewerUsername("reviewer_username")
                                .labels(List.of("label"))
                                .milestone("milestone")
                                .myReactionEmoji("my_reaction_emoji")
                                .reviewerId("text")
                                .state(GitLabInstanceMergeRequestsListState.OPENED)
                                .orderBy(GitLabInstanceMergeRequestsListOrderBy.CREATED_AT)
                                .sort(GitLabInstanceMergeRequestsListSort.ASC)
                                .withLabelsDetails(true)
                                .withMergeStatusRecheck(true)
                                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                .mergedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                .mergedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                .view(GitLabInstanceMergeRequestsListView.SIMPLE)
                                .scope(GitLabInstanceMergeRequestsListScope.CREATED_BY_ME_DASHED)
                                .sourceBranch("source_branch")
                                .sourceProjectId(3_000_000_000L)
                                .targetBranch("target_branch")
                                .search("search")
                                .in("in")
                                .wip(GitLabInstanceMergeRequestsListWip.YES)
                                .draft(true)
                                .notAuthorId(3_000_000_000L)
                                .notAuthorUsername("not[author_username]")
                                .notAssigneeId("text")
                                .notAssigneeUsername(List.of("not[assignee_username]"))
                                .notReviewerUsername("not[reviewer_username]")
                                .notLabels(List.of("not[labels]"))
                                .notMilestone("not[milestone]")
                                .notMyReactionEmoji("not[my_reaction_emoji]")
                                .notReviewerId(3_000_000_000L)
                                .deployedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                .deployedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                .environment("environment")
                                .mergeUserId(3_000_000_000L)
                                .mergeUserUsername("merge_user_username")
                                .approverIds(GitLabInstanceMergeRequestsListApproverIds.of("text"))
                                .approvedByIds(GitLabInstanceMergeRequestsListApprovedByIds.of("text"))
                                .approvedByUsernames(GitLabInstanceMergeRequestsListApprovedByUsernames.of("text"))
                                .nonArchived(true)
                                .build())
                .labels(source)
                .build();

        source.clear();

        assertThat(value.labels()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyNotAssigneeUsername_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabInstanceMergeRequestsListFilter value = GitLabInstanceMergeRequestsListFilterBuilder.builder(
                        GitLabInstanceMergeRequestsListFilterBuilder.builder()
                                .authorId(3_000_000_000L)
                                .authorUsername("author_username")
                                .assigneeId("text")
                                .assigneeUsername(List.of("assignee_username"))
                                .reviewerUsername("reviewer_username")
                                .labels(List.of("label"))
                                .milestone("milestone")
                                .myReactionEmoji("my_reaction_emoji")
                                .reviewerId("text")
                                .state(GitLabInstanceMergeRequestsListState.OPENED)
                                .orderBy(GitLabInstanceMergeRequestsListOrderBy.CREATED_AT)
                                .sort(GitLabInstanceMergeRequestsListSort.ASC)
                                .withLabelsDetails(true)
                                .withMergeStatusRecheck(true)
                                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                .mergedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                .mergedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                .view(GitLabInstanceMergeRequestsListView.SIMPLE)
                                .scope(GitLabInstanceMergeRequestsListScope.CREATED_BY_ME_DASHED)
                                .sourceBranch("source_branch")
                                .sourceProjectId(3_000_000_000L)
                                .targetBranch("target_branch")
                                .search("search")
                                .in("in")
                                .wip(GitLabInstanceMergeRequestsListWip.YES)
                                .draft(true)
                                .notAuthorId(3_000_000_000L)
                                .notAuthorUsername("not[author_username]")
                                .notAssigneeId("text")
                                .notAssigneeUsername(List.of("not[assignee_username]"))
                                .notReviewerUsername("not[reviewer_username]")
                                .notLabels(List.of("not[labels]"))
                                .notMilestone("not[milestone]")
                                .notMyReactionEmoji("not[my_reaction_emoji]")
                                .notReviewerId(3_000_000_000L)
                                .deployedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                .deployedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                .environment("environment")
                                .mergeUserId(3_000_000_000L)
                                .mergeUserUsername("merge_user_username")
                                .approverIds(GitLabInstanceMergeRequestsListApproverIds.of("text"))
                                .approvedByIds(GitLabInstanceMergeRequestsListApprovedByIds.of("text"))
                                .approvedByUsernames(GitLabInstanceMergeRequestsListApprovedByUsernames.of("text"))
                                .nonArchived(true)
                                .build())
                .notAssigneeUsername(source)
                .build();

        source.clear();

        assertThat(value.notAssigneeUsername()).isEqualTo(List.of("item-0"));
    }

    @Test
    void constructor_shouldCopyNotLabels_whenSourceChanges() {
        final List<String> source = new ArrayList<>(List.of("item-0"));
        final GitLabInstanceMergeRequestsListFilter value = GitLabInstanceMergeRequestsListFilterBuilder.builder(
                        GitLabInstanceMergeRequestsListFilterBuilder.builder()
                                .authorId(3_000_000_000L)
                                .authorUsername("author_username")
                                .assigneeId("text")
                                .assigneeUsername(List.of("assignee_username"))
                                .reviewerUsername("reviewer_username")
                                .labels(List.of("label"))
                                .milestone("milestone")
                                .myReactionEmoji("my_reaction_emoji")
                                .reviewerId("text")
                                .state(GitLabInstanceMergeRequestsListState.OPENED)
                                .orderBy(GitLabInstanceMergeRequestsListOrderBy.CREATED_AT)
                                .sort(GitLabInstanceMergeRequestsListSort.ASC)
                                .withLabelsDetails(true)
                                .withMergeStatusRecheck(true)
                                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                .mergedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                .mergedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                .view(GitLabInstanceMergeRequestsListView.SIMPLE)
                                .scope(GitLabInstanceMergeRequestsListScope.CREATED_BY_ME_DASHED)
                                .sourceBranch("source_branch")
                                .sourceProjectId(3_000_000_000L)
                                .targetBranch("target_branch")
                                .search("search")
                                .in("in")
                                .wip(GitLabInstanceMergeRequestsListWip.YES)
                                .draft(true)
                                .notAuthorId(3_000_000_000L)
                                .notAuthorUsername("not[author_username]")
                                .notAssigneeId("text")
                                .notAssigneeUsername(List.of("not[assignee_username]"))
                                .notReviewerUsername("not[reviewer_username]")
                                .notLabels(List.of("not[labels]"))
                                .notMilestone("not[milestone]")
                                .notMyReactionEmoji("not[my_reaction_emoji]")
                                .notReviewerId(3_000_000_000L)
                                .deployedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                                .deployedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                                .environment("environment")
                                .mergeUserId(3_000_000_000L)
                                .mergeUserUsername("merge_user_username")
                                .approverIds(GitLabInstanceMergeRequestsListApproverIds.of("text"))
                                .approvedByIds(GitLabInstanceMergeRequestsListApprovedByIds.of("text"))
                                .approvedByUsernames(GitLabInstanceMergeRequestsListApprovedByUsernames.of("text"))
                                .nonArchived(true)
                                .build())
                .notLabels(source)
                .build();

        source.clear();

        assertThat(value.notLabels()).isEqualTo(List.of("item-0"));
    }

    @Test
    void toQueryValues_shouldHoldEveryGivenParameterUnderItsWireName() {
        final GitLabInstanceMergeRequestsListFilter filter = GitLabInstanceMergeRequestsListFilterBuilder.builder()
                .authorId(3_000_000_000L)
                .authorUsername("author_username")
                .assigneeId("text")
                .assigneeUsername(List.of("assignee_username"))
                .reviewerUsername("reviewer_username")
                .labels(List.of("label"))
                .milestone("milestone")
                .myReactionEmoji("my_reaction_emoji")
                .reviewerId("text")
                .state(GitLabInstanceMergeRequestsListState.OPENED)
                .orderBy(GitLabInstanceMergeRequestsListOrderBy.CREATED_AT)
                .sort(GitLabInstanceMergeRequestsListSort.ASC)
                .withLabelsDetails(true)
                .withMergeStatusRecheck(true)
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .mergedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .mergedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .view(GitLabInstanceMergeRequestsListView.SIMPLE)
                .scope(GitLabInstanceMergeRequestsListScope.CREATED_BY_ME_DASHED)
                .sourceBranch("source_branch")
                .sourceProjectId(3_000_000_000L)
                .targetBranch("target_branch")
                .search("search")
                .in("in")
                .wip(GitLabInstanceMergeRequestsListWip.YES)
                .draft(true)
                .notAuthorId(3_000_000_000L)
                .notAuthorUsername("not[author_username]")
                .notAssigneeId("text")
                .notAssigneeUsername(List.of("not[assignee_username]"))
                .notReviewerUsername("not[reviewer_username]")
                .notLabels(List.of("not[labels]"))
                .notMilestone("not[milestone]")
                .notMyReactionEmoji("not[my_reaction_emoji]")
                .notReviewerId(3_000_000_000L)
                .deployedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .deployedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .environment("environment")
                .mergeUserId(3_000_000_000L)
                .mergeUserUsername("merge_user_username")
                .approverIds(GitLabInstanceMergeRequestsListApproverIds.of("text"))
                .approvedByIds(GitLabInstanceMergeRequestsListApprovedByIds.of("text"))
                .approvedByUsernames(GitLabInstanceMergeRequestsListApprovedByUsernames.of("text"))
                .nonArchived(true)
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query)
                .containsExactly(
                        Map.entry("author_id", List.of("3000000000")),
                        Map.entry("author_username", List.of("author_username")),
                        Map.entry("assignee_id", List.of("text")),
                        Map.entry("assignee_username[]", List.of("assignee_username")),
                        Map.entry("reviewer_username", List.of("reviewer_username")),
                        Map.entry("labels", List.of("label")),
                        Map.entry("milestone", List.of("milestone")),
                        Map.entry("my_reaction_emoji", List.of("my_reaction_emoji")),
                        Map.entry("reviewer_id", List.of("text")),
                        Map.entry("state", List.of("opened")),
                        Map.entry("order_by", List.of("created_at")),
                        Map.entry("sort", List.of("asc")),
                        Map.entry("with_labels_details", List.of("true")),
                        Map.entry("with_merge_status_recheck", List.of("true")),
                        Map.entry("created_after", List.of("2026-01-01T00:00:00Z")),
                        Map.entry("created_before", List.of("2026-01-01T00:00:00Z")),
                        Map.entry("updated_after", List.of("2026-01-01T00:00:00Z")),
                        Map.entry("updated_before", List.of("2026-01-01T00:00:00Z")),
                        Map.entry("merged_after", List.of("2026-01-01T00:00:00Z")),
                        Map.entry("merged_before", List.of("2026-01-01T00:00:00Z")),
                        Map.entry("view", List.of("simple")),
                        Map.entry("scope", List.of("created-by-me")),
                        Map.entry("source_branch", List.of("source_branch")),
                        Map.entry("source_project_id", List.of("3000000000")),
                        Map.entry("target_branch", List.of("target_branch")),
                        Map.entry("search", List.of("search")),
                        Map.entry("in", List.of("in")),
                        Map.entry("wip", List.of("yes")),
                        Map.entry("draft", List.of("true")),
                        Map.entry("not[author_id]", List.of("3000000000")),
                        Map.entry("not[author_username]", List.of("not[author_username]")),
                        Map.entry("not[assignee_id]", List.of("text")),
                        Map.entry("not[assignee_username][]", List.of("not[assignee_username]")),
                        Map.entry("not[reviewer_username]", List.of("not[reviewer_username]")),
                        Map.entry("not[labels][]", List.of("not[labels]")),
                        Map.entry("not[milestone]", List.of("not[milestone]")),
                        Map.entry("not[my_reaction_emoji]", List.of("not[my_reaction_emoji]")),
                        Map.entry("not[reviewer_id]", List.of("3000000000")),
                        Map.entry("deployed_before", List.of("2026-01-01T00:00:00Z")),
                        Map.entry("deployed_after", List.of("2026-01-01T00:00:00Z")),
                        Map.entry("environment", List.of("environment")),
                        Map.entry("merge_user_id", List.of("3000000000")),
                        Map.entry("merge_user_username", List.of("merge_user_username")),
                        Map.entry("approver_ids", List.of("text")),
                        Map.entry("approved_by_ids", List.of("text")),
                        Map.entry("approved_by_usernames", List.of("text")),
                        Map.entry("non_archived", List.of("true")));
    }

    @Test
    void toQueryValues_shouldSkipNull_whenOnlyOneParameterIsSet() {
        final GitLabInstanceMergeRequestsListFilter filter = GitLabInstanceMergeRequestsListFilterBuilder.builder()
                .authorId(3_000_000_000L)
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsExactly(Map.entry("author_id", List.of("3000000000")));
    }

    @Test
    void toQueryValues_shouldBeEmpty_whenNoParameterIsSet() {
        final GitLabInstanceMergeRequestsListFilter filter = GitLabInstanceMergeRequestsListFilter.empty();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).isEmpty();
    }

    @Test
    void toQueryValues_shouldSendEachValue_whenAssigneeUsernameHasTwo() {
        final GitLabInstanceMergeRequestsListFilter filter = GitLabInstanceMergeRequestsListFilterBuilder.builder(
                        GitLabInstanceMergeRequestsListFilter.empty())
                .assigneeUsername(List.of("a", "b"))
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsEntry("assignee_username[]", List.of("a", "b"));
    }

    @Test
    void toQueryValues_shouldJoinTheValues_whenLabelsHasTwo() {
        final GitLabInstanceMergeRequestsListFilter filter = GitLabInstanceMergeRequestsListFilterBuilder.builder(
                        GitLabInstanceMergeRequestsListFilter.empty())
                .labels(List.of("a", "b"))
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsEntry("labels", List.of("a,b"));
    }

    @Test
    void toQueryValues_shouldSendEachValue_whenNotAssigneeUsernameHasTwo() {
        final GitLabInstanceMergeRequestsListFilter filter = GitLabInstanceMergeRequestsListFilterBuilder.builder(
                        GitLabInstanceMergeRequestsListFilter.empty())
                .notAssigneeUsername(List.of("a", "b"))
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsEntry("not[assignee_username][]", List.of("a", "b"));
    }

    @Test
    void toQueryValues_shouldSendEachValue_whenNotLabelsHasTwo() {
        final GitLabInstanceMergeRequestsListFilter filter = GitLabInstanceMergeRequestsListFilterBuilder.builder(
                        GitLabInstanceMergeRequestsListFilter.empty())
                .notLabels(List.of("a", "b"))
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsEntry("not[labels][]", List.of("a", "b"));
    }

    @Test
    void toQueryValues_shouldSendTheText_whenApproverIdsIsOne() {
        final GitLabInstanceMergeRequestsListFilter filter = GitLabInstanceMergeRequestsListFilterBuilder.builder(
                        GitLabInstanceMergeRequestsListFilter.empty())
                .approverIds(GitLabInstanceMergeRequestsListApproverIds.of("a"))
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsExactly(Map.entry("approver_ids", List.of("a")));
    }

    @Test
    void toQueryValues_shouldSendEachValue_whenApproverIdsHasTwo() {
        final GitLabInstanceMergeRequestsListFilter filter = GitLabInstanceMergeRequestsListFilterBuilder.builder(
                        GitLabInstanceMergeRequestsListFilter.empty())
                .approverIds(GitLabInstanceMergeRequestsListApproverIds.of(List.of(1L, 2L)))
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsExactly(Map.entry("approver_ids[]", List.of("1", "2")));
    }

    @Test
    void toQueryValues_shouldSendTheText_whenApprovedByIdsIsOne() {
        final GitLabInstanceMergeRequestsListFilter filter = GitLabInstanceMergeRequestsListFilterBuilder.builder(
                        GitLabInstanceMergeRequestsListFilter.empty())
                .approvedByIds(GitLabInstanceMergeRequestsListApprovedByIds.of("a"))
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsExactly(Map.entry("approved_by_ids", List.of("a")));
    }

    @Test
    void toQueryValues_shouldSendEachValue_whenApprovedByIdsHasTwo() {
        final GitLabInstanceMergeRequestsListFilter filter = GitLabInstanceMergeRequestsListFilterBuilder.builder(
                        GitLabInstanceMergeRequestsListFilter.empty())
                .approvedByIds(GitLabInstanceMergeRequestsListApprovedByIds.of(List.of(1L, 2L)))
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsExactly(Map.entry("approved_by_ids[]", List.of("1", "2")));
    }

    @Test
    void toQueryValues_shouldSendTheText_whenApprovedByUsernamesIsOne() {
        final GitLabInstanceMergeRequestsListFilter filter = GitLabInstanceMergeRequestsListFilterBuilder.builder(
                        GitLabInstanceMergeRequestsListFilter.empty())
                .approvedByUsernames(GitLabInstanceMergeRequestsListApprovedByUsernames.of("a"))
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsExactly(Map.entry("approved_by_usernames", List.of("a")));
    }

    @Test
    void toQueryValues_shouldSendEachValue_whenApprovedByUsernamesHasTwo() {
        final GitLabInstanceMergeRequestsListFilter filter = GitLabInstanceMergeRequestsListFilterBuilder.builder(
                        GitLabInstanceMergeRequestsListFilter.empty())
                .approvedByUsernames(GitLabInstanceMergeRequestsListApprovedByUsernames.of(List.of("a", "b")))
                .build();

        final Map<String, List<String>> query = filter.toQueryValues();

        assertThat(query).containsExactly(Map.entry("approved_by_usernames[]", List.of("a", "b")));
    }
}
