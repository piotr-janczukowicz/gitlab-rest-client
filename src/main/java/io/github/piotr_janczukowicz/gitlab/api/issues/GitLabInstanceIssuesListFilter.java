package io.github.piotr_janczukowicz.gitlab.api.issues;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceIssuesListFilter(
        @Nullable Boolean withLabelsDetails,
        @Nullable GitLabInstanceIssuesListState state,
        @Nullable Long closedById,
        @Nullable GitLabInstanceIssuesListOrderBy orderBy,
        @Nullable GitLabInstanceIssuesListSort sort,
        @Nullable GitLabInstanceIssuesListDueDate dueDate,
        @Nullable GitLabInstanceIssuesListIssueType issueType,
        @Nullable List<String> labels,
        @Nullable String milestone,
        @Nullable GitLabInstanceIssuesListMilestoneId milestoneId,
        @Nullable List<Long> iids,
        @Nullable String search,
        @Nullable String in,
        @Nullable Long authorId,
        @Nullable String authorUsername,

        @Nullable String assigneeId,
        @Nullable List<String> assigneeUsername,
        @Nullable Instant createdAfter,
        @Nullable Instant createdBefore,
        @Nullable Instant updatedAfter,
        @Nullable Instant updatedBefore,
        @JsonProperty("not[labels]") @Nullable List<String> notLabels,
        @JsonProperty("not[milestone]") @Nullable String notMilestone,
        @JsonProperty("not[milestone_id]") @Nullable GitLabInstanceIssuesListNotMilestoneId notMilestoneId,
        @JsonProperty("not[iids]") @Nullable List<Long> notIids,
        @JsonProperty("not[author_id]") @Nullable Long notAuthorId,
        @JsonProperty("not[author_username]") @Nullable String notAuthorUsername,
        @JsonProperty("not[assignee_id]") @Nullable Long notAssigneeId,
        @JsonProperty("not[assignee_username]") @Nullable List<String> notAssigneeUsername,
        @JsonProperty("not[weight]") @Nullable Integer notWeight,

        @JsonProperty("not[iteration_id]") @Nullable String notIterationId,
        @JsonProperty("not[iteration_title]") @Nullable String notIterationTitle,
        @Nullable GitLabInstanceIssuesListScope scope,
        @Nullable String myReactionEmoji,
        @Nullable Boolean confidential,

        @Nullable String weight,
        @Nullable String epicId,
        @Nullable GitLabInstanceIssuesListHealthStatus healthStatus,

        @Nullable String iterationId,
        @Nullable String iterationTitle,
        @Nullable Boolean nonArchived) {
    public GitLabInstanceIssuesListFilter {
        labels = ListUtils.copy(labels);
        iids = ListUtils.copy(iids);
        assigneeUsername = ListUtils.copy(assigneeUsername);
        notLabels = ListUtils.copy(notLabels);
        notIids = ListUtils.copy(notIids);
        notAssigneeUsername = ListUtils.copy(notAssigneeUsername);
    }

    public static GitLabInstanceIssuesListFilter empty() {
        return GitLabInstanceIssuesListFilterBuilder.builder().build();
    }

    public Map<String, List<String>> toQueryValues() {
        return QueryParameters.builder()
                .value("with_labels_details", withLabelsDetails)
                .value("state", state, GitLabInstanceIssuesListState::value)
                .value("closed_by_id", closedById)
                .value("order_by", orderBy, GitLabInstanceIssuesListOrderBy::value)
                .value("sort", sort, GitLabInstanceIssuesListSort::value)
                .value("due_date", dueDate, GitLabInstanceIssuesListDueDate::value)
                .value("issue_type", issueType, GitLabInstanceIssuesListIssueType::value)
                .list("labels", labels)
                .text("milestone", milestone)
                .value("milestone_id", milestoneId, GitLabInstanceIssuesListMilestoneId::value)
                .list("iids", iids)
                .text("search", search)
                .text("in", in)
                .value("author_id", authorId)
                .text("author_username", authorUsername)
                .text("assignee_id", assigneeId)
                .repeated("assignee_username[]", assigneeUsername)
                .value("created_after", createdAfter)
                .value("created_before", createdBefore)
                .value("updated_after", updatedAfter)
                .value("updated_before", updatedBefore)
                .repeated("not[labels][]", notLabels)
                .text("not[milestone]", notMilestone)
                .value("not[milestone_id]", notMilestoneId, GitLabInstanceIssuesListNotMilestoneId::value)
                .repeated("not[iids][]", notIids)
                .value("not[author_id]", notAuthorId)
                .text("not[author_username]", notAuthorUsername)
                .value("not[assignee_id]", notAssigneeId)
                .repeated("not[assignee_username][]", notAssigneeUsername)
                .value("not[weight]", notWeight)
                .text("not[iteration_id]", notIterationId)
                .text("not[iteration_title]", notIterationTitle)
                .value("scope", scope, GitLabInstanceIssuesListScope::value)
                .text("my_reaction_emoji", myReactionEmoji)
                .value("confidential", confidential)
                .text("weight", weight)
                .text("epic_id", epicId)
                .value("health_status", healthStatus, GitLabInstanceIssuesListHealthStatus::value)
                .text("iteration_id", iterationId)
                .text("iteration_title", iterationTitle)
                .value("non_archived", nonArchived)
                .buildValues();
    }
}
