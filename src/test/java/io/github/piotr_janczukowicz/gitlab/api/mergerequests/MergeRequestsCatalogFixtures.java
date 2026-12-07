package io.github.piotr_janczukowicz.gitlab.api.mergerequests;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabMergeRequestState;
import java.time.Instant;
import java.util.List;
import java.util.Map;

public final class MergeRequestsCatalogFixtures {

    private MergeRequestsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabAiSuggestedReviewer aiSuggestedReviewer() {
        return GitLabAiSuggestedReviewerBuilder.builder()
                .user(CommonCatalogFixtures.userBasic())
                .reason("Authored most of the changed files.")
                .approvalRule(Map.of("key", "value"))
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabGroupMergeRequestsListFilter groupMergeRequestsListFilter() {
        return GitLabGroupMergeRequestsListFilterBuilder.builder()
                .authorId(3_000_000_000L)
                .authorUsername("author_username")
                .assigneeId("text")
                .assigneeUsername(List.of("assignee_username"))
                .reviewerUsername("reviewer_username")
                .labels(List.of("label"))
                .milestone("milestone")
                .myReactionEmoji("my_reaction_emoji")
                .reviewerId("text")
                .state(GitLabGroupMergeRequestsListState.OPENED)
                .orderBy(GitLabGroupMergeRequestsListOrderBy.CREATED_AT)
                .sort(GitLabGroupMergeRequestsListSort.ASC)
                .withLabelsDetails(true)
                .withMergeStatusRecheck(true)
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .mergedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .mergedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .view(GitLabGroupMergeRequestsListView.SIMPLE)
                .scope(GitLabGroupMergeRequestsListScope.CREATED_BY_ME_DASHED)
                .sourceBranch("source_branch")
                .sourceProjectId(3_000_000_000L)
                .targetBranch("target_branch")
                .search("search")
                .in("in")
                .wip(GitLabGroupMergeRequestsListWip.YES)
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
                .approverIds(GitLabGroupMergeRequestsListApproverIds.of("text"))
                .approvedByIds(GitLabGroupMergeRequestsListApprovedByIds.of("text"))
                .approvedByUsernames(GitLabGroupMergeRequestsListApprovedByUsernames.of("text"))
                .nonArchived(true)
                .build();
    }

    public static GitLabInstanceMergeRequestsListFilter instanceMergeRequestsListFilter() {
        return GitLabInstanceMergeRequestsListFilterBuilder.builder()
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
    }

    public static GitLabMergeRequestApprovalState mergeRequestApprovalState() {
        return GitLabMergeRequestApprovalStateBuilder.builder()
                .approvalRulesOverwritten(true)
                .rules(List.of(mergeRequestApprovalStateRule()))
                .build();
    }

    public static GitLabMergeRequestApprovalStateRule mergeRequestApprovalStateRule() {
        return GitLabMergeRequestApprovalStateRuleBuilder.builder()
                .id(3_000_000_000L)
                .name("QA")
                .ruleType("regular")
                .eligibleApprovers(List.of(CommonCatalogFixtures.userBasic()))
                .approvalsRequired(1)
                .users(List.of(CommonCatalogFixtures.userBasic()))
                .groups(List.of(CommonCatalogFixtures.group()))
                .containsHiddenGroups(true)
                .reportType("report_type")
                .section("Backend")
                .sourceRule(CommonCatalogFixtures.mergeRequestApprovalRuleSourceRule())
                .overridden(true)
                .codeOwner(true)
                .approvedBy(List.of(CommonCatalogFixtures.userBasic()))
                .approved(true)
                .build();
    }

    public static GitLabMergeRequestChanges mergeRequestChanges() {
        return GitLabMergeRequestChangesBuilder.builder()
                .id(3_000_000_000L)
                .iid(3_000_000_000L)
                .projectId(3_000_000_000L)
                .title("Impedit et ut et dolores vero provident ullam est")
                .description("Repellendus impedit et vel velit dignissimos.")
                .state(GitLabMergeRequestState.OPENED)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .mergedBy(CommonCatalogFixtures.userBasic())
                .mergeUser(CommonCatalogFixtures.userBasic())
                .mergedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .closedBy(CommonCatalogFixtures.userBasic())
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .titleHtml("title_html")
                .descriptionHtml("description_html")
                .targetBranch("target_branch")
                .sourceBranch("source_branch")
                .userNotesCount(1)
                .upvotes(1)
                .downvotes(1)
                .author(CommonCatalogFixtures.mergeRequestAuthor())
                .assignees(List.of(CommonCatalogFixtures.userBasic()))
                .assignee(CommonCatalogFixtures.userBasic())
                .reviewers(List.of(CommonCatalogFixtures.userBasic()))
                .sourceProjectId(3_000_000_000L)
                .targetProjectId(3_000_000_000L)
                .labels(List.of("label"))
                .draft(true)
                .imported(true)
                .importedFrom("bitbucket")
                .workInProgress(true)
                .milestone(CommonCatalogFixtures.milestone())
                .mergeWhenPipelineSucceeds(true)
                .mergeStatus("unchecked")
                .detailedMergeStatus("mergeable")
                .mergeAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .sha("1234abcd")
                .mergeCommitSha("1234abcd")
                .squashCommitSha("1234abcd")
                .discussionLocked(true)
                .shouldRemoveSourceBranch(true)
                .forceRemoveSourceBranch(true)
                .preparedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .allowCollaboration(true)
                .allowMaintainerToPush(true)
                .reference("!1")
                .references(CommonCatalogFixtures.issuableReferences())
                .webUrl("https://gitlab.example.com/my-group/my-project/-/merge_requests/1")
                .timeStats(CommonCatalogFixtures.issuableTimeStats())
                .squash(true)
                .squashOnMerge(true)
                .taskCompletionStatus(CommonCatalogFixtures.taskCompletionStatus())
                .hasConflicts(true)
                .blockingDiscussionsResolved(true)
                .approvalsBeforeMerge(1)
                .subscribed(true)
                .changesCount("1")
                .latestBuildStartedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .latestBuildFinishedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .firstDeployedToProductionAt(Instant.parse("2026-01-01T00:00:00Z"))
                .pipeline(CommonCatalogFixtures.ciPipelineBasic())
                .headPipeline(CommonCatalogFixtures.ciPipeline())
                .diffRefs(CommonCatalogFixtures.diffRefs())
                .mergeError("Merge error")
                .rebaseInProgress(true)
                .divergedCommitsCount(1)
                .firstContribution(true)
                .lockVersion(1)
                .user(mergeRequestChangesUser())
                .changes(List.of(CommonCatalogFixtures.diff()))
                .overflow(true)
                .build();
    }

    public static GitLabMergeRequestChangesUser mergeRequestChangesUser() {
        return GitLabMergeRequestChangesUserBuilder.builder().canMerge(true).build();
    }

    public static GitLabMergeRequestDependency mergeRequestDependency() {
        return GitLabMergeRequestDependencyBuilder.builder()
                .id(3_000_000_000L)
                .blockingMergeRequest(CommonCatalogFixtures.mergeRequestBasic())
                .blockedMergeRequest(CommonCatalogFixtures.mergeRequestBasic())
                .projectId(3_000_000_000L)
                .build();
    }

    public static GitLabMergeRequestDiff mergeRequestDiff() {
        return GitLabMergeRequestDiffBuilder.builder()
                .id(3_000_000_000L)
                .headCommitSha("1234abcd")
                .baseCommitSha("1234abcd")
                .startCommitSha("1234abcd")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .mergeRequestId(3_000_000_000L)
                .state("collected")
                .realSize("1")
                .patchIdSha("1234abcd")
                .build();
    }

    public static GitLabMergeRequestDiffFull mergeRequestDiffFull() {
        return GitLabMergeRequestDiffFullBuilder.builder()
                .id(3_000_000_000L)
                .headCommitSha("1234abcd")
                .baseCommitSha("1234abcd")
                .startCommitSha("1234abcd")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .mergeRequestId(3_000_000_000L)
                .state("collected")
                .realSize("1")
                .patchIdSha("1234abcd")
                .commits(List.of(CommonCatalogFixtures.commit()))
                .diffs(List.of(CommonCatalogFixtures.diff()))
                .build();
    }

    public static GitLabMergeRequestReviewer mergeRequestReviewer() {
        return GitLabMergeRequestReviewerBuilder.builder()
                .user(CommonCatalogFixtures.userBasic())
                .state("unreviewed")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabMergeRequestsStatusCheckResponse mergeRequestsStatusCheckResponse() {
        return GitLabMergeRequestsStatusCheckResponseBuilder.builder()
                .id(3_000_000_000L)
                .mergeRequest(CommonCatalogFixtures.mergeRequest())
                .externalStatusCheck(mergeRequestsStatusCheckResponseExternalStatusCheck())
                .build();
    }

    public static GitLabMergeRequestsStatusCheckResponseExternalStatusCheck
            mergeRequestsStatusCheckResponseExternalStatusCheck() {
        return GitLabMergeRequestsStatusCheckResponseExternalStatusCheckBuilder.builder()
                .id(3_000_000_000L)
                .name("QA")
                .externalUrl("https://www.example.com")
                .build();
    }

    public static GitLabProjectMergeRequestsAddSpentTimePayload projectMergeRequestsAddSpentTimePayload() {
        return GitLabProjectMergeRequestsAddSpentTimePayloadBuilder.builder()
                .duration("duration")
                .build();
    }

    public static GitLabProjectMergeRequestsApprovePayload projectMergeRequestsApprovePayload() {
        return GitLabProjectMergeRequestsApprovePayloadBuilder.builder()
                .sha("sha")
                .publishReview(true)
                .approvalPassword("secret")
                .build();
    }

    public static GitLabProjectMergeRequestsCreateBlockPayload projectMergeRequestsCreateBlockPayload() {
        return GitLabProjectMergeRequestsCreateBlockPayloadBuilder.builder()
                .blockingMergeRequestId(3_000_000_000L)
                .blockingProjectId(GitLabProjectMergeRequestsCreateBlockBlockingProjectId.of("text"))
                .build();
    }

    public static GitLabProjectMergeRequestsCreatePayload projectMergeRequestsCreatePayload() {
        return GitLabProjectMergeRequestsCreatePayloadBuilder.builder()
                .title("title")
                .sourceBranch("source_branch")
                .targetBranch("target_branch")
                .targetProjectId(3_000_000_000L)
                .assigneeId(3_000_000_000L)
                .assigneeIds(List.of(3_000_000_000L))
                .reviewerIds(List.of(3_000_000_000L))
                .description("description")
                .labels(List.of("label"))
                .addLabels(List.of("add_label"))
                .removeLabels(List.of("remove_label"))
                .milestoneId(3_000_000_000L)
                .removeSourceBranch(true)
                .allowCollaboration(true)
                .allowMaintainerToPush(true)
                .squash(true)
                .mergeAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .approvalsBeforeMerge(1)
                .build();
    }

    public static GitLabProjectMergeRequestsCreatePipelinePayload projectMergeRequestsCreatePipelinePayload() {
        return GitLabProjectMergeRequestsCreatePipelinePayloadBuilder.builder()
                .async(true)
                .build();
    }

    public static GitLabProjectMergeRequestsCreateStatusCheckResponsePayload
            projectMergeRequestsCreateStatusCheckResponsePayload() {
        return GitLabProjectMergeRequestsCreateStatusCheckResponsePayloadBuilder.builder()
                .externalStatusCheckId(3_000_000_000L)
                .sha("5957a570eee0ac4580ec027fb874ad7514d1e576")
                .status(GitLabProjectMergeRequestsCreateStatusCheckResponseStatus.PASSED)
                .build();
    }

    public static GitLabProjectMergeRequestsGetChangesFilter projectMergeRequestsGetChangesFilter() {
        return GitLabProjectMergeRequestsGetChangesFilterBuilder.builder()
                .unidiff(true)
                .build();
    }

    public static GitLabProjectMergeRequestsGetFilter projectMergeRequestsGetFilter() {
        return GitLabProjectMergeRequestsGetFilterBuilder.builder()
                .renderHtml(true)
                .includeDivergedCommitsCount(true)
                .includeRebaseInProgress(true)
                .build();
    }

    public static GitLabProjectMergeRequestsGetVersionFilter projectMergeRequestsGetVersionFilter() {
        return GitLabProjectMergeRequestsGetVersionFilterBuilder.builder()
                .unidiff(true)
                .build();
    }

    public static GitLabProjectMergeRequestsListDiffsFilter projectMergeRequestsListDiffsFilter() {
        return GitLabProjectMergeRequestsListDiffsFilterBuilder.builder()
                .unidiff(true)
                .build();
    }

    public static GitLabProjectMergeRequestsListFilter projectMergeRequestsListFilter() {
        return GitLabProjectMergeRequestsListFilterBuilder.builder()
                .authorId(3_000_000_000L)
                .authorUsername("author_username")
                .assigneeId("text")
                .assigneeUsername(List.of("assignee_username"))
                .reviewerUsername("reviewer_username")
                .labels(List.of("label"))
                .milestone("milestone")
                .myReactionEmoji("my_reaction_emoji")
                .reviewerId("text")
                .state(GitLabProjectMergeRequestsListState.OPENED)
                .orderBy(GitLabProjectMergeRequestsListOrderBy.CREATED_AT)
                .sort(GitLabProjectMergeRequestsListSort.ASC)
                .withLabelsDetails(true)
                .withMergeStatusRecheck(true)
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .mergedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .mergedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .view(GitLabProjectMergeRequestsListView.SIMPLE)
                .scope(GitLabProjectMergeRequestsListScope.CREATED_BY_ME_DASHED)
                .sourceBranch("source_branch")
                .sourceProjectId(3_000_000_000L)
                .targetBranch("target_branch")
                .search("search")
                .in("in")
                .wip(GitLabProjectMergeRequestsListWip.YES)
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
                .approverIds(GitLabProjectMergeRequestsListApproverIds.of("text"))
                .approvedByIds(GitLabProjectMergeRequestsListApprovedByIds.of("text"))
                .approvedByUsernames(GitLabProjectMergeRequestsListApprovedByUsernames.of("text"))
                .iids(List.of(3_000_000_000L))
                .build();
    }

    public static GitLabProjectMergeRequestsMergePayload projectMergeRequestsMergePayload() {
        return GitLabProjectMergeRequestsMergePayloadBuilder.builder()
                .mergeCommitMessage("merge_commit_message")
                .squashCommitMessage("squash_commit_message")
                .shouldRemoveSourceBranch(true)
                .mergeWhenPipelineSucceeds(true)
                .autoMerge(true)
                .sha("sha")
                .squash(true)
                .skipMergeTrain(true)
                .build();
    }

    public static GitLabProjectMergeRequestsRebasePayload projectMergeRequestsRebasePayload() {
        return GitLabProjectMergeRequestsRebasePayloadBuilder.builder()
                .skipCi(true)
                .build();
    }

    public static GitLabProjectMergeRequestsTimeEstimatePayload projectMergeRequestsTimeEstimatePayload() {
        return GitLabProjectMergeRequestsTimeEstimatePayloadBuilder.builder()
                .duration("3h30m")
                .build();
    }

    public static GitLabProjectMergeRequestsUpdatePayload projectMergeRequestsUpdatePayload() {
        return GitLabProjectMergeRequestsUpdatePayloadBuilder.builder()
                .title("title")
                .lockVersion(1)
                .approvalsBeforeMerge(1)
                .build();
    }

    public static GitLabProjectSuggestedReviewerCreatePayload projectSuggestedReviewerCreatePayload() {
        return GitLabProjectSuggestedReviewerCreatePayloadBuilder.builder()
                .suggestions(List.of(projectSuggestedReviewerCreateSuggestion()))
                .build();
    }

    public static GitLabProjectSuggestedReviewerCreateSuggestion projectSuggestedReviewerCreateSuggestion() {
        return GitLabProjectSuggestedReviewerCreateSuggestionBuilder.builder()
                .userId(3_000_000_000L)
                .reason("reason")
                .approvalRuleId(3_000_000_000L)
                .approvalRuleType(GitLabProjectSuggestedReviewerCreateSuggestionApprovalRuleType.MERGE_REQUEST_RULE)
                .build();
    }
}
