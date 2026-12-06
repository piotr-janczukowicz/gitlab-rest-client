package io.github.piotr_janczukowicz.gitlab.api.deployments;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabProjectDeploymentsListMergeRequestsFilter(
        @Nullable Long authorId,
        @Nullable String authorUsername,

        @Nullable String assigneeId,
        @Nullable List<String> assigneeUsername,
        @Nullable String reviewerUsername,
        @Nullable List<String> labels,
        @Nullable String milestone,
        @Nullable String myReactionEmoji,

        @Nullable String reviewerId,
        @Nullable GitLabProjectDeploymentsListMergeRequestsState state,
        @Nullable GitLabProjectDeploymentsListMergeRequestsOrderBy orderBy,
        @Nullable GitLabProjectDeploymentsListMergeRequestsSort sort,
        @Nullable Boolean withLabelsDetails,
        @Nullable Boolean withMergeStatusRecheck,
        @Nullable Instant createdAfter,
        @Nullable Instant createdBefore,
        @Nullable Instant updatedAfter,
        @Nullable Instant updatedBefore,
        @Nullable Instant mergedAfter,
        @Nullable Instant mergedBefore,
        @Nullable GitLabProjectDeploymentsListMergeRequestsView view,
        @Nullable GitLabProjectDeploymentsListMergeRequestsScope scope,
        @Nullable String sourceBranch,
        @Nullable Long sourceProjectId,
        @Nullable String targetBranch,
        @Nullable String search,
        @Nullable String in,
        @Deprecated @Nullable GitLabProjectDeploymentsListMergeRequestsWip wip,
        @Nullable Boolean draft,
        @JsonProperty("not[author_id]") @Nullable Long notAuthorId,
        @JsonProperty("not[author_username]") @Nullable String notAuthorUsername,

        @JsonProperty("not[assignee_id]") @Nullable String notAssigneeId,
        @JsonProperty("not[assignee_username]") @Nullable List<String> notAssigneeUsername,
        @JsonProperty("not[reviewer_username]") @Nullable String notReviewerUsername,
        @JsonProperty("not[labels]") @Nullable List<String> notLabels,
        @JsonProperty("not[milestone]") @Nullable String notMilestone,
        @JsonProperty("not[my_reaction_emoji]") @Nullable String notMyReactionEmoji,
        @JsonProperty("not[reviewer_id]") @Nullable Long notReviewerId,
        @Nullable Instant deployedBefore,
        @Nullable Instant deployedAfter,
        @Nullable String environment,
        @Nullable Long mergeUserId,
        @Nullable String mergeUserUsername) {
    public GitLabProjectDeploymentsListMergeRequestsFilter {
        assigneeUsername = ListUtils.copy(assigneeUsername);
        labels = ListUtils.copy(labels);
        notAssigneeUsername = ListUtils.copy(notAssigneeUsername);
        notLabels = ListUtils.copy(notLabels);
    }

    public static GitLabProjectDeploymentsListMergeRequestsFilter empty() {
        return GitLabProjectDeploymentsListMergeRequestsFilterBuilder.builder().build();
    }

    public Map<String, List<String>> toQueryValues() {
        return QueryParameters.builder()
                .value("author_id", authorId)
                .text("author_username", authorUsername)
                .text("assignee_id", assigneeId)
                .repeated("assignee_username[]", assigneeUsername)
                .text("reviewer_username", reviewerUsername)
                .list("labels", labels)
                .text("milestone", milestone)
                .text("my_reaction_emoji", myReactionEmoji)
                .text("reviewer_id", reviewerId)
                .value("state", state, GitLabProjectDeploymentsListMergeRequestsState::value)
                .value("order_by", orderBy, GitLabProjectDeploymentsListMergeRequestsOrderBy::value)
                .value("sort", sort, GitLabProjectDeploymentsListMergeRequestsSort::value)
                .value("with_labels_details", withLabelsDetails)
                .value("with_merge_status_recheck", withMergeStatusRecheck)
                .value("created_after", createdAfter)
                .value("created_before", createdBefore)
                .value("updated_after", updatedAfter)
                .value("updated_before", updatedBefore)
                .value("merged_after", mergedAfter)
                .value("merged_before", mergedBefore)
                .value("view", view, GitLabProjectDeploymentsListMergeRequestsView::value)
                .value("scope", scope, GitLabProjectDeploymentsListMergeRequestsScope::value)
                .text("source_branch", sourceBranch)
                .value("source_project_id", sourceProjectId)
                .text("target_branch", targetBranch)
                .text("search", search)
                .text("in", in)
                .value("wip", wip, GitLabProjectDeploymentsListMergeRequestsWip::value)
                .value("draft", draft)
                .value("not[author_id]", notAuthorId)
                .text("not[author_username]", notAuthorUsername)
                .text("not[assignee_id]", notAssigneeId)
                .repeated("not[assignee_username][]", notAssigneeUsername)
                .text("not[reviewer_username]", notReviewerUsername)
                .repeated("not[labels][]", notLabels)
                .text("not[milestone]", notMilestone)
                .text("not[my_reaction_emoji]", notMyReactionEmoji)
                .value("not[reviewer_id]", notReviewerId)
                .value("deployed_before", deployedBefore)
                .value("deployed_after", deployedAfter)
                .text("environment", environment)
                .value("merge_user_id", mergeUserId)
                .text("merge_user_username", mergeUserUsername)
                .buildValues();
    }
}
