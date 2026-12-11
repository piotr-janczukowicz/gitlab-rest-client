package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static io.github.piotr_janczukowicz.util.ValidationUtils.requireBetween;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMaxLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireMinLength;
import static io.github.piotr_janczukowicz.util.ValidationUtils.requireSizeAtMost;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import io.github.piotr_janczukowicz.http.uri.QueryParameters;
import io.github.piotr_janczukowicz.util.ListUtils;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.jspecify.annotations.Nullable;

@JsonInclude(JsonInclude.Include.NON_NULL)
public record GitLabInstanceWorkItemsListNamespacesWorkItemsFilter(
        @Nullable String cursor,
        @Nullable List<Long> ids,
        @Nullable List<String> iids,
        @Nullable GitLabInstanceWorkItemsListNamespacesWorkItemsState state,
        @Nullable List<Long> workItemTypeIds,
        @Nullable List<String> workItemTypeNames,
        @Nullable String authorUsername,
        @Nullable List<String> assigneeUsernames,
        @Nullable GitLabInstanceWorkItemsListNamespacesWorkItemsAssigneeWildcardId assigneeWildcardId,
        @Nullable List<String> labelName,
        @Nullable List<String> milestoneTitle,
        @Nullable GitLabInstanceWorkItemsListNamespacesWorkItemsMilestoneWildcardId milestoneWildcardId,
        @Nullable String myReactionEmoji,
        @Nullable Instant createdBefore,
        @Nullable Instant createdAfter,
        @Nullable Instant updatedBefore,
        @Nullable Instant updatedAfter,
        @Nullable Instant closedBefore,
        @Nullable Instant closedAfter,
        @Nullable Instant dueBefore,
        @Nullable Instant dueAfter,

        @JsonProperty("relative_date_filters[created_after][amount]") @Nullable Integer relativeDateFiltersCreatedAfterAmount,

        @JsonProperty("relative_date_filters[created_after][unit]") @Nullable GitLabWorkItemsRelativeDateFiltersCreatedAfterUnit relativeDateFiltersCreatedAfterUnit,

        @JsonProperty("relative_date_filters[created_before][amount]") @Nullable Integer relativeDateFiltersCreatedBeforeAmount,

        @JsonProperty("relative_date_filters[created_before][unit]") @Nullable GitLabWorkItemsRelativeDateFiltersCreatedBeforeUnit relativeDateFiltersCreatedBeforeUnit,

        @JsonProperty("relative_date_filters[updated_after][amount]") @Nullable Integer relativeDateFiltersUpdatedAfterAmount,

        @JsonProperty("relative_date_filters[updated_after][unit]") @Nullable GitLabWorkItemsRelativeDateFiltersUpdatedAfterUnit relativeDateFiltersUpdatedAfterUnit,

        @JsonProperty("relative_date_filters[updated_before][amount]") @Nullable Integer relativeDateFiltersUpdatedBeforeAmount,

        @JsonProperty("relative_date_filters[updated_before][unit]") @Nullable GitLabWorkItemsRelativeDateFiltersUpdatedBeforeUnit relativeDateFiltersUpdatedBeforeUnit,

        @JsonProperty("relative_date_filters[closed_after][amount]") @Nullable Integer relativeDateFiltersClosedAfterAmount,

        @JsonProperty("relative_date_filters[closed_after][unit]") @Nullable GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersClosedAfterUnit
                relativeDateFiltersClosedAfterUnit,

        @JsonProperty("relative_date_filters[closed_before][amount]") @Nullable Integer relativeDateFiltersClosedBeforeAmount,

        @JsonProperty("relative_date_filters[closed_before][unit]") @Nullable GitLabWorkItemsRelativeDateFiltersClosedBeforeUnit relativeDateFiltersClosedBeforeUnit,

        @JsonProperty("relative_date_filters[due_after][amount]") @Nullable Integer relativeDateFiltersDueAfterAmount,

        @JsonProperty("relative_date_filters[due_after][unit]") @Nullable GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersDueAfterUnit relativeDateFiltersDueAfterUnit,

        @JsonProperty("relative_date_filters[due_before][amount]") @Nullable Integer relativeDateFiltersDueBeforeAmount,

        @JsonProperty("relative_date_filters[due_before][unit]") @Nullable GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersDueBeforeUnit relativeDateFiltersDueBeforeUnit,

        @Nullable String search,
        @Nullable List<GitLabInstanceWorkItemsListNamespacesWorkItemsIn> in,
        @JsonProperty("timeframe[start]") @Nullable LocalDate timeframeStart,
        @JsonProperty("timeframe[end]") @Nullable LocalDate timeframeEnd,
        @Nullable Boolean confidential,
        @Nullable GitLabInstanceWorkItemsListNamespacesWorkItemsSubscribed subscribed,
        @Nullable List<Long> parentIds,
        @Nullable GitLabInstanceWorkItemsListNamespacesWorkItemsParentWildcardId parentWildcardId,
        @Nullable Boolean includeDescendantWorkItems,
        @Nullable List<String> releaseTag,
        @Nullable GitLabInstanceWorkItemsListNamespacesWorkItemsReleaseTagWildcardId releaseTagWildcardId,
        @Nullable String crmContactId,
        @Nullable String crmOrganizationId,
        @JsonProperty("not[assignee_usernames]") @Nullable List<String> notAssigneeUsernames,
        @JsonProperty("not[author_username]") @Nullable List<String> notAuthorUsername,
        @JsonProperty("not[label_name]") @Nullable List<String> notLabelName,
        @JsonProperty("not[milestone_title]") @Nullable List<String> notMilestoneTitle,

        @JsonProperty("not[milestone_wildcard_id]") @Nullable GitLabInstanceWorkItemsListNamespacesWorkItemsNotMilestoneWildcardId notMilestoneWildcardId,

        @JsonProperty("not[my_reaction_emoji]") @Nullable String notMyReactionEmoji,
        @JsonProperty("not[parent_ids]") @Nullable List<Long> notParentIds,
        @JsonProperty("not[release_tag]") @Nullable List<String> notReleaseTag,
        @JsonProperty("not[work_item_type_ids]") @Nullable List<Long> notWorkItemTypeIds,
        @JsonProperty("not[work_item_type_names]") @Nullable List<String> notWorkItemTypeNames,
        @JsonProperty("not[iteration_id]") @Nullable Long notIterationId,

        @JsonProperty("not[iteration_wildcard_id]") @Nullable GitLabInstanceWorkItemsListNamespacesWorkItemsNotIterationWildcardId notIterationWildcardId,

        @JsonProperty("not[health_status_filter]") @Nullable List<GitLabInstanceWorkItemsListNamespacesWorkItemsNotHealthStatusFilter> notHealthStatusFilter,

        @JsonProperty("not[weight]") @Nullable String notWeight,
        @JsonProperty("or[assignee_usernames]") @Nullable List<String> orAssigneeUsernames,
        @JsonProperty("or[author_usernames]") @Nullable List<String> orAuthorUsernames,
        @JsonProperty("or[label_names]") @Nullable List<String> orLabelNames,
        @Nullable Long iterationId,
        @Nullable GitLabInstanceWorkItemsListNamespacesWorkItemsIterationWildcardId iterationWildcardId,
        @Nullable List<Long> iterationCadenceId,
        @Nullable GitLabInstanceWorkItemsListNamespacesWorkItemsHealthStatusFilter healthStatusFilter,
        @Nullable String weight,
        @Nullable GitLabInstanceWorkItemsListNamespacesWorkItemsWeightWildcardId weightWildcardId,

        @JsonProperty("custom_field[][custom_field_id]") @Nullable Long customFieldCustomFieldId,

        @JsonProperty("custom_field[][custom_field_name]") @Nullable String customFieldCustomFieldName,

        @JsonProperty("custom_field[][selected_option_ids]") @Nullable List<Long> customFieldSelectedOptionIds,

        @JsonProperty("custom_field[][selected_option_values]") @Nullable List<String> customFieldSelectedOptionValues,

        @JsonProperty("status[id]") @Nullable Long statusId,
        @JsonProperty("status[name]") @Nullable String statusName,

        @JsonProperty("verification_status_widget[verification_status]") @Nullable GitLabWorkItemsVerificationStatusWidgetVerificationStatus verificationStatusWidgetVerificationStatus,

        @JsonProperty("progress_widget[greater_than_or_equal_to]") @Nullable Integer progressWidgetGreaterThanOrEqualTo,

        @JsonProperty("progress_widget[less_than_or_equal_to]") @Nullable Integer progressWidgetLessThanOrEqualTo,

        @Nullable GitLabInstanceWorkItemsListNamespacesWorkItemsOrderBy orderBy,
        @Nullable GitLabInstanceWorkItemsListNamespacesWorkItemsSort sort,
        @Nullable String fields,
        @Nullable String features,
        @Nullable Boolean includeAncestors,
        @Nullable Boolean includeDescendants,
        @Nullable Boolean includeArchived) {
    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilter {
        requireMaxLength(cursor, 1024, "cursor");
        ids = ListUtils.copy(requireSizeAtMost(ids, 100, "ids"));
        iids = ListUtils.copy(requireSizeAtMost(iids, 100, "iids"));
        workItemTypeIds = ListUtils.copy(requireSizeAtMost(workItemTypeIds, 100, "workItemTypeIds"));
        workItemTypeNames = ListUtils.copy(requireSizeAtMost(workItemTypeNames, 100, "workItemTypeNames"));
        assigneeUsernames = ListUtils.copy(requireSizeAtMost(assigneeUsernames, 100, "assigneeUsernames"));
        labelName = ListUtils.copy(requireSizeAtMost(labelName, 100, "labelName"));
        milestoneTitle = ListUtils.copy(requireSizeAtMost(milestoneTitle, 100, "milestoneTitle"));
        requireBetween(relativeDateFiltersCreatedAfterAmount, -9999, 9999, "relativeDateFiltersCreatedAfterAmount");
        requireBetween(relativeDateFiltersCreatedBeforeAmount, -9999, 9999, "relativeDateFiltersCreatedBeforeAmount");
        requireBetween(relativeDateFiltersUpdatedAfterAmount, -9999, 9999, "relativeDateFiltersUpdatedAfterAmount");
        requireBetween(relativeDateFiltersUpdatedBeforeAmount, -9999, 9999, "relativeDateFiltersUpdatedBeforeAmount");
        requireBetween(relativeDateFiltersClosedAfterAmount, -9999, 9999, "relativeDateFiltersClosedAfterAmount");
        requireBetween(relativeDateFiltersClosedBeforeAmount, -9999, 9999, "relativeDateFiltersClosedBeforeAmount");
        requireBetween(relativeDateFiltersDueAfterAmount, -9999, 9999, "relativeDateFiltersDueAfterAmount");
        requireBetween(relativeDateFiltersDueBeforeAmount, -9999, 9999, "relativeDateFiltersDueBeforeAmount");
        in = ListUtils.copy(in);
        parentIds = ListUtils.copy(requireSizeAtMost(parentIds, 100, "parentIds"));
        releaseTag = ListUtils.copy(requireSizeAtMost(releaseTag, 100, "releaseTag"));
        notAssigneeUsernames = ListUtils.copy(requireSizeAtMost(notAssigneeUsernames, 100, "notAssigneeUsernames"));
        notAuthorUsername = ListUtils.copy(requireSizeAtMost(notAuthorUsername, 100, "notAuthorUsername"));
        notLabelName = ListUtils.copy(requireSizeAtMost(notLabelName, 100, "notLabelName"));
        notMilestoneTitle = ListUtils.copy(requireSizeAtMost(notMilestoneTitle, 100, "notMilestoneTitle"));
        notParentIds = ListUtils.copy(requireSizeAtMost(notParentIds, 100, "notParentIds"));
        notReleaseTag = ListUtils.copy(requireSizeAtMost(notReleaseTag, 100, "notReleaseTag"));
        notWorkItemTypeIds = ListUtils.copy(requireSizeAtMost(notWorkItemTypeIds, 100, "notWorkItemTypeIds"));
        notWorkItemTypeNames = ListUtils.copy(requireSizeAtMost(notWorkItemTypeNames, 100, "notWorkItemTypeNames"));
        notHealthStatusFilter = ListUtils.copy(requireSizeAtMost(notHealthStatusFilter, 100, "notHealthStatusFilter"));
        orAssigneeUsernames = ListUtils.copy(requireSizeAtMost(orAssigneeUsernames, 100, "orAssigneeUsernames"));
        orAuthorUsernames = ListUtils.copy(requireSizeAtMost(orAuthorUsernames, 100, "orAuthorUsernames"));
        orLabelNames = ListUtils.copy(requireSizeAtMost(orLabelNames, 100, "orLabelNames"));
        iterationCadenceId = ListUtils.copy(requireSizeAtMost(iterationCadenceId, 100, "iterationCadenceId"));
        requireMinLength(customFieldCustomFieldName, 1, "customFieldCustomFieldName");
        customFieldSelectedOptionIds =
                ListUtils.copy(requireSizeAtMost(customFieldSelectedOptionIds, 100, "customFieldSelectedOptionIds"));
        customFieldSelectedOptionValues = ListUtils.copy(
                requireSizeAtMost(customFieldSelectedOptionValues, 100, "customFieldSelectedOptionValues"));
        requireBetween(progressWidgetGreaterThanOrEqualTo, 0, 100, "progressWidgetGreaterThanOrEqualTo");
        requireBetween(progressWidgetLessThanOrEqualTo, 0, 100, "progressWidgetLessThanOrEqualTo");
    }

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsFilter empty() {
        return GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder.builder()
                .build();
    }

    public Map<String, String> toQueryParameters() {
        return QueryParameters.builder()
                .text("cursor", cursor)
                .list("ids", ids)
                .list("iids", iids)
                .value("state", state, GitLabInstanceWorkItemsListNamespacesWorkItemsState::value)
                .list("work_item_type_ids", workItemTypeIds)
                .list("work_item_type_names", workItemTypeNames)
                .text("author_username", authorUsername)
                .list("assignee_usernames", assigneeUsernames)
                .value(
                        "assignee_wildcard_id",
                        assigneeWildcardId,
                        GitLabInstanceWorkItemsListNamespacesWorkItemsAssigneeWildcardId::value)
                .list("label_name", labelName)
                .list("milestone_title", milestoneTitle)
                .value(
                        "milestone_wildcard_id",
                        milestoneWildcardId,
                        GitLabInstanceWorkItemsListNamespacesWorkItemsMilestoneWildcardId::value)
                .text("my_reaction_emoji", myReactionEmoji)
                .value("created_before", createdBefore)
                .value("created_after", createdAfter)
                .value("updated_before", updatedBefore)
                .value("updated_after", updatedAfter)
                .value("closed_before", closedBefore)
                .value("closed_after", closedAfter)
                .value("due_before", dueBefore)
                .value("due_after", dueAfter)
                .value("relative_date_filters[created_after][amount]", relativeDateFiltersCreatedAfterAmount)
                .value(
                        "relative_date_filters[created_after][unit]",
                        relativeDateFiltersCreatedAfterUnit,
                        GitLabWorkItemsRelativeDateFiltersCreatedAfterUnit::value)
                .value("relative_date_filters[created_before][amount]", relativeDateFiltersCreatedBeforeAmount)
                .value(
                        "relative_date_filters[created_before][unit]",
                        relativeDateFiltersCreatedBeforeUnit,
                        GitLabWorkItemsRelativeDateFiltersCreatedBeforeUnit::value)
                .value("relative_date_filters[updated_after][amount]", relativeDateFiltersUpdatedAfterAmount)
                .value(
                        "relative_date_filters[updated_after][unit]",
                        relativeDateFiltersUpdatedAfterUnit,
                        GitLabWorkItemsRelativeDateFiltersUpdatedAfterUnit::value)
                .value("relative_date_filters[updated_before][amount]", relativeDateFiltersUpdatedBeforeAmount)
                .value(
                        "relative_date_filters[updated_before][unit]",
                        relativeDateFiltersUpdatedBeforeUnit,
                        GitLabWorkItemsRelativeDateFiltersUpdatedBeforeUnit::value)
                .value("relative_date_filters[closed_after][amount]", relativeDateFiltersClosedAfterAmount)
                .value(
                        "relative_date_filters[closed_after][unit]",
                        relativeDateFiltersClosedAfterUnit,
                        GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersClosedAfterUnit::value)
                .value("relative_date_filters[closed_before][amount]", relativeDateFiltersClosedBeforeAmount)
                .value(
                        "relative_date_filters[closed_before][unit]",
                        relativeDateFiltersClosedBeforeUnit,
                        GitLabWorkItemsRelativeDateFiltersClosedBeforeUnit::value)
                .value("relative_date_filters[due_after][amount]", relativeDateFiltersDueAfterAmount)
                .value(
                        "relative_date_filters[due_after][unit]",
                        relativeDateFiltersDueAfterUnit,
                        GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersDueAfterUnit::value)
                .value("relative_date_filters[due_before][amount]", relativeDateFiltersDueBeforeAmount)
                .value(
                        "relative_date_filters[due_before][unit]",
                        relativeDateFiltersDueBeforeUnit,
                        GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersDueBeforeUnit::value)
                .text("search", search)
                .list("in", in, GitLabInstanceWorkItemsListNamespacesWorkItemsIn::value)
                .value("timeframe[start]", timeframeStart)
                .value("timeframe[end]", timeframeEnd)
                .value("confidential", confidential)
                .value("subscribed", subscribed, GitLabInstanceWorkItemsListNamespacesWorkItemsSubscribed::value)
                .list("parent_ids", parentIds)
                .value(
                        "parent_wildcard_id",
                        parentWildcardId,
                        GitLabInstanceWorkItemsListNamespacesWorkItemsParentWildcardId::value)
                .value("include_descendant_work_items", includeDescendantWorkItems)
                .list("release_tag", releaseTag)
                .value(
                        "release_tag_wildcard_id",
                        releaseTagWildcardId,
                        GitLabInstanceWorkItemsListNamespacesWorkItemsReleaseTagWildcardId::value)
                .text("crm_contact_id", crmContactId)
                .text("crm_organization_id", crmOrganizationId)
                .list("not[assignee_usernames]", notAssigneeUsernames)
                .list("not[author_username]", notAuthorUsername)
                .list("not[label_name]", notLabelName)
                .list("not[milestone_title]", notMilestoneTitle)
                .value(
                        "not[milestone_wildcard_id]",
                        notMilestoneWildcardId,
                        GitLabInstanceWorkItemsListNamespacesWorkItemsNotMilestoneWildcardId::value)
                .text("not[my_reaction_emoji]", notMyReactionEmoji)
                .list("not[parent_ids]", notParentIds)
                .list("not[release_tag]", notReleaseTag)
                .list("not[work_item_type_ids]", notWorkItemTypeIds)
                .list("not[work_item_type_names]", notWorkItemTypeNames)
                .value("not[iteration_id]", notIterationId)
                .value(
                        "not[iteration_wildcard_id]",
                        notIterationWildcardId,
                        GitLabInstanceWorkItemsListNamespacesWorkItemsNotIterationWildcardId::value)
                .list(
                        "not[health_status_filter]",
                        notHealthStatusFilter,
                        GitLabInstanceWorkItemsListNamespacesWorkItemsNotHealthStatusFilter::value)
                .text("not[weight]", notWeight)
                .list("or[assignee_usernames]", orAssigneeUsernames)
                .list("or[author_usernames]", orAuthorUsernames)
                .list("or[label_names]", orLabelNames)
                .value("iteration_id", iterationId)
                .value(
                        "iteration_wildcard_id",
                        iterationWildcardId,
                        GitLabInstanceWorkItemsListNamespacesWorkItemsIterationWildcardId::value)
                .list("iteration_cadence_id", iterationCadenceId)
                .value(
                        "health_status_filter",
                        healthStatusFilter,
                        GitLabInstanceWorkItemsListNamespacesWorkItemsHealthStatusFilter::value)
                .text("weight", weight)
                .value(
                        "weight_wildcard_id",
                        weightWildcardId,
                        GitLabInstanceWorkItemsListNamespacesWorkItemsWeightWildcardId::value)
                .value("custom_field[][custom_field_id]", customFieldCustomFieldId)
                .text("custom_field[][custom_field_name]", customFieldCustomFieldName)
                .list("custom_field[][selected_option_ids]", customFieldSelectedOptionIds)
                .list("custom_field[][selected_option_values]", customFieldSelectedOptionValues)
                .value("status[id]", statusId)
                .text("status[name]", statusName)
                .value(
                        "verification_status_widget[verification_status]",
                        verificationStatusWidgetVerificationStatus,
                        GitLabWorkItemsVerificationStatusWidgetVerificationStatus::value)
                .value("progress_widget[greater_than_or_equal_to]", progressWidgetGreaterThanOrEqualTo)
                .value("progress_widget[less_than_or_equal_to]", progressWidgetLessThanOrEqualTo)
                .value("order_by", orderBy, GitLabInstanceWorkItemsListNamespacesWorkItemsOrderBy::value)
                .value("sort", sort, GitLabInstanceWorkItemsListNamespacesWorkItemsSort::value)
                .text("fields", fields)
                .text("features", features)
                .value("include_ancestors", includeAncestors)
                .value("include_descendants", includeDescendants)
                .value("include_archived", includeArchived)
                .build();
    }
}
