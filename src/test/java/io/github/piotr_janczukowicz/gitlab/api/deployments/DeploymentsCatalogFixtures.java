package io.github.piotr_janczukowicz.gitlab.api.deployments;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabDeploymentStatus;
import java.time.Instant;
import java.util.List;

public final class DeploymentsCatalogFixtures {

    private DeploymentsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabDeploymentApproval deploymentApproval() {
        return GitLabDeploymentApprovalBuilder.builder()
                .user(CommonCatalogFixtures.userBasic())
                .status("approved")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .comment("LGTM")
                .build();
    }

    public static GitLabDeploymentApprovalSummary deploymentApprovalSummary() {
        return GitLabDeploymentApprovalSummaryBuilder.builder()
                .rules(List.of(protectedEnvironmentsApprovalRuleForSummary()))
                .build();
    }

    public static GitLabDeploymentExtended deploymentExtended() {
        return GitLabDeploymentExtendedBuilder.builder()
                .id(3_000_000_000L)
                .iid(3_000_000_000L)
                .ref("main")
                .sha("99d03678b90d914dbb1b109132516d71a4a03ea8")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .user(CommonCatalogFixtures.userBasic())
                .environment(CommonCatalogFixtures.environmentBasic())
                .deployable(CommonCatalogFixtures.ciJob())
                .status(GitLabDeploymentStatus.CREATED)
                .pendingApprovalCount(1)
                .approvals(List.of(deploymentApproval()))
                .approvalSummary(deploymentApprovalSummary())
                .build();
    }

    public static GitLabProjectDeploymentsApprovalPayload projectDeploymentsApprovalPayload() {
        return GitLabProjectDeploymentsApprovalPayloadBuilder.builder()
                .status(GitLabProjectDeploymentsApprovalStatus.APPROVED)
                .comment("comment")
                .representedAs("represented_as")
                .build();
    }

    public static GitLabProjectDeploymentsCreatePayload projectDeploymentsCreatePayload() {
        return GitLabProjectDeploymentsCreatePayloadBuilder.builder()
                .environment("environment")
                .sha("sha")
                .ref("ref")
                .tag(true)
                .status(GitLabDeploymentWriteStatus.RUNNING)
                .build();
    }

    public static GitLabProjectDeploymentsListFilter projectDeploymentsListFilter() {
        return GitLabProjectDeploymentsListFilterBuilder.builder()
                .orderBy(GitLabProjectDeploymentsListOrderBy.ID)
                .sort(GitLabProjectDeploymentsListSort.ASC)
                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .finishedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .finishedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .environment("environment")
                .status(GitLabDeploymentStatus.CREATED)
                .build();
    }

    public static GitLabProjectDeploymentsListMergeRequestsFilter projectDeploymentsListMergeRequestsFilter() {
        return GitLabProjectDeploymentsListMergeRequestsFilterBuilder.builder()
                .authorId(3_000_000_000L)
                .authorUsername("author_username")
                .assigneeId("text")
                .assigneeUsername(List.of("assignee_username"))
                .reviewerUsername("reviewer_username")
                .labels(List.of("label"))
                .milestone("milestone")
                .myReactionEmoji("my_reaction_emoji")
                .reviewerId("text")
                .state(GitLabProjectDeploymentsListMergeRequestsState.OPENED)
                .orderBy(GitLabProjectDeploymentsListMergeRequestsOrderBy.CREATED_AT)
                .sort(GitLabProjectDeploymentsListMergeRequestsSort.ASC)
                .withLabelsDetails(true)
                .withMergeStatusRecheck(true)
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .mergedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .mergedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .view(GitLabProjectDeploymentsListMergeRequestsView.SIMPLE)
                .scope(GitLabProjectDeploymentsListMergeRequestsScope.CREATED_BY_ME_DASHED)
                .sourceBranch("source_branch")
                .sourceProjectId(3_000_000_000L)
                .targetBranch("target_branch")
                .search("search")
                .in("in")
                .wip(GitLabProjectDeploymentsListMergeRequestsWip.YES)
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
                .build();
    }

    public static GitLabProjectDeploymentsUpdatePayload projectDeploymentsUpdatePayload() {
        return GitLabProjectDeploymentsUpdatePayloadBuilder.builder()
                .status(GitLabDeploymentWriteStatus.RUNNING)
                .build();
    }

    public static GitLabProtectedEnvironmentsApprovalRuleForSummary protectedEnvironmentsApprovalRuleForSummary() {
        return GitLabProtectedEnvironmentsApprovalRuleForSummaryBuilder.builder()
                .id(3_000_000_000L)
                .userId(3_000_000_000L)
                .groupId(3_000_000_000L)
                .accessLevel(1)
                .accessLevelDescription("access_level_description")
                .requiredApprovals(1)
                .groupInheritanceType(1)
                .deploymentApprovals(List.of(deploymentApproval()))
                .build();
    }
}
