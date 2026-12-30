package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.gitlab.api.common.CommonCatalogFixtures;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

public final class WorkItemsCatalogFixtures {

    private WorkItemsCatalogFixtures() {
        throw new UnsupportedOperationException("Utility class");
    }

    public static GitLabGroupWorkItemsCreateWorkItemFeatures groupWorkItemsCreateWorkItemFeatures() {
        return GitLabGroupWorkItemsCreateWorkItemFeaturesBuilder.builder()
                .description(groupWorkItemsCreateWorkItemFeaturesDescription())
                .assignees(groupWorkItemsCreateWorkItemFeaturesAssignees())
                .labels(groupWorkItemsCreateWorkItemFeaturesLabels())
                .milestone(groupWorkItemsCreateWorkItemFeaturesMilestone())
                .hierarchy(groupWorkItemsCreateWorkItemFeaturesHierarchy())
                .startAndDueDate(groupWorkItemsCreateWorkItemFeaturesStartAndDueDate())
                .linkedItems(groupWorkItemsCreateWorkItemFeaturesLinkedItems())
                .crmContacts(groupWorkItemsCreateWorkItemFeaturesCrmContacts())
                .color(groupWorkItemsCreateWorkItemFeaturesColor())
                .healthStatus(groupWorkItemsCreateWorkItemFeaturesHealthStatus())
                .iteration(groupWorkItemsCreateWorkItemFeaturesIteration())
                .weight(groupWorkItemsCreateWorkItemFeaturesWeight())
                .status(groupWorkItemsCreateWorkItemFeaturesStatus())
                .agentPlan(groupWorkItemsCreateWorkItemFeaturesAgentPlan())
                .customFields(List.of(groupWorkItemsCreateWorkItemFeaturesCustomField()))
                .build();
    }

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesAgentPlan groupWorkItemsCreateWorkItemFeaturesAgentPlan() {
        return GitLabGroupWorkItemsCreateWorkItemFeaturesAgentPlanBuilder.builder()
                .content("content")
                .readinessScore(1)
                .readinessScoreFeedback("readiness_score_feedback")
                .build();
    }

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesAssignees groupWorkItemsCreateWorkItemFeaturesAssignees() {
        return GitLabGroupWorkItemsCreateWorkItemFeaturesAssigneesBuilder.builder()
                .assigneeIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesColor groupWorkItemsCreateWorkItemFeaturesColor() {
        return GitLabGroupWorkItemsCreateWorkItemFeaturesColorBuilder.builder()
                .color("color")
                .build();
    }

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesCrmContacts
            groupWorkItemsCreateWorkItemFeaturesCrmContacts() {
        return GitLabGroupWorkItemsCreateWorkItemFeaturesCrmContactsBuilder.builder()
                .contactIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesCustomField
            groupWorkItemsCreateWorkItemFeaturesCustomField() {
        return GitLabGroupWorkItemsCreateWorkItemFeaturesCustomFieldBuilder.builder()
                .customFieldId(3_000_000_000L)
                .textValue("text_value")
                .numberValue(1.5)
                .dateValue(LocalDate.parse("2026-01-01"))
                .selectedOptionIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesDescription
            groupWorkItemsCreateWorkItemFeaturesDescription() {
        return GitLabGroupWorkItemsCreateWorkItemFeaturesDescriptionBuilder.builder()
                .description("description")
                .build();
    }

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesHealthStatus
            groupWorkItemsCreateWorkItemFeaturesHealthStatus() {
        return GitLabGroupWorkItemsCreateWorkItemFeaturesHealthStatusBuilder.builder()
                .healthStatus(GitLabGroupWorkItemsCreateWorkItemFeaturesHealthStatusHealthStatus.ON_TRACK)
                .build();
    }

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesHierarchy groupWorkItemsCreateWorkItemFeaturesHierarchy() {
        return GitLabGroupWorkItemsCreateWorkItemFeaturesHierarchyBuilder.builder()
                .parentId(3_000_000_000L)
                .build();
    }

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesIteration groupWorkItemsCreateWorkItemFeaturesIteration() {
        return GitLabGroupWorkItemsCreateWorkItemFeaturesIterationBuilder.builder()
                .iterationId(3_000_000_000L)
                .build();
    }

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesLabels groupWorkItemsCreateWorkItemFeaturesLabels() {
        return GitLabGroupWorkItemsCreateWorkItemFeaturesLabelsBuilder.builder()
                .labelIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesLinkedItems
            groupWorkItemsCreateWorkItemFeaturesLinkedItems() {
        return GitLabGroupWorkItemsCreateWorkItemFeaturesLinkedItemsBuilder.builder()
                .workItemsIds(List.of(3_000_000_000L))
                .linkType(GitLabGroupWorkItemsCreateWorkItemFeaturesLinkedItemsLinkType.RELATES_TO)
                .build();
    }

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesMilestone groupWorkItemsCreateWorkItemFeaturesMilestone() {
        return GitLabGroupWorkItemsCreateWorkItemFeaturesMilestoneBuilder.builder()
                .milestoneId(3_000_000_000L)
                .build();
    }

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesStartAndDueDate
            groupWorkItemsCreateWorkItemFeaturesStartAndDueDate() {
        return GitLabGroupWorkItemsCreateWorkItemFeaturesStartAndDueDateBuilder.builder()
                .startDate(LocalDate.parse("2026-01-01"))
                .dueDate(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesStatus groupWorkItemsCreateWorkItemFeaturesStatus() {
        return GitLabGroupWorkItemsCreateWorkItemFeaturesStatusBuilder.builder()
                .statusId(3_000_000_000L)
                .name("name")
                .build();
    }

    public static GitLabGroupWorkItemsCreateWorkItemFeaturesWeight groupWorkItemsCreateWorkItemFeaturesWeight() {
        return GitLabGroupWorkItemsCreateWorkItemFeaturesWeightBuilder.builder()
                .weight(1)
                .build();
    }

    public static GitLabGroupWorkItemsCreateWorkItemPayload groupWorkItemsCreateWorkItemPayload() {
        return GitLabGroupWorkItemsCreateWorkItemPayloadBuilder.builder()
                .title("title")
                .workItemTypeName("work_item_type_name")
                .confidential(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .features(groupWorkItemsCreateWorkItemFeatures())
                .fields("fields")
                .build();
    }

    public static GitLabGroupWorkItemsCreateWorkItemsDiscussionPayload
            groupWorkItemsCreateWorkItemsDiscussionPayload() {
        return GitLabGroupWorkItemsCreateWorkItemsDiscussionPayloadBuilder.builder()
                .body("body")
                .internal(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabGroupWorkItemsCreateWorkItemsDiscussionsNotePayload
            groupWorkItemsCreateWorkItemsDiscussionsNotePayload() {
        return GitLabGroupWorkItemsCreateWorkItemsDiscussionsNotePayloadBuilder.builder()
                .body("body")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabGroupWorkItemsCreateWorkItemsNotePayload groupWorkItemsCreateWorkItemsNotePayload() {
        return GitLabGroupWorkItemsCreateWorkItemsNotePayloadBuilder.builder()
                .body("body")
                .internal(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabGroupWorkItemsGetWorkItemFilter groupWorkItemsGetWorkItemFilter() {
        return GitLabGroupWorkItemsGetWorkItemFilterBuilder.builder()
                .fields("fields")
                .features("features")
                .build();
    }

    public static GitLabGroupWorkItemsListWorkItemsAwardEmojiFilter groupWorkItemsListWorkItemsAwardEmojiFilter() {
        return GitLabGroupWorkItemsListWorkItemsAwardEmojiFilterBuilder.builder()
                .cursor("cursor")
                .build();
    }

    public static GitLabGroupWorkItemsListWorkItemsChildrenFilter groupWorkItemsListWorkItemsChildrenFilter() {
        return GitLabGroupWorkItemsListWorkItemsChildrenFilterBuilder.builder()
                .fields("fields")
                .features("features")
                .state(GitLabGroupWorkItemsListWorkItemsChildrenState.OPENED)
                .cursor("cursor")
                .build();
    }

    public static GitLabGroupWorkItemsListWorkItemsClosingMergeRequestsFilter
            groupWorkItemsListWorkItemsClosingMergeRequestsFilter() {
        return GitLabGroupWorkItemsListWorkItemsClosingMergeRequestsFilterBuilder.builder()
                .cursor("cursor")
                .build();
    }

    public static GitLabGroupWorkItemsListWorkItemsCurrentUserTodosFilter
            groupWorkItemsListWorkItemsCurrentUserTodosFilter() {
        return GitLabGroupWorkItemsListWorkItemsCurrentUserTodosFilterBuilder.builder()
                .state(GitLabGroupWorkItemsListWorkItemsCurrentUserTodosState.PENDING)
                .cursor("cursor")
                .build();
    }

    public static GitLabGroupWorkItemsListWorkItemsDiscussionsFilter groupWorkItemsListWorkItemsDiscussionsFilter() {
        return GitLabGroupWorkItemsListWorkItemsDiscussionsFilterBuilder.builder()
                .sort(GitLabGroupWorkItemsListWorkItemsDiscussionsSort.ASC)
                .activityFilter(GitLabGroupWorkItemsListWorkItemsDiscussionsActivityFilter.ALL_NOTES)
                .cursor("cursor")
                .build();
    }

    public static GitLabGroupWorkItemsListWorkItemsDiscussionsNotesFilter
            groupWorkItemsListWorkItemsDiscussionsNotesFilter() {
        return GitLabGroupWorkItemsListWorkItemsDiscussionsNotesFilterBuilder.builder()
                .cursor("cursor")
                .build();
    }

    public static GitLabGroupWorkItemsListWorkItemsEmailParticipantsFilter
            groupWorkItemsListWorkItemsEmailParticipantsFilter() {
        return GitLabGroupWorkItemsListWorkItemsEmailParticipantsFilterBuilder.builder()
                .fields("fields")
                .cursor("cursor")
                .build();
    }

    public static GitLabGroupWorkItemsListWorkItemsFeatureFlagsFilter groupWorkItemsListWorkItemsFeatureFlagsFilter() {
        return GitLabGroupWorkItemsListWorkItemsFeatureFlagsFilterBuilder.builder()
                .cursor("cursor")
                .build();
    }

    public static GitLabGroupWorkItemsListWorkItemsFilter groupWorkItemsListWorkItemsFilter() {
        return GitLabGroupWorkItemsListWorkItemsFilterBuilder.builder()
                .cursor("cursor")
                .ids(List.of(3_000_000_000L))
                .iids(List.of("iid"))
                .state(GitLabGroupWorkItemsListWorkItemsState.OPENED)
                .workItemTypeIds(List.of(3_000_000_000L))
                .workItemTypeNames(List.of("work_item_type_name"))
                .authorUsername("author_username")
                .assigneeUsernames(List.of("assignee_username"))
                .assigneeWildcardId(GitLabGroupWorkItemsListWorkItemsAssigneeWildcardId.NONE)
                .labelName(List.of("label_name"))
                .milestoneTitle(List.of("milestone_title"))
                .milestoneWildcardId(GitLabGroupWorkItemsListWorkItemsMilestoneWildcardId.NONE)
                .myReactionEmoji("my_reaction_emoji")
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .closedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .closedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .dueBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .dueAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .relativeDateFiltersCreatedAfterAmount(1)
                .relativeDateFiltersCreatedAfterUnit(
                        GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersCreatedAfterUnit.DAY)
                .relativeDateFiltersCreatedBeforeAmount(1)
                .relativeDateFiltersCreatedBeforeUnit(
                        GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersCreatedBeforeUnit.DAY)
                .relativeDateFiltersUpdatedAfterAmount(1)
                .relativeDateFiltersUpdatedAfterUnit(
                        GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersUpdatedAfterUnit.DAY)
                .relativeDateFiltersUpdatedBeforeAmount(1)
                .relativeDateFiltersUpdatedBeforeUnit(
                        GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersUpdatedBeforeUnit.DAY)
                .relativeDateFiltersClosedAfterAmount(1)
                .relativeDateFiltersClosedAfterUnit(
                        GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersClosedAfterUnit.DAY)
                .relativeDateFiltersClosedBeforeAmount(1)
                .relativeDateFiltersClosedBeforeUnit(
                        GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersClosedBeforeUnit.DAY)
                .relativeDateFiltersDueAfterAmount(1)
                .relativeDateFiltersDueAfterUnit(GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersDueAfterUnit.DAY)
                .relativeDateFiltersDueBeforeAmount(1)
                .relativeDateFiltersDueBeforeUnit(GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersDueBeforeUnit.DAY)
                .search("search")
                .in(List.of(GitLabGroupWorkItemsListWorkItemsIn.TITLE))
                .timeframeStart(LocalDate.parse("2026-01-01"))
                .timeframeEnd(LocalDate.parse("2026-01-01"))
                .confidential(true)
                .subscribed(GitLabGroupWorkItemsListWorkItemsSubscribed.EXPLICITLY_SUBSCRIBED)
                .parentIds(List.of(3_000_000_000L))
                .parentWildcardId(GitLabGroupWorkItemsListWorkItemsParentWildcardId.NONE)
                .includeDescendantWorkItems(true)
                .releaseTag(List.of("release_tag"))
                .releaseTagWildcardId(GitLabGroupWorkItemsListWorkItemsReleaseTagWildcardId.NONE)
                .crmContactId("crm_contact_id")
                .crmOrganizationId("crm_organization_id")
                .notAssigneeUsernames(List.of("not[assignee_usernames]"))
                .notAuthorUsername(List.of("not[author_username]"))
                .notLabelName(List.of("not[label_name]"))
                .notMilestoneTitle(List.of("not[milestone_title]"))
                .notMilestoneWildcardId(GitLabGroupWorkItemsListWorkItemsNotMilestoneWildcardId.STARTED)
                .notMyReactionEmoji("not[my_reaction_emoji]")
                .notParentIds(List.of(3_000_000_000L))
                .notReleaseTag(List.of("not[release_tag]"))
                .notWorkItemTypeIds(List.of(3_000_000_000L))
                .notWorkItemTypeNames(List.of("not[work_item_type_names]"))
                .notIterationId(3_000_000_000L)
                .notIterationWildcardId(GitLabGroupWorkItemsListWorkItemsNotIterationWildcardId.NONE)
                .notHealthStatusFilter(List.of(GitLabGroupWorkItemsListWorkItemsNotHealthStatusFilter.ON_TRACK))
                .notWeight("not[weight]")
                .orAssigneeUsernames(List.of("or[assignee_usernames]"))
                .orAuthorUsernames(List.of("or[author_usernames]"))
                .orLabelNames(List.of("or[label_names]"))
                .iterationId(3_000_000_000L)
                .iterationWildcardId(GitLabGroupWorkItemsListWorkItemsIterationWildcardId.NONE)
                .iterationCadenceId(List.of(3_000_000_000L))
                .healthStatusFilter(GitLabGroupWorkItemsListWorkItemsHealthStatusFilter.NONE)
                .weight("weight")
                .weightWildcardId(GitLabGroupWorkItemsListWorkItemsWeightWildcardId.NONE)
                .customFieldCustomFieldId(3_000_000_000L)
                .customFieldCustomFieldName("custom_field[][custom_field_name]")
                .customFieldSelectedOptionIds(List.of(3_000_000_000L))
                .customFieldSelectedOptionValues(List.of("custom_field[][selected_option_values]"))
                .statusId(3_000_000_000L)
                .statusName("status[name]")
                .verificationStatusWidgetVerificationStatus(
                        GitLabGroupWorkItemsListWorkItemsVerificationStatusWidgetVerificationStatus.PASSED)
                .progressWidgetGreaterThanOrEqualTo(1)
                .progressWidgetLessThanOrEqualTo(1)
                .orderBy(GitLabGroupWorkItemsListWorkItemsOrderBy.CLOSED_AT)
                .sort(GitLabGroupWorkItemsListWorkItemsSort.ASC)
                .fields("fields")
                .features("features")
                .includeAncestors(true)
                .includeDescendants(true)
                .includeArchived(true)
                .build();
    }

    public static GitLabGroupWorkItemsListWorkItemsLinkedItemsFilter groupWorkItemsListWorkItemsLinkedItemsFilter() {
        return GitLabGroupWorkItemsListWorkItemsLinkedItemsFilterBuilder.builder()
                .fields("fields")
                .features("features")
                .state(GitLabGroupWorkItemsListWorkItemsLinkedItemsState.OPENED)
                .linkType(GitLabGroupWorkItemsListWorkItemsLinkedItemsLinkType.RELATES_TO)
                .cursor("cursor")
                .build();
    }

    public static GitLabGroupWorkItemsListWorkItemsLinkedResourcesFilter
            groupWorkItemsListWorkItemsLinkedResourcesFilter() {
        return GitLabGroupWorkItemsListWorkItemsLinkedResourcesFilterBuilder.builder()
                .cursor("cursor")
                .build();
    }

    public static GitLabGroupWorkItemsListWorkItemsNotesFilter groupWorkItemsListWorkItemsNotesFilter() {
        return GitLabGroupWorkItemsListWorkItemsNotesFilterBuilder.builder()
                .orderBy(GitLabGroupWorkItemsListWorkItemsNotesOrderBy.CREATED_AT)
                .sort(GitLabGroupWorkItemsListWorkItemsNotesSort.ASC)
                .activityFilter(GitLabGroupWorkItemsListWorkItemsNotesActivityFilter.ALL_NOTES)
                .cursor("cursor")
                .build();
    }

    public static GitLabGroupWorkItemsListWorkItemsRelatedBranchesFilter
            groupWorkItemsListWorkItemsRelatedBranchesFilter() {
        return GitLabGroupWorkItemsListWorkItemsRelatedBranchesFilterBuilder.builder()
                .cursor("cursor")
                .build();
    }

    public static GitLabGroupWorkItemsListWorkItemsRelatedMergeRequestsFilter
            groupWorkItemsListWorkItemsRelatedMergeRequestsFilter() {
        return GitLabGroupWorkItemsListWorkItemsRelatedMergeRequestsFilterBuilder.builder()
                .cursor("cursor")
                .build();
    }

    public static GitLabGroupWorkItemsListWorkItemsResourceLabelEventsFilter
            groupWorkItemsListWorkItemsResourceLabelEventsFilter() {
        return GitLabGroupWorkItemsListWorkItemsResourceLabelEventsFilterBuilder.builder()
                .cursor("cursor")
                .build();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeatures groupWorkItemsUpdateWorkItemFeatures() {
        return GitLabGroupWorkItemsUpdateWorkItemFeaturesBuilder.builder()
                .description(groupWorkItemsUpdateWorkItemFeaturesDescription())
                .assignees(groupWorkItemsUpdateWorkItemFeaturesAssignees())
                .labels(groupWorkItemsUpdateWorkItemFeaturesLabels())
                .milestone(groupWorkItemsUpdateWorkItemFeaturesMilestone())
                .hierarchy(groupWorkItemsUpdateWorkItemFeaturesHierarchy())
                .startAndDueDate(groupWorkItemsUpdateWorkItemFeaturesStartAndDueDate())
                .crmContacts(groupWorkItemsUpdateWorkItemFeaturesCrmContacts())
                .notes(groupWorkItemsUpdateWorkItemFeaturesNotes())
                .notifications(groupWorkItemsUpdateWorkItemFeaturesNotifications())
                .currentUserTodos(groupWorkItemsUpdateWorkItemFeaturesCurrentUserTodos())
                .awardEmoji(groupWorkItemsUpdateWorkItemFeaturesAwardEmoji())
                .timeTracking(groupWorkItemsUpdateWorkItemFeaturesTimeTracking())
                .color(groupWorkItemsUpdateWorkItemFeaturesColor())
                .healthStatus(groupWorkItemsUpdateWorkItemFeaturesHealthStatus())
                .iteration(groupWorkItemsUpdateWorkItemFeaturesIteration())
                .weight(groupWorkItemsUpdateWorkItemFeaturesWeight())
                .progress(groupWorkItemsUpdateWorkItemFeaturesProgress())
                .verificationStatus(groupWorkItemsUpdateWorkItemFeaturesVerificationStatus())
                .status(groupWorkItemsUpdateWorkItemFeaturesStatus())
                .agentPlan(groupWorkItemsUpdateWorkItemFeaturesAgentPlan())
                .customFields(List.of(groupWorkItemsUpdateWorkItemFeaturesCustomField()))
                .build();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesAgentPlan groupWorkItemsUpdateWorkItemFeaturesAgentPlan() {
        return GitLabGroupWorkItemsUpdateWorkItemFeaturesAgentPlanBuilder.builder()
                .content("content")
                .readinessScore(1)
                .readinessScoreFeedback("readiness_score_feedback")
                .build();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesAssignees groupWorkItemsUpdateWorkItemFeaturesAssignees() {
        return GitLabGroupWorkItemsUpdateWorkItemFeaturesAssigneesBuilder.builder()
                .assigneeIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesAwardEmoji
            groupWorkItemsUpdateWorkItemFeaturesAwardEmoji() {
        return GitLabGroupWorkItemsUpdateWorkItemFeaturesAwardEmojiBuilder.builder()
                .action(GitLabGroupWorkItemsUpdateWorkItemFeaturesAwardEmojiAction.ADD)
                .name("name")
                .build();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesColor groupWorkItemsUpdateWorkItemFeaturesColor() {
        return GitLabGroupWorkItemsUpdateWorkItemFeaturesColorBuilder.builder()
                .color("color")
                .build();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesCrmContacts
            groupWorkItemsUpdateWorkItemFeaturesCrmContacts() {
        return GitLabGroupWorkItemsUpdateWorkItemFeaturesCrmContactsBuilder.builder()
                .contactIds(List.of(3_000_000_000L))
                .operationMode(GitLabGroupWorkItemsUpdateWorkItemFeaturesCrmContactsOperationMode.REPLACE)
                .build();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesCurrentUserTodos
            groupWorkItemsUpdateWorkItemFeaturesCurrentUserTodos() {
        return GitLabGroupWorkItemsUpdateWorkItemFeaturesCurrentUserTodosBuilder.builder()
                .action(GitLabGroupWorkItemsUpdateWorkItemFeaturesCurrentUserTodosAction.MARK_AS_DONE)
                .todoId(3_000_000_000L)
                .build();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesCustomField
            groupWorkItemsUpdateWorkItemFeaturesCustomField() {
        return GitLabGroupWorkItemsUpdateWorkItemFeaturesCustomFieldBuilder.builder()
                .customFieldId(3_000_000_000L)
                .textValue("text_value")
                .numberValue(1.5)
                .dateValue(LocalDate.parse("2026-01-01"))
                .selectedOptionIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesDescription
            groupWorkItemsUpdateWorkItemFeaturesDescription() {
        return GitLabGroupWorkItemsUpdateWorkItemFeaturesDescriptionBuilder.builder()
                .description("description")
                .build();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesHealthStatus
            groupWorkItemsUpdateWorkItemFeaturesHealthStatus() {
        return GitLabGroupWorkItemsUpdateWorkItemFeaturesHealthStatusBuilder.builder()
                .healthStatus(GitLabGroupWorkItemsUpdateWorkItemFeaturesHealthStatusHealthStatus.ON_TRACK)
                .build();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesHierarchy groupWorkItemsUpdateWorkItemFeaturesHierarchy() {
        return GitLabGroupWorkItemsUpdateWorkItemFeaturesHierarchyBuilder.builder()
                .parentId(3_000_000_000L)
                .build();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesIteration groupWorkItemsUpdateWorkItemFeaturesIteration() {
        return GitLabGroupWorkItemsUpdateWorkItemFeaturesIterationBuilder.builder()
                .iterationId(3_000_000_000L)
                .build();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesLabels groupWorkItemsUpdateWorkItemFeaturesLabels() {
        return GitLabGroupWorkItemsUpdateWorkItemFeaturesLabelsBuilder.builder()
                .addLabelIds(List.of(3_000_000_000L))
                .removeLabelIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesMilestone groupWorkItemsUpdateWorkItemFeaturesMilestone() {
        return GitLabGroupWorkItemsUpdateWorkItemFeaturesMilestoneBuilder.builder()
                .milestoneId(3_000_000_000L)
                .build();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesNotes groupWorkItemsUpdateWorkItemFeaturesNotes() {
        return GitLabGroupWorkItemsUpdateWorkItemFeaturesNotesBuilder.builder()
                .discussionLocked(true)
                .build();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesNotifications
            groupWorkItemsUpdateWorkItemFeaturesNotifications() {
        return GitLabGroupWorkItemsUpdateWorkItemFeaturesNotificationsBuilder.builder()
                .subscribed(true)
                .build();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesProgress groupWorkItemsUpdateWorkItemFeaturesProgress() {
        return GitLabGroupWorkItemsUpdateWorkItemFeaturesProgressBuilder.builder()
                .currentValue(1)
                .startValue(1)
                .endValue(1)
                .build();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesStartAndDueDate
            groupWorkItemsUpdateWorkItemFeaturesStartAndDueDate() {
        return GitLabGroupWorkItemsUpdateWorkItemFeaturesStartAndDueDateBuilder.builder()
                .startDate(LocalDate.parse("2026-01-01"))
                .dueDate(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesStatus groupWorkItemsUpdateWorkItemFeaturesStatus() {
        return GitLabGroupWorkItemsUpdateWorkItemFeaturesStatusBuilder.builder()
                .statusId(3_000_000_000L)
                .name("name")
                .build();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTracking
            groupWorkItemsUpdateWorkItemFeaturesTimeTracking() {
        return GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTrackingBuilder.builder()
                .timeEstimate("time_estimate")
                .timelog(groupWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelog())
                .build();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelog
            groupWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelog() {
        return GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelogBuilder.builder()
                .timeSpent("time_spent")
                .spentAt(Instant.parse("2026-01-01T00:00:00Z"))
                .summary("summary")
                .build();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesVerificationStatus
            groupWorkItemsUpdateWorkItemFeaturesVerificationStatus() {
        return GitLabGroupWorkItemsUpdateWorkItemFeaturesVerificationStatusBuilder.builder()
                .verificationStatus(
                        GitLabGroupWorkItemsUpdateWorkItemFeaturesVerificationStatusVerificationStatus.PASSED)
                .build();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemFeaturesWeight groupWorkItemsUpdateWorkItemFeaturesWeight() {
        return GitLabGroupWorkItemsUpdateWorkItemFeaturesWeightBuilder.builder()
                .weight(1)
                .build();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemPayload groupWorkItemsUpdateWorkItemPayload() {
        return GitLabGroupWorkItemsUpdateWorkItemPayloadBuilder.builder()
                .title("title")
                .confidential(true)
                .stateEvent(GitLabGroupWorkItemsUpdateWorkItemStateEvent.CLOSE)
                .lockVersion(1)
                .workItemTypeName("work_item_type_name")
                .workItemTypeId(3_000_000_000L)
                .features(groupWorkItemsUpdateWorkItemFeatures())
                .fields("fields")
                .build();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemsChildrenPayload groupWorkItemsUpdateWorkItemsChildrenPayload() {
        return GitLabGroupWorkItemsUpdateWorkItemsChildrenPayloadBuilder.builder()
                .moveBeforeId(3_000_000_000L)
                .build();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemsDiscussionPayload
            groupWorkItemsUpdateWorkItemsDiscussionPayload() {
        return GitLabGroupWorkItemsUpdateWorkItemsDiscussionPayloadBuilder.builder()
                .resolved(true)
                .build();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemsDiscussionsNotePayload
            groupWorkItemsUpdateWorkItemsDiscussionsNotePayload() {
        return GitLabGroupWorkItemsUpdateWorkItemsDiscussionsNotePayloadBuilder.builder()
                .body("body")
                .build();
    }

    public static GitLabGroupWorkItemsUpdateWorkItemsNotePayload groupWorkItemsUpdateWorkItemsNotePayload() {
        return GitLabGroupWorkItemsUpdateWorkItemsNotePayloadBuilder.builder()
                .body("body")
                .build();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeatures
            instanceWorkItemsCreateNamespacesWorkItemFeatures() {
        return GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesBuilder.builder()
                .description(instanceWorkItemsCreateNamespacesWorkItemFeaturesDescription())
                .assignees(instanceWorkItemsCreateNamespacesWorkItemFeaturesAssignees())
                .labels(instanceWorkItemsCreateNamespacesWorkItemFeaturesLabels())
                .milestone(instanceWorkItemsCreateNamespacesWorkItemFeaturesMilestone())
                .hierarchy(instanceWorkItemsCreateNamespacesWorkItemFeaturesHierarchy())
                .startAndDueDate(instanceWorkItemsCreateNamespacesWorkItemFeaturesStartAndDueDate())
                .linkedItems(instanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItems())
                .crmContacts(instanceWorkItemsCreateNamespacesWorkItemFeaturesCrmContacts())
                .color(instanceWorkItemsCreateNamespacesWorkItemFeaturesColor())
                .healthStatus(instanceWorkItemsCreateNamespacesWorkItemFeaturesHealthStatus())
                .iteration(instanceWorkItemsCreateNamespacesWorkItemFeaturesIteration())
                .weight(instanceWorkItemsCreateNamespacesWorkItemFeaturesWeight())
                .status(instanceWorkItemsCreateNamespacesWorkItemFeaturesStatus())
                .agentPlan(instanceWorkItemsCreateNamespacesWorkItemFeaturesAgentPlan())
                .customFields(List.of(instanceWorkItemsCreateNamespacesWorkItemFeaturesCustomField()))
                .build();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAgentPlan
            instanceWorkItemsCreateNamespacesWorkItemFeaturesAgentPlan() {
        return GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAgentPlanBuilder.builder()
                .content("content")
                .readinessScore(1)
                .readinessScoreFeedback("readiness_score_feedback")
                .build();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAssignees
            instanceWorkItemsCreateNamespacesWorkItemFeaturesAssignees() {
        return GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAssigneesBuilder.builder()
                .assigneeIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesColor
            instanceWorkItemsCreateNamespacesWorkItemFeaturesColor() {
        return GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesColorBuilder.builder()
                .color("color")
                .build();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCrmContacts
            instanceWorkItemsCreateNamespacesWorkItemFeaturesCrmContacts() {
        return GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCrmContactsBuilder.builder()
                .contactIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCustomField
            instanceWorkItemsCreateNamespacesWorkItemFeaturesCustomField() {
        return GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCustomFieldBuilder.builder()
                .customFieldId(3_000_000_000L)
                .textValue("text_value")
                .numberValue(1.5)
                .dateValue(LocalDate.parse("2026-01-01"))
                .selectedOptionIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesDescription
            instanceWorkItemsCreateNamespacesWorkItemFeaturesDescription() {
        return GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesDescriptionBuilder.builder()
                .description("description")
                .build();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHealthStatus
            instanceWorkItemsCreateNamespacesWorkItemFeaturesHealthStatus() {
        return GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHealthStatusBuilder.builder()
                .healthStatus(GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHealthStatusHealthStatus.ON_TRACK)
                .build();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHierarchy
            instanceWorkItemsCreateNamespacesWorkItemFeaturesHierarchy() {
        return GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHierarchyBuilder.builder()
                .parentId(3_000_000_000L)
                .build();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesIteration
            instanceWorkItemsCreateNamespacesWorkItemFeaturesIteration() {
        return GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesIterationBuilder.builder()
                .iterationId(3_000_000_000L)
                .build();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLabels
            instanceWorkItemsCreateNamespacesWorkItemFeaturesLabels() {
        return GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLabelsBuilder.builder()
                .labelIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItems
            instanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItems() {
        return GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItemsBuilder.builder()
                .workItemsIds(List.of(3_000_000_000L))
                .linkType(GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItemsLinkType.RELATES_TO)
                .build();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesMilestone
            instanceWorkItemsCreateNamespacesWorkItemFeaturesMilestone() {
        return GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesMilestoneBuilder.builder()
                .milestoneId(3_000_000_000L)
                .build();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStartAndDueDate
            instanceWorkItemsCreateNamespacesWorkItemFeaturesStartAndDueDate() {
        return GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStartAndDueDateBuilder.builder()
                .startDate(LocalDate.parse("2026-01-01"))
                .dueDate(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStatus
            instanceWorkItemsCreateNamespacesWorkItemFeaturesStatus() {
        return GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStatusBuilder.builder()
                .statusId(3_000_000_000L)
                .name("name")
                .build();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesWeight
            instanceWorkItemsCreateNamespacesWorkItemFeaturesWeight() {
        return GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesWeightBuilder.builder()
                .weight(1)
                .build();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemPayload
            instanceWorkItemsCreateNamespacesWorkItemPayload() {
        return GitLabInstanceWorkItemsCreateNamespacesWorkItemPayloadBuilder.builder()
                .title("title")
                .workItemTypeName("work_item_type_name")
                .confidential(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .features(instanceWorkItemsCreateNamespacesWorkItemFeatures())
                .fields("fields")
                .build();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionPayload
            instanceWorkItemsCreateNamespacesWorkItemsDiscussionPayload() {
        return GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionPayloadBuilder.builder()
                .body("body")
                .internal(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionsNotePayload
            instanceWorkItemsCreateNamespacesWorkItemsDiscussionsNotePayload() {
        return GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionsNotePayloadBuilder.builder()
                .body("body")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabInstanceWorkItemsCreateNamespacesWorkItemsNotePayload
            instanceWorkItemsCreateNamespacesWorkItemsNotePayload() {
        return GitLabInstanceWorkItemsCreateNamespacesWorkItemsNotePayloadBuilder.builder()
                .body("body")
                .internal(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabInstanceWorkItemsGetNamespacesWorkItemFilter instanceWorkItemsGetNamespacesWorkItemFilter() {
        return GitLabInstanceWorkItemsGetNamespacesWorkItemFilterBuilder.builder()
                .fields("fields")
                .features("features")
                .build();
    }

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsAwardEmojiFilter
            instanceWorkItemsListNamespacesWorkItemsAwardEmojiFilter() {
        return GitLabInstanceWorkItemsListNamespacesWorkItemsAwardEmojiFilterBuilder.builder()
                .cursor("cursor")
                .build();
    }

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsChildrenFilter
            instanceWorkItemsListNamespacesWorkItemsChildrenFilter() {
        return GitLabInstanceWorkItemsListNamespacesWorkItemsChildrenFilterBuilder.builder()
                .fields("fields")
                .features("features")
                .state(GitLabInstanceWorkItemsListNamespacesWorkItemsChildrenState.OPENED)
                .cursor("cursor")
                .build();
    }

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsClosingMergeRequestsFilter
            instanceWorkItemsListNamespacesWorkItemsClosingMergeRequestsFilter() {
        return GitLabInstanceWorkItemsListNamespacesWorkItemsClosingMergeRequestsFilterBuilder.builder()
                .cursor("cursor")
                .build();
    }

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsCurrentUserTodosFilter
            instanceWorkItemsListNamespacesWorkItemsCurrentUserTodosFilter() {
        return GitLabInstanceWorkItemsListNamespacesWorkItemsCurrentUserTodosFilterBuilder.builder()
                .state(GitLabInstanceWorkItemsListNamespacesWorkItemsCurrentUserTodosState.PENDING)
                .cursor("cursor")
                .build();
    }

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsFilter
            instanceWorkItemsListNamespacesWorkItemsDiscussionsFilter() {
        return GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsFilterBuilder.builder()
                .sort(GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsSort.ASC)
                .activityFilter(GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsActivityFilter.ALL_NOTES)
                .cursor("cursor")
                .build();
    }

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsNotesFilter
            instanceWorkItemsListNamespacesWorkItemsDiscussionsNotesFilter() {
        return GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsNotesFilterBuilder.builder()
                .cursor("cursor")
                .build();
    }

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilter
            instanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilter() {
        return GitLabInstanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilterBuilder.builder()
                .fields("fields")
                .cursor("cursor")
                .build();
    }

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsFeatureFlagsFilter
            instanceWorkItemsListNamespacesWorkItemsFeatureFlagsFilter() {
        return GitLabInstanceWorkItemsListNamespacesWorkItemsFeatureFlagsFilterBuilder.builder()
                .cursor("cursor")
                .build();
    }

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsFilter
            instanceWorkItemsListNamespacesWorkItemsFilter() {
        return GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder.builder()
                .cursor("cursor")
                .ids(List.of(3_000_000_000L))
                .iids(List.of("iid"))
                .state(GitLabInstanceWorkItemsListNamespacesWorkItemsState.OPENED)
                .workItemTypeIds(List.of(3_000_000_000L))
                .workItemTypeNames(List.of("work_item_type_name"))
                .authorUsername("author_username")
                .assigneeUsernames(List.of("assignee_username"))
                .assigneeWildcardId(GitLabInstanceWorkItemsListNamespacesWorkItemsAssigneeWildcardId.NONE)
                .labelName(List.of("label_name"))
                .milestoneTitle(List.of("milestone_title"))
                .milestoneWildcardId(GitLabInstanceWorkItemsListNamespacesWorkItemsMilestoneWildcardId.NONE)
                .myReactionEmoji("my_reaction_emoji")
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .closedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .closedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .dueBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .dueAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .relativeDateFiltersCreatedAfterAmount(1)
                .relativeDateFiltersCreatedAfterUnit(GitLabWorkItemsRelativeDateFiltersCreatedAfterUnit.DAY)
                .relativeDateFiltersCreatedBeforeAmount(1)
                .relativeDateFiltersCreatedBeforeUnit(GitLabWorkItemsRelativeDateFiltersCreatedBeforeUnit.DAY)
                .relativeDateFiltersUpdatedAfterAmount(1)
                .relativeDateFiltersUpdatedAfterUnit(GitLabWorkItemsRelativeDateFiltersUpdatedAfterUnit.DAY)
                .relativeDateFiltersUpdatedBeforeAmount(1)
                .relativeDateFiltersUpdatedBeforeUnit(GitLabWorkItemsRelativeDateFiltersUpdatedBeforeUnit.DAY)
                .relativeDateFiltersClosedAfterAmount(1)
                .relativeDateFiltersClosedAfterUnit(
                        GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersClosedAfterUnit.DAY)
                .relativeDateFiltersClosedBeforeAmount(1)
                .relativeDateFiltersClosedBeforeUnit(GitLabWorkItemsRelativeDateFiltersClosedBeforeUnit.DAY)
                .relativeDateFiltersDueAfterAmount(1)
                .relativeDateFiltersDueAfterUnit(
                        GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersDueAfterUnit.DAY)
                .relativeDateFiltersDueBeforeAmount(1)
                .relativeDateFiltersDueBeforeUnit(
                        GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersDueBeforeUnit.DAY)
                .search("search")
                .in(List.of(GitLabInstanceWorkItemsListNamespacesWorkItemsIn.TITLE))
                .timeframeStart(LocalDate.parse("2026-01-01"))
                .timeframeEnd(LocalDate.parse("2026-01-01"))
                .confidential(true)
                .subscribed(GitLabInstanceWorkItemsListNamespacesWorkItemsSubscribed.EXPLICITLY_SUBSCRIBED)
                .parentIds(List.of(3_000_000_000L))
                .parentWildcardId(GitLabInstanceWorkItemsListNamespacesWorkItemsParentWildcardId.NONE)
                .includeDescendantWorkItems(true)
                .releaseTag(List.of("release_tag"))
                .releaseTagWildcardId(GitLabInstanceWorkItemsListNamespacesWorkItemsReleaseTagWildcardId.NONE)
                .crmContactId("crm_contact_id")
                .crmOrganizationId("crm_organization_id")
                .notAssigneeUsernames(List.of("not[assignee_usernames]"))
                .notAuthorUsername(List.of("not[author_username]"))
                .notLabelName(List.of("not[label_name]"))
                .notMilestoneTitle(List.of("not[milestone_title]"))
                .notMilestoneWildcardId(GitLabInstanceWorkItemsListNamespacesWorkItemsNotMilestoneWildcardId.STARTED)
                .notMyReactionEmoji("not[my_reaction_emoji]")
                .notParentIds(List.of(3_000_000_000L))
                .notReleaseTag(List.of("not[release_tag]"))
                .notWorkItemTypeIds(List.of(3_000_000_000L))
                .notWorkItemTypeNames(List.of("not[work_item_type_names]"))
                .notIterationId(3_000_000_000L)
                .notIterationWildcardId(GitLabInstanceWorkItemsListNamespacesWorkItemsNotIterationWildcardId.NONE)
                .notHealthStatusFilter(
                        List.of(GitLabInstanceWorkItemsListNamespacesWorkItemsNotHealthStatusFilter.ON_TRACK))
                .notWeight("not[weight]")
                .orAssigneeUsernames(List.of("or[assignee_usernames]"))
                .orAuthorUsernames(List.of("or[author_usernames]"))
                .orLabelNames(List.of("or[label_names]"))
                .iterationId(3_000_000_000L)
                .iterationWildcardId(GitLabInstanceWorkItemsListNamespacesWorkItemsIterationWildcardId.NONE)
                .iterationCadenceId(List.of(3_000_000_000L))
                .healthStatusFilter(GitLabInstanceWorkItemsListNamespacesWorkItemsHealthStatusFilter.NONE)
                .weight("weight")
                .weightWildcardId(GitLabInstanceWorkItemsListNamespacesWorkItemsWeightWildcardId.NONE)
                .customFieldCustomFieldId(3_000_000_000L)
                .customFieldCustomFieldName("custom_field[][custom_field_name]")
                .customFieldSelectedOptionIds(List.of(3_000_000_000L))
                .customFieldSelectedOptionValues(List.of("custom_field[][selected_option_values]"))
                .statusId(3_000_000_000L)
                .statusName("status[name]")
                .verificationStatusWidgetVerificationStatus(
                        GitLabWorkItemsVerificationStatusWidgetVerificationStatus.PASSED)
                .progressWidgetGreaterThanOrEqualTo(1)
                .progressWidgetLessThanOrEqualTo(1)
                .orderBy(GitLabInstanceWorkItemsListNamespacesWorkItemsOrderBy.CLOSED_AT)
                .sort(GitLabInstanceWorkItemsListNamespacesWorkItemsSort.ASC)
                .fields("fields")
                .features("features")
                .includeAncestors(true)
                .includeDescendants(true)
                .includeArchived(true)
                .build();
    }

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsFilter
            instanceWorkItemsListNamespacesWorkItemsLinkedItemsFilter() {
        return GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsFilterBuilder.builder()
                .fields("fields")
                .features("features")
                .state(GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsState.OPENED)
                .linkType(GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsLinkType.RELATES_TO)
                .cursor("cursor")
                .build();
    }

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedResourcesFilter
            instanceWorkItemsListNamespacesWorkItemsLinkedResourcesFilter() {
        return GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedResourcesFilterBuilder.builder()
                .cursor("cursor")
                .build();
    }

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsNotesFilter
            instanceWorkItemsListNamespacesWorkItemsNotesFilter() {
        return GitLabInstanceWorkItemsListNamespacesWorkItemsNotesFilterBuilder.builder()
                .orderBy(GitLabInstanceWorkItemsListNamespacesWorkItemsNotesOrderBy.CREATED_AT)
                .sort(GitLabInstanceWorkItemsListNamespacesWorkItemsNotesSort.ASC)
                .activityFilter(GitLabInstanceWorkItemsListNamespacesWorkItemsNotesActivityFilter.ALL_NOTES)
                .cursor("cursor")
                .build();
    }

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedBranchesFilter
            instanceWorkItemsListNamespacesWorkItemsRelatedBranchesFilter() {
        return GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedBranchesFilterBuilder.builder()
                .cursor("cursor")
                .build();
    }

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedMergeRequestsFilter
            instanceWorkItemsListNamespacesWorkItemsRelatedMergeRequestsFilter() {
        return GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedMergeRequestsFilterBuilder.builder()
                .cursor("cursor")
                .build();
    }

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsResourceLabelEventsFilter
            instanceWorkItemsListNamespacesWorkItemsResourceLabelEventsFilter() {
        return GitLabInstanceWorkItemsListNamespacesWorkItemsResourceLabelEventsFilterBuilder.builder()
                .cursor("cursor")
                .build();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeatures
            instanceWorkItemsUpdateNamespacesWorkItemFeatures() {
        return GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesBuilder.builder()
                .description(instanceWorkItemsUpdateNamespacesWorkItemFeaturesDescription())
                .assignees(instanceWorkItemsUpdateNamespacesWorkItemFeaturesAssignees())
                .labels(instanceWorkItemsUpdateNamespacesWorkItemFeaturesLabels())
                .milestone(instanceWorkItemsUpdateNamespacesWorkItemFeaturesMilestone())
                .hierarchy(instanceWorkItemsUpdateNamespacesWorkItemFeaturesHierarchy())
                .startAndDueDate(instanceWorkItemsUpdateNamespacesWorkItemFeaturesStartAndDueDate())
                .crmContacts(instanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContacts())
                .notes(instanceWorkItemsUpdateNamespacesWorkItemFeaturesNotes())
                .notifications(instanceWorkItemsUpdateNamespacesWorkItemFeaturesNotifications())
                .currentUserTodos(instanceWorkItemsUpdateNamespacesWorkItemFeaturesCurrentUserTodos())
                .awardEmoji(instanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmoji())
                .timeTracking(instanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTracking())
                .color(instanceWorkItemsUpdateNamespacesWorkItemFeaturesColor())
                .healthStatus(instanceWorkItemsUpdateNamespacesWorkItemFeaturesHealthStatus())
                .iteration(instanceWorkItemsUpdateNamespacesWorkItemFeaturesIteration())
                .weight(instanceWorkItemsUpdateNamespacesWorkItemFeaturesWeight())
                .progress(instanceWorkItemsUpdateNamespacesWorkItemFeaturesProgress())
                .verificationStatus(instanceWorkItemsUpdateNamespacesWorkItemFeaturesVerificationStatus())
                .status(instanceWorkItemsUpdateNamespacesWorkItemFeaturesStatus())
                .agentPlan(instanceWorkItemsUpdateNamespacesWorkItemFeaturesAgentPlan())
                .customFields(List.of(instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField()))
                .build();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAgentPlan
            instanceWorkItemsUpdateNamespacesWorkItemFeaturesAgentPlan() {
        return GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAgentPlanBuilder.builder()
                .content("content")
                .readinessScore(1)
                .readinessScoreFeedback("readiness_score_feedback")
                .build();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAssignees
            instanceWorkItemsUpdateNamespacesWorkItemFeaturesAssignees() {
        return GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAssigneesBuilder.builder()
                .assigneeIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmoji
            instanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmoji() {
        return GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmojiBuilder.builder()
                .action(GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmojiAction.ADD)
                .name("name")
                .build();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesColor
            instanceWorkItemsUpdateNamespacesWorkItemFeaturesColor() {
        return GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesColorBuilder.builder()
                .color("color")
                .build();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContacts
            instanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContacts() {
        return GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContactsBuilder.builder()
                .contactIds(List.of(3_000_000_000L))
                .operationMode(GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContactsOperationMode.REPLACE)
                .build();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCurrentUserTodos
            instanceWorkItemsUpdateNamespacesWorkItemFeaturesCurrentUserTodos() {
        return GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCurrentUserTodosBuilder.builder()
                .action(GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCurrentUserTodosAction.MARK_AS_DONE)
                .todoId(3_000_000_000L)
                .build();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField
            instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField() {
        return GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomFieldBuilder.builder()
                .customFieldId(3_000_000_000L)
                .textValue("text_value")
                .numberValue(1.5)
                .dateValue(LocalDate.parse("2026-01-01"))
                .selectedOptionIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesDescription
            instanceWorkItemsUpdateNamespacesWorkItemFeaturesDescription() {
        return GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesDescriptionBuilder.builder()
                .description("description")
                .build();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHealthStatus
            instanceWorkItemsUpdateNamespacesWorkItemFeaturesHealthStatus() {
        return GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHealthStatusBuilder.builder()
                .healthStatus(GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHealthStatusHealthStatus.ON_TRACK)
                .build();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHierarchy
            instanceWorkItemsUpdateNamespacesWorkItemFeaturesHierarchy() {
        return GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHierarchyBuilder.builder()
                .parentId(3_000_000_000L)
                .build();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesIteration
            instanceWorkItemsUpdateNamespacesWorkItemFeaturesIteration() {
        return GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesIterationBuilder.builder()
                .iterationId(3_000_000_000L)
                .build();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesLabels
            instanceWorkItemsUpdateNamespacesWorkItemFeaturesLabels() {
        return GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesLabelsBuilder.builder()
                .addLabelIds(List.of(3_000_000_000L))
                .removeLabelIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesMilestone
            instanceWorkItemsUpdateNamespacesWorkItemFeaturesMilestone() {
        return GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesMilestoneBuilder.builder()
                .milestoneId(3_000_000_000L)
                .build();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotes
            instanceWorkItemsUpdateNamespacesWorkItemFeaturesNotes() {
        return GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotesBuilder.builder()
                .discussionLocked(true)
                .build();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotifications
            instanceWorkItemsUpdateNamespacesWorkItemFeaturesNotifications() {
        return GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotificationsBuilder.builder()
                .subscribed(true)
                .build();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesProgress
            instanceWorkItemsUpdateNamespacesWorkItemFeaturesProgress() {
        return GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesProgressBuilder.builder()
                .currentValue(1)
                .startValue(1)
                .endValue(1)
                .build();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStartAndDueDate
            instanceWorkItemsUpdateNamespacesWorkItemFeaturesStartAndDueDate() {
        return GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStartAndDueDateBuilder.builder()
                .startDate(LocalDate.parse("2026-01-01"))
                .dueDate(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStatus
            instanceWorkItemsUpdateNamespacesWorkItemFeaturesStatus() {
        return GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStatusBuilder.builder()
                .statusId(3_000_000_000L)
                .name("name")
                .build();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTracking
            instanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTracking() {
        return GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTrackingBuilder.builder()
                .timeEstimate("time_estimate")
                .timelog(instanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTrackingTimelog())
                .build();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTrackingTimelog
            instanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTrackingTimelog() {
        return GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTrackingTimelogBuilder.builder()
                .timeSpent("time_spent")
                .spentAt(Instant.parse("2026-01-01T00:00:00Z"))
                .summary("summary")
                .build();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesVerificationStatus
            instanceWorkItemsUpdateNamespacesWorkItemFeaturesVerificationStatus() {
        return GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesVerificationStatusBuilder.builder()
                .verificationStatus(GitLabVerificationStatusVerificationStatus.PASSED)
                .build();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesWeight
            instanceWorkItemsUpdateNamespacesWorkItemFeaturesWeight() {
        return GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesWeightBuilder.builder()
                .weight(1)
                .build();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayload
            instanceWorkItemsUpdateNamespacesWorkItemPayload() {
        return GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayloadBuilder.builder()
                .title("title")
                .confidential(true)
                .stateEvent(GitLabInstanceWorkItemsUpdateNamespacesWorkItemStateEvent.CLOSE)
                .lockVersion(1)
                .workItemTypeName("work_item_type_name")
                .workItemTypeId(3_000_000_000L)
                .features(instanceWorkItemsUpdateNamespacesWorkItemFeatures())
                .fields("fields")
                .build();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemsChildrenPayload
            instanceWorkItemsUpdateNamespacesWorkItemsChildrenPayload() {
        return GitLabInstanceWorkItemsUpdateNamespacesWorkItemsChildrenPayloadBuilder.builder()
                .moveBeforeId(3_000_000_000L)
                .build();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionPayload
            instanceWorkItemsUpdateNamespacesWorkItemsDiscussionPayload() {
        return GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionPayloadBuilder.builder()
                .resolved(true)
                .build();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionsNotePayload
            instanceWorkItemsUpdateNamespacesWorkItemsDiscussionsNotePayload() {
        return GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionsNotePayloadBuilder.builder()
                .body("body")
                .build();
    }

    public static GitLabInstanceWorkItemsUpdateNamespacesWorkItemsNotePayload
            instanceWorkItemsUpdateNamespacesWorkItemsNotePayload() {
        return GitLabInstanceWorkItemsUpdateNamespacesWorkItemsNotePayloadBuilder.builder()
                .body("body")
                .build();
    }

    public static GitLabProjectWorkItemsCreateWorkItemFeatures projectWorkItemsCreateWorkItemFeatures() {
        return GitLabProjectWorkItemsCreateWorkItemFeaturesBuilder.builder()
                .description(projectWorkItemsCreateWorkItemFeaturesDescription())
                .assignees(projectWorkItemsCreateWorkItemFeaturesAssignees())
                .labels(projectWorkItemsCreateWorkItemFeaturesLabels())
                .milestone(projectWorkItemsCreateWorkItemFeaturesMilestone())
                .hierarchy(projectWorkItemsCreateWorkItemFeaturesHierarchy())
                .startAndDueDate(projectWorkItemsCreateWorkItemFeaturesStartAndDueDate())
                .linkedItems(projectWorkItemsCreateWorkItemFeaturesLinkedItems())
                .crmContacts(projectWorkItemsCreateWorkItemFeaturesCrmContacts())
                .color(projectWorkItemsCreateWorkItemFeaturesColor())
                .healthStatus(projectWorkItemsCreateWorkItemFeaturesHealthStatus())
                .iteration(projectWorkItemsCreateWorkItemFeaturesIteration())
                .weight(projectWorkItemsCreateWorkItemFeaturesWeight())
                .status(projectWorkItemsCreateWorkItemFeaturesStatus())
                .agentPlan(projectWorkItemsCreateWorkItemFeaturesAgentPlan())
                .customFields(List.of(projectWorkItemsCreateWorkItemFeaturesCustomField()))
                .build();
    }

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesAgentPlan
            projectWorkItemsCreateWorkItemFeaturesAgentPlan() {
        return GitLabProjectWorkItemsCreateWorkItemFeaturesAgentPlanBuilder.builder()
                .content("content")
                .readinessScore(1)
                .readinessScoreFeedback("readiness_score_feedback")
                .build();
    }

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesAssignees
            projectWorkItemsCreateWorkItemFeaturesAssignees() {
        return GitLabProjectWorkItemsCreateWorkItemFeaturesAssigneesBuilder.builder()
                .assigneeIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesColor projectWorkItemsCreateWorkItemFeaturesColor() {
        return GitLabProjectWorkItemsCreateWorkItemFeaturesColorBuilder.builder()
                .color("color")
                .build();
    }

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesCrmContacts
            projectWorkItemsCreateWorkItemFeaturesCrmContacts() {
        return GitLabProjectWorkItemsCreateWorkItemFeaturesCrmContactsBuilder.builder()
                .contactIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesCustomField
            projectWorkItemsCreateWorkItemFeaturesCustomField() {
        return GitLabProjectWorkItemsCreateWorkItemFeaturesCustomFieldBuilder.builder()
                .customFieldId(3_000_000_000L)
                .textValue("text_value")
                .numberValue(1.5)
                .dateValue(LocalDate.parse("2026-01-01"))
                .selectedOptionIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesDescription
            projectWorkItemsCreateWorkItemFeaturesDescription() {
        return GitLabProjectWorkItemsCreateWorkItemFeaturesDescriptionBuilder.builder()
                .description("description")
                .build();
    }

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesHealthStatus
            projectWorkItemsCreateWorkItemFeaturesHealthStatus() {
        return GitLabProjectWorkItemsCreateWorkItemFeaturesHealthStatusBuilder.builder()
                .healthStatus(GitLabProjectWorkItemsCreateWorkItemFeaturesHealthStatusHealthStatus.ON_TRACK)
                .build();
    }

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesHierarchy
            projectWorkItemsCreateWorkItemFeaturesHierarchy() {
        return GitLabProjectWorkItemsCreateWorkItemFeaturesHierarchyBuilder.builder()
                .parentId(3_000_000_000L)
                .build();
    }

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesIteration
            projectWorkItemsCreateWorkItemFeaturesIteration() {
        return GitLabProjectWorkItemsCreateWorkItemFeaturesIterationBuilder.builder()
                .iterationId(3_000_000_000L)
                .build();
    }

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesLabels projectWorkItemsCreateWorkItemFeaturesLabels() {
        return GitLabProjectWorkItemsCreateWorkItemFeaturesLabelsBuilder.builder()
                .labelIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesLinkedItems
            projectWorkItemsCreateWorkItemFeaturesLinkedItems() {
        return GitLabProjectWorkItemsCreateWorkItemFeaturesLinkedItemsBuilder.builder()
                .workItemsIds(List.of(3_000_000_000L))
                .linkType(GitLabProjectWorkItemsCreateWorkItemFeaturesLinkedItemsLinkType.RELATES_TO)
                .build();
    }

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesMilestone
            projectWorkItemsCreateWorkItemFeaturesMilestone() {
        return GitLabProjectWorkItemsCreateWorkItemFeaturesMilestoneBuilder.builder()
                .milestoneId(3_000_000_000L)
                .build();
    }

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesStartAndDueDate
            projectWorkItemsCreateWorkItemFeaturesStartAndDueDate() {
        return GitLabProjectWorkItemsCreateWorkItemFeaturesStartAndDueDateBuilder.builder()
                .startDate(LocalDate.parse("2026-01-01"))
                .dueDate(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesStatus projectWorkItemsCreateWorkItemFeaturesStatus() {
        return GitLabProjectWorkItemsCreateWorkItemFeaturesStatusBuilder.builder()
                .statusId(3_000_000_000L)
                .name("name")
                .build();
    }

    public static GitLabProjectWorkItemsCreateWorkItemFeaturesWeight projectWorkItemsCreateWorkItemFeaturesWeight() {
        return GitLabProjectWorkItemsCreateWorkItemFeaturesWeightBuilder.builder()
                .weight(1)
                .build();
    }

    public static GitLabProjectWorkItemsCreateWorkItemPayload projectWorkItemsCreateWorkItemPayload() {
        return GitLabProjectWorkItemsCreateWorkItemPayloadBuilder.builder()
                .title("title")
                .workItemTypeName("work_item_type_name")
                .confidential(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .features(projectWorkItemsCreateWorkItemFeatures())
                .fields("fields")
                .build();
    }

    public static GitLabProjectWorkItemsCreateWorkItemsDiscussionPayload
            projectWorkItemsCreateWorkItemsDiscussionPayload() {
        return GitLabProjectWorkItemsCreateWorkItemsDiscussionPayloadBuilder.builder()
                .body("body")
                .internal(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabProjectWorkItemsCreateWorkItemsDiscussionsNotePayload
            projectWorkItemsCreateWorkItemsDiscussionsNotePayload() {
        return GitLabProjectWorkItemsCreateWorkItemsDiscussionsNotePayloadBuilder.builder()
                .body("body")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabProjectWorkItemsCreateWorkItemsNotePayload projectWorkItemsCreateWorkItemsNotePayload() {
        return GitLabProjectWorkItemsCreateWorkItemsNotePayloadBuilder.builder()
                .body("body")
                .internal(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabProjectWorkItemsGetWorkItemFilter projectWorkItemsGetWorkItemFilter() {
        return GitLabProjectWorkItemsGetWorkItemFilterBuilder.builder()
                .fields("fields")
                .features("features")
                .build();
    }

    public static GitLabProjectWorkItemsListWorkItemsAwardEmojiFilter projectWorkItemsListWorkItemsAwardEmojiFilter() {
        return GitLabProjectWorkItemsListWorkItemsAwardEmojiFilterBuilder.builder()
                .cursor("cursor")
                .build();
    }

    public static GitLabProjectWorkItemsListWorkItemsChildrenFilter projectWorkItemsListWorkItemsChildrenFilter() {
        return GitLabProjectWorkItemsListWorkItemsChildrenFilterBuilder.builder()
                .fields("fields")
                .features("features")
                .state(GitLabProjectWorkItemsListWorkItemsChildrenState.OPENED)
                .cursor("cursor")
                .build();
    }

    public static GitLabProjectWorkItemsListWorkItemsClosingMergeRequestsFilter
            projectWorkItemsListWorkItemsClosingMergeRequestsFilter() {
        return GitLabProjectWorkItemsListWorkItemsClosingMergeRequestsFilterBuilder.builder()
                .cursor("cursor")
                .build();
    }

    public static GitLabProjectWorkItemsListWorkItemsCurrentUserTodosFilter
            projectWorkItemsListWorkItemsCurrentUserTodosFilter() {
        return GitLabProjectWorkItemsListWorkItemsCurrentUserTodosFilterBuilder.builder()
                .state(GitLabProjectWorkItemsListWorkItemsCurrentUserTodosState.PENDING)
                .cursor("cursor")
                .build();
    }

    public static GitLabProjectWorkItemsListWorkItemsDiscussionsFilter
            projectWorkItemsListWorkItemsDiscussionsFilter() {
        return GitLabProjectWorkItemsListWorkItemsDiscussionsFilterBuilder.builder()
                .sort(GitLabProjectWorkItemsListWorkItemsDiscussionsSort.ASC)
                .activityFilter(GitLabProjectWorkItemsListWorkItemsDiscussionsActivityFilter.ALL_NOTES)
                .cursor("cursor")
                .build();
    }

    public static GitLabProjectWorkItemsListWorkItemsDiscussionsNotesFilter
            projectWorkItemsListWorkItemsDiscussionsNotesFilter() {
        return GitLabProjectWorkItemsListWorkItemsDiscussionsNotesFilterBuilder.builder()
                .cursor("cursor")
                .build();
    }

    public static GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilter
            projectWorkItemsListWorkItemsEmailParticipantsFilter() {
        return GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilterBuilder.builder()
                .fields("fields")
                .cursor("cursor")
                .build();
    }

    public static GitLabProjectWorkItemsListWorkItemsFeatureFlagsFilter
            projectWorkItemsListWorkItemsFeatureFlagsFilter() {
        return GitLabProjectWorkItemsListWorkItemsFeatureFlagsFilterBuilder.builder()
                .cursor("cursor")
                .build();
    }

    public static GitLabProjectWorkItemsListWorkItemsFilter projectWorkItemsListWorkItemsFilter() {
        return GitLabProjectWorkItemsListWorkItemsFilterBuilder.builder()
                .cursor("cursor")
                .ids(List.of(3_000_000_000L))
                .iids(List.of("iid"))
                .state(GitLabProjectWorkItemsListWorkItemsState.OPENED)
                .workItemTypeIds(List.of(3_000_000_000L))
                .workItemTypeNames(List.of("work_item_type_name"))
                .authorUsername("author_username")
                .assigneeUsernames(List.of("assignee_username"))
                .assigneeWildcardId(GitLabProjectWorkItemsListWorkItemsAssigneeWildcardId.NONE)
                .labelName(List.of("label_name"))
                .milestoneTitle(List.of("milestone_title"))
                .milestoneWildcardId(GitLabProjectWorkItemsListWorkItemsMilestoneWildcardId.NONE)
                .myReactionEmoji("my_reaction_emoji")
                .createdBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .createdAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .closedBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .closedAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .dueBefore(Instant.parse("2026-01-01T00:00:00Z"))
                .dueAfter(Instant.parse("2026-01-01T00:00:00Z"))
                .relativeDateFiltersCreatedAfterAmount(1)
                .relativeDateFiltersCreatedAfterUnit(
                        GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersCreatedAfterUnit.DAY)
                .relativeDateFiltersCreatedBeforeAmount(1)
                .relativeDateFiltersCreatedBeforeUnit(
                        GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersCreatedBeforeUnit.DAY)
                .relativeDateFiltersUpdatedAfterAmount(1)
                .relativeDateFiltersUpdatedAfterUnit(
                        GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersUpdatedAfterUnit.DAY)
                .relativeDateFiltersUpdatedBeforeAmount(1)
                .relativeDateFiltersUpdatedBeforeUnit(
                        GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersUpdatedBeforeUnit.DAY)
                .relativeDateFiltersClosedAfterAmount(1)
                .relativeDateFiltersClosedAfterUnit(
                        GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersClosedAfterUnit.DAY)
                .relativeDateFiltersClosedBeforeAmount(1)
                .relativeDateFiltersClosedBeforeUnit(
                        GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersClosedBeforeUnit.DAY)
                .relativeDateFiltersDueAfterAmount(1)
                .relativeDateFiltersDueAfterUnit(GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersDueAfterUnit.DAY)
                .relativeDateFiltersDueBeforeAmount(1)
                .relativeDateFiltersDueBeforeUnit(
                        GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersDueBeforeUnit.DAY)
                .search("search")
                .in(List.of(GitLabProjectWorkItemsListWorkItemsIn.TITLE))
                .timeframeStart(LocalDate.parse("2026-01-01"))
                .timeframeEnd(LocalDate.parse("2026-01-01"))
                .confidential(true)
                .subscribed(GitLabProjectWorkItemsListWorkItemsSubscribed.EXPLICITLY_SUBSCRIBED)
                .parentIds(List.of(3_000_000_000L))
                .parentWildcardId(GitLabProjectWorkItemsListWorkItemsParentWildcardId.NONE)
                .includeDescendantWorkItems(true)
                .releaseTag(List.of("release_tag"))
                .releaseTagWildcardId(GitLabProjectWorkItemsListWorkItemsReleaseTagWildcardId.NONE)
                .crmContactId("crm_contact_id")
                .crmOrganizationId("crm_organization_id")
                .notAssigneeUsernames(List.of("not[assignee_usernames]"))
                .notAuthorUsername(List.of("not[author_username]"))
                .notLabelName(List.of("not[label_name]"))
                .notMilestoneTitle(List.of("not[milestone_title]"))
                .notMilestoneWildcardId(GitLabProjectWorkItemsListWorkItemsNotMilestoneWildcardId.STARTED)
                .notMyReactionEmoji("not[my_reaction_emoji]")
                .notParentIds(List.of(3_000_000_000L))
                .notReleaseTag(List.of("not[release_tag]"))
                .notWorkItemTypeIds(List.of(3_000_000_000L))
                .notWorkItemTypeNames(List.of("not[work_item_type_names]"))
                .notIterationId(3_000_000_000L)
                .notIterationWildcardId(GitLabProjectWorkItemsListWorkItemsNotIterationWildcardId.NONE)
                .notHealthStatusFilter(List.of(GitLabProjectWorkItemsListWorkItemsNotHealthStatusFilter.ON_TRACK))
                .notWeight("not[weight]")
                .orAssigneeUsernames(List.of("or[assignee_usernames]"))
                .orAuthorUsernames(List.of("or[author_usernames]"))
                .orLabelNames(List.of("or[label_names]"))
                .iterationId(3_000_000_000L)
                .iterationWildcardId(GitLabProjectWorkItemsListWorkItemsIterationWildcardId.NONE)
                .iterationCadenceId(List.of(3_000_000_000L))
                .healthStatusFilter(GitLabProjectWorkItemsListWorkItemsHealthStatusFilter.NONE)
                .weight("weight")
                .weightWildcardId(GitLabProjectWorkItemsListWorkItemsWeightWildcardId.NONE)
                .customFieldCustomFieldId(3_000_000_000L)
                .customFieldCustomFieldName("custom_field[][custom_field_name]")
                .customFieldSelectedOptionIds(List.of(3_000_000_000L))
                .customFieldSelectedOptionValues(List.of("custom_field[][selected_option_values]"))
                .statusId(3_000_000_000L)
                .statusName("status[name]")
                .verificationStatusWidgetVerificationStatus(
                        GitLabProjectWorkItemsListWorkItemsVerificationStatusWidgetVerificationStatus.PASSED)
                .progressWidgetGreaterThanOrEqualTo(1)
                .progressWidgetLessThanOrEqualTo(1)
                .orderBy(GitLabProjectWorkItemsListWorkItemsOrderBy.CLOSED_AT)
                .sort(GitLabProjectWorkItemsListWorkItemsSort.ASC)
                .fields("fields")
                .features("features")
                .build();
    }

    public static GitLabProjectWorkItemsListWorkItemsLinkedItemsFilter
            projectWorkItemsListWorkItemsLinkedItemsFilter() {
        return GitLabProjectWorkItemsListWorkItemsLinkedItemsFilterBuilder.builder()
                .fields("fields")
                .features("features")
                .state(GitLabProjectWorkItemsListWorkItemsLinkedItemsState.OPENED)
                .linkType(GitLabProjectWorkItemsListWorkItemsLinkedItemsLinkType.RELATES_TO)
                .cursor("cursor")
                .build();
    }

    public static GitLabProjectWorkItemsListWorkItemsLinkedResourcesFilter
            projectWorkItemsListWorkItemsLinkedResourcesFilter() {
        return GitLabProjectWorkItemsListWorkItemsLinkedResourcesFilterBuilder.builder()
                .cursor("cursor")
                .build();
    }

    public static GitLabProjectWorkItemsListWorkItemsNotesFilter projectWorkItemsListWorkItemsNotesFilter() {
        return GitLabProjectWorkItemsListWorkItemsNotesFilterBuilder.builder()
                .orderBy(GitLabProjectWorkItemsListWorkItemsNotesOrderBy.CREATED_AT)
                .sort(GitLabProjectWorkItemsListWorkItemsNotesSort.ASC)
                .activityFilter(GitLabProjectWorkItemsListWorkItemsNotesActivityFilter.ALL_NOTES)
                .cursor("cursor")
                .build();
    }

    public static GitLabProjectWorkItemsListWorkItemsRelatedBranchesFilter
            projectWorkItemsListWorkItemsRelatedBranchesFilter() {
        return GitLabProjectWorkItemsListWorkItemsRelatedBranchesFilterBuilder.builder()
                .cursor("cursor")
                .build();
    }

    public static GitLabProjectWorkItemsListWorkItemsRelatedMergeRequestsFilter
            projectWorkItemsListWorkItemsRelatedMergeRequestsFilter() {
        return GitLabProjectWorkItemsListWorkItemsRelatedMergeRequestsFilterBuilder.builder()
                .cursor("cursor")
                .build();
    }

    public static GitLabProjectWorkItemsListWorkItemsResourceLabelEventsFilter
            projectWorkItemsListWorkItemsResourceLabelEventsFilter() {
        return GitLabProjectWorkItemsListWorkItemsResourceLabelEventsFilterBuilder.builder()
                .cursor("cursor")
                .build();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeatures projectWorkItemsUpdateWorkItemFeatures() {
        return GitLabProjectWorkItemsUpdateWorkItemFeaturesBuilder.builder()
                .description(projectWorkItemsUpdateWorkItemFeaturesDescription())
                .assignees(projectWorkItemsUpdateWorkItemFeaturesAssignees())
                .labels(projectWorkItemsUpdateWorkItemFeaturesLabels())
                .milestone(projectWorkItemsUpdateWorkItemFeaturesMilestone())
                .hierarchy(projectWorkItemsUpdateWorkItemFeaturesHierarchy())
                .startAndDueDate(projectWorkItemsUpdateWorkItemFeaturesStartAndDueDate())
                .crmContacts(projectWorkItemsUpdateWorkItemFeaturesCrmContacts())
                .notes(projectWorkItemsUpdateWorkItemFeaturesNotes())
                .notifications(projectWorkItemsUpdateWorkItemFeaturesNotifications())
                .currentUserTodos(projectWorkItemsUpdateWorkItemFeaturesCurrentUserTodos())
                .awardEmoji(projectWorkItemsUpdateWorkItemFeaturesAwardEmoji())
                .timeTracking(projectWorkItemsUpdateWorkItemFeaturesTimeTracking())
                .color(projectWorkItemsUpdateWorkItemFeaturesColor())
                .healthStatus(projectWorkItemsUpdateWorkItemFeaturesHealthStatus())
                .iteration(projectWorkItemsUpdateWorkItemFeaturesIteration())
                .weight(projectWorkItemsUpdateWorkItemFeaturesWeight())
                .progress(projectWorkItemsUpdateWorkItemFeaturesProgress())
                .verificationStatus(projectWorkItemsUpdateWorkItemFeaturesVerificationStatus())
                .status(projectWorkItemsUpdateWorkItemFeaturesStatus())
                .agentPlan(projectWorkItemsUpdateWorkItemFeaturesAgentPlan())
                .customFields(List.of(projectWorkItemsUpdateWorkItemFeaturesCustomField()))
                .build();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesAgentPlan
            projectWorkItemsUpdateWorkItemFeaturesAgentPlan() {
        return GitLabProjectWorkItemsUpdateWorkItemFeaturesAgentPlanBuilder.builder()
                .content("content")
                .readinessScore(1)
                .readinessScoreFeedback("readiness_score_feedback")
                .build();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesAssignees
            projectWorkItemsUpdateWorkItemFeaturesAssignees() {
        return GitLabProjectWorkItemsUpdateWorkItemFeaturesAssigneesBuilder.builder()
                .assigneeIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesAwardEmoji
            projectWorkItemsUpdateWorkItemFeaturesAwardEmoji() {
        return GitLabProjectWorkItemsUpdateWorkItemFeaturesAwardEmojiBuilder.builder()
                .action(GitLabProjectWorkItemsUpdateWorkItemFeaturesAwardEmojiAction.ADD)
                .name("name")
                .build();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesColor projectWorkItemsUpdateWorkItemFeaturesColor() {
        return GitLabProjectWorkItemsUpdateWorkItemFeaturesColorBuilder.builder()
                .color("color")
                .build();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesCrmContacts
            projectWorkItemsUpdateWorkItemFeaturesCrmContacts() {
        return GitLabProjectWorkItemsUpdateWorkItemFeaturesCrmContactsBuilder.builder()
                .contactIds(List.of(3_000_000_000L))
                .operationMode(GitLabProjectWorkItemsUpdateWorkItemFeaturesCrmContactsOperationMode.REPLACE)
                .build();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesCurrentUserTodos
            projectWorkItemsUpdateWorkItemFeaturesCurrentUserTodos() {
        return GitLabProjectWorkItemsUpdateWorkItemFeaturesCurrentUserTodosBuilder.builder()
                .action(GitLabProjectWorkItemsUpdateWorkItemFeaturesCurrentUserTodosAction.MARK_AS_DONE)
                .todoId(3_000_000_000L)
                .build();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesCustomField
            projectWorkItemsUpdateWorkItemFeaturesCustomField() {
        return GitLabProjectWorkItemsUpdateWorkItemFeaturesCustomFieldBuilder.builder()
                .customFieldId(3_000_000_000L)
                .textValue("text_value")
                .numberValue(1.5)
                .dateValue(LocalDate.parse("2026-01-01"))
                .selectedOptionIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesDescription
            projectWorkItemsUpdateWorkItemFeaturesDescription() {
        return GitLabProjectWorkItemsUpdateWorkItemFeaturesDescriptionBuilder.builder()
                .description("description")
                .build();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesHealthStatus
            projectWorkItemsUpdateWorkItemFeaturesHealthStatus() {
        return GitLabProjectWorkItemsUpdateWorkItemFeaturesHealthStatusBuilder.builder()
                .healthStatus(GitLabProjectWorkItemsUpdateWorkItemFeaturesHealthStatusHealthStatus.ON_TRACK)
                .build();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesHierarchy
            projectWorkItemsUpdateWorkItemFeaturesHierarchy() {
        return GitLabProjectWorkItemsUpdateWorkItemFeaturesHierarchyBuilder.builder()
                .parentId(3_000_000_000L)
                .build();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesIteration
            projectWorkItemsUpdateWorkItemFeaturesIteration() {
        return GitLabProjectWorkItemsUpdateWorkItemFeaturesIterationBuilder.builder()
                .iterationId(3_000_000_000L)
                .build();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesLabels projectWorkItemsUpdateWorkItemFeaturesLabels() {
        return GitLabProjectWorkItemsUpdateWorkItemFeaturesLabelsBuilder.builder()
                .addLabelIds(List.of(3_000_000_000L))
                .removeLabelIds(List.of(3_000_000_000L))
                .build();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesMilestone
            projectWorkItemsUpdateWorkItemFeaturesMilestone() {
        return GitLabProjectWorkItemsUpdateWorkItemFeaturesMilestoneBuilder.builder()
                .milestoneId(3_000_000_000L)
                .build();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesNotes projectWorkItemsUpdateWorkItemFeaturesNotes() {
        return GitLabProjectWorkItemsUpdateWorkItemFeaturesNotesBuilder.builder()
                .discussionLocked(true)
                .build();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesNotifications
            projectWorkItemsUpdateWorkItemFeaturesNotifications() {
        return GitLabProjectWorkItemsUpdateWorkItemFeaturesNotificationsBuilder.builder()
                .subscribed(true)
                .build();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesProgress
            projectWorkItemsUpdateWorkItemFeaturesProgress() {
        return GitLabProjectWorkItemsUpdateWorkItemFeaturesProgressBuilder.builder()
                .currentValue(1)
                .startValue(1)
                .endValue(1)
                .build();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesStartAndDueDate
            projectWorkItemsUpdateWorkItemFeaturesStartAndDueDate() {
        return GitLabProjectWorkItemsUpdateWorkItemFeaturesStartAndDueDateBuilder.builder()
                .startDate(LocalDate.parse("2026-01-01"))
                .dueDate(LocalDate.parse("2026-01-01"))
                .build();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesStatus projectWorkItemsUpdateWorkItemFeaturesStatus() {
        return GitLabProjectWorkItemsUpdateWorkItemFeaturesStatusBuilder.builder()
                .statusId(3_000_000_000L)
                .name("name")
                .build();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTracking
            projectWorkItemsUpdateWorkItemFeaturesTimeTracking() {
        return GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTrackingBuilder.builder()
                .timeEstimate("time_estimate")
                .timelog(projectWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelog())
                .build();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelog
            projectWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelog() {
        return GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelogBuilder.builder()
                .timeSpent("time_spent")
                .spentAt(Instant.parse("2026-01-01T00:00:00Z"))
                .summary("summary")
                .build();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesVerificationStatus
            projectWorkItemsUpdateWorkItemFeaturesVerificationStatus() {
        return GitLabProjectWorkItemsUpdateWorkItemFeaturesVerificationStatusBuilder.builder()
                .verificationStatus(
                        GitLabProjectWorkItemsUpdateWorkItemFeaturesVerificationStatusVerificationStatus.PASSED)
                .build();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemFeaturesWeight projectWorkItemsUpdateWorkItemFeaturesWeight() {
        return GitLabProjectWorkItemsUpdateWorkItemFeaturesWeightBuilder.builder()
                .weight(1)
                .build();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemPayload projectWorkItemsUpdateWorkItemPayload() {
        return GitLabProjectWorkItemsUpdateWorkItemPayloadBuilder.builder()
                .title("title")
                .confidential(true)
                .stateEvent(GitLabProjectWorkItemsUpdateWorkItemStateEvent.CLOSE)
                .lockVersion(1)
                .workItemTypeName("work_item_type_name")
                .workItemTypeId(3_000_000_000L)
                .features(projectWorkItemsUpdateWorkItemFeatures())
                .fields("fields")
                .build();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemsChildrenPayload
            projectWorkItemsUpdateWorkItemsChildrenPayload() {
        return GitLabProjectWorkItemsUpdateWorkItemsChildrenPayloadBuilder.builder()
                .moveBeforeId(3_000_000_000L)
                .build();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemsDiscussionPayload
            projectWorkItemsUpdateWorkItemsDiscussionPayload() {
        return GitLabProjectWorkItemsUpdateWorkItemsDiscussionPayloadBuilder.builder()
                .resolved(true)
                .build();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemsDiscussionsNotePayload
            projectWorkItemsUpdateWorkItemsDiscussionsNotePayload() {
        return GitLabProjectWorkItemsUpdateWorkItemsDiscussionsNotePayloadBuilder.builder()
                .body("body")
                .build();
    }

    public static GitLabProjectWorkItemsUpdateWorkItemsNotePayload projectWorkItemsUpdateWorkItemsNotePayload() {
        return GitLabProjectWorkItemsUpdateWorkItemsNotePayloadBuilder.builder()
                .body("body")
                .build();
    }

    public static GitLabWorkItemBasic workItemBasic() {
        return GitLabWorkItemBasicBuilder.builder()
                .id(3_000_000_000L)
                .globalId("gid://gitlab/WorkItem/1")
                .iid(3_000_000_000L)
                .title("Fix the bug")
                .state("opened")
                .confidential(true)
                .imported(true)
                .hidden(true)
                .lockVersion(1)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .titleHtml("<p>Fix the bug</p>")
                .author(workItemsAuthor())
                .externalAuthor("user@example.com")
                .closedBy(workItemsAuthor())
                .workItemType(workItemsType())
                .namespace(CommonCatalogFixtures.namespaceBasic())
                .createNoteEmail("issue-1@example.com")
                .duplicatedToWorkItemUrl("https://gitlab.example.com/groups/gitlab-org/-/work_items/2")
                .movedToWorkItemUrl("https://gitlab.example.com/groups/gitlab-org/-/work_items/3")
                .movedToId(3_000_000_000L)
                .reference("gitlab-org#1")
                .webUrl("https://gitlab.example.com/groups/gitlab-org/-/work_items/1")
                .webPath("/groups/gitlab-org/-/work_items/1")
                .userPermissions(workItemsPermissions())
                .userDiscussionsCount(1)
                .hasChildren(true)
                .features(workItemsFeaturesEntity())
                .build();
    }

    public static GitLabWorkItemsAuthor workItemsAuthor() {
        return GitLabWorkItemsAuthorBuilder.builder()
                .id(3_000_000_000L)
                .username("admin")
                .publicEmail("john@example.com")
                .name("Administrator")
                .state("active")
                .locked(true)
                .avatarUrl("https://gravatar.com/avatar/1")
                .avatarPath("/user/avatar/28/The-Big-Lebowski-400-400.png")
                .customAttributes(List.of(CommonCatalogFixtures.customAttribute()))
                .webUrl("https://gitlab.example.com/root")
                .webPath("/root")
                .build();
    }

    public static GitLabWorkItemsEmailParticipant workItemsEmailParticipant() {
        return GitLabWorkItemsEmailParticipantBuilder.builder()
                .id(3_000_000_000L)
                .email("us**@ex*****.com")
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabWorkItemsFeaturesAgentPlan workItemsFeaturesAgentPlan() {
        return GitLabWorkItemsFeaturesAgentPlanBuilder.builder()
                .aiPlanningEnabled(true)
                .hasContent(true)
                .readinessScore(1)
                .build();
    }

    public static GitLabWorkItemsFeaturesAgentPresence workItemsFeaturesAgentPresence() {
        return GitLabWorkItemsFeaturesAgentPresenceBuilder.builder()
                .sessionId("gid://gitlab/Ai::DuoWorkflows::Workflow/1")
                .sessionWebPath("/gitlab-org/gitlab/-/automate/agent-sessions/1")
                .agentName("Developer Agent")
                .agentCatalogWebPath("/explore/ai-catalog/agents/1")
                .sourceType("slack")
                .sourceLink("https://slack.com/archives/C123/p456")
                .triggerSource(GitLabWorkItemsFeaturesAgentPresenceTriggerSource.HUMAN)
                .user(CommonCatalogFixtures.userBasic())
                .userPermissions(workItemsFeaturesAgentPresenceUserPermissions())
                .build();
    }

    public static GitLabWorkItemsFeaturesAgentPresenceUserPermissions workItemsFeaturesAgentPresenceUserPermissions() {
        return GitLabWorkItemsFeaturesAgentPresenceUserPermissionsBuilder.builder()
                .readDuoWorkflow(true)
                .build();
    }

    public static GitLabWorkItemsFeaturesAwardEmoji workItemsFeaturesAwardEmoji() {
        return GitLabWorkItemsFeaturesAwardEmojiBuilder.builder()
                .upvotes(1)
                .downvotes(1)
                .newCustomEmojiPath("/groups/gitlab-org/-/custom_emoji/new")
                .build();
    }

    public static GitLabWorkItemsFeaturesClosingMergeRequest workItemsFeaturesClosingMergeRequest() {
        return GitLabWorkItemsFeaturesClosingMergeRequestBuilder.builder()
                .id(3_000_000_000L)
                .fromMrDescription(true)
                .mergeRequest(CommonCatalogFixtures.mergeRequestBasic())
                .build();
    }

    public static GitLabWorkItemsFeaturesColor workItemsFeaturesColor() {
        return GitLabWorkItemsFeaturesColorBuilder.builder()
                .color("#A8DADC")
                .textColor(GitLabWorkItemsFeaturesColorTextColor.N_1_F1_E24)
                .build();
    }

    public static GitLabWorkItemsFeaturesCustomFields workItemsFeaturesCustomFields() {
        return GitLabWorkItemsFeaturesCustomFieldsBuilder.builder()
                .customFieldValues(List.of(workItemsFeaturesCustomFieldsCustomFieldValue()))
                .build();
    }

    public static GitLabWorkItemsFeaturesCustomFieldsCustomField workItemsFeaturesCustomFieldsCustomField() {
        return GitLabWorkItemsFeaturesCustomFieldsCustomFieldBuilder.builder()
                .id(3_000_000_000L)
                .name("Priority")
                .fieldType(GitLabWorkItemsFeaturesCustomFieldsCustomFieldType.SINGLE_SELECT)
                .active(true)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .createdBy(CommonCatalogFixtures.userBasic())
                .updatedBy(CommonCatalogFixtures.userBasic())
                .selectOptions(List.of(workItemsFeaturesCustomFieldsSelectOption()))
                .workItemTypes(List.of(workItemsType()))
                .build();
    }

    public static GitLabWorkItemsFeaturesCustomFieldsCustomFieldValue workItemsFeaturesCustomFieldsCustomFieldValue() {
        return GitLabWorkItemsFeaturesCustomFieldsCustomFieldValueBuilder.builder()
                .customField(workItemsFeaturesCustomFieldsCustomField())
                .value("In progress")
                .selectedOptions(List.of(workItemsFeaturesCustomFieldsSelectOption()))
                .build();
    }

    public static GitLabWorkItemsFeaturesCustomFieldsSelectOption workItemsFeaturesCustomFieldsSelectOption() {
        return GitLabWorkItemsFeaturesCustomFieldsSelectOptionBuilder.builder()
                .id(3_000_000_000L)
                .value("High")
                .build();
    }

    public static GitLabWorkItemsFeaturesDescription workItemsFeaturesDescription() {
        return GitLabWorkItemsFeaturesDescriptionBuilder.builder()
                .description("Repellendus impedit et vel velit dignissimos.")
                .descriptionHtml("<p>Repellendus impedit et vel velit dignissimos.</p>")
                .edited(true)
                .lastEditedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .lastEditedBy(CommonCatalogFixtures.userBasic())
                .taskCompletionStatus(CommonCatalogFixtures.taskCompletionStatus())
                .build();
    }

    public static GitLabWorkItemsFeaturesDesigns workItemsFeaturesDesigns() {
        return GitLabWorkItemsFeaturesDesignsBuilder.builder()
                .designCollection(workItemsFeaturesDesignsDesignCollection())
                .build();
    }

    public static GitLabWorkItemsFeaturesDesignsDesignCollection workItemsFeaturesDesignsDesignCollection() {
        return GitLabWorkItemsFeaturesDesignsDesignCollectionBuilder.builder()
                .copyState(GitLabWorkItemsFeaturesDesignsDesignCollectionCopyState.READY)
                .build();
    }

    public static GitLabWorkItemsFeaturesDevelopment workItemsFeaturesDevelopment() {
        return GitLabWorkItemsFeaturesDevelopmentBuilder.builder()
                .closingMergeRequestsCount(1)
                .willAutoCloseByMergeRequest(true)
                .build();
    }

    public static GitLabWorkItemsFeaturesEntity workItemsFeaturesEntity() {
        return GitLabWorkItemsFeaturesEntityBuilder.builder()
                .description(workItemsFeaturesDescription())
                .assignees(List.of(CommonCatalogFixtures.userBasic()))
                .labels(workItemsFeaturesLabels())
                .milestone(CommonCatalogFixtures.milestone())
                .startAndDueDate(workItemsFeaturesStartAndDueDate())
                .designs(workItemsFeaturesDesigns())
                .timeTracking(workItemsFeaturesTimeTracking())
                .errorTracking(workItemsFeaturesErrorTracking())
                .hierarchy(workItemsFeaturesHierarchy())
                .awardEmoji(workItemsFeaturesAwardEmoji())
                .development(workItemsFeaturesDevelopment())
                .notifications(workItemsFeaturesNotifications())
                .color(workItemsFeaturesColor())
                .progress(workItemsFeaturesProgress())
                .iteration(workItemsFeaturesIteration())
                .healthStatus(workItemsFeaturesHealthStatus())
                .weight(workItemsFeaturesWeight())
                .requirementLegacy(workItemsFeaturesRequirementLegacy())
                .status(workItemsFeaturesStatus())
                .verificationStatus(workItemsFeaturesVerificationStatus())
                .linkedItems(workItemsFeaturesLinkedItems())
                .agentPresence(workItemsFeaturesAgentPresence())
                .agentPlan(workItemsFeaturesAgentPlan())
                .customFields(workItemsFeaturesCustomFields())
                .build();
    }

    public static GitLabWorkItemsFeaturesErrorTracking workItemsFeaturesErrorTracking() {
        return GitLabWorkItemsFeaturesErrorTrackingBuilder.builder()
                .identifier(1)
                .build();
    }

    public static GitLabWorkItemsFeaturesFeatureFlag workItemsFeaturesFeatureFlag() {
        return GitLabWorkItemsFeaturesFeatureFlagBuilder.builder()
                .id(3_000_000_000L)
                .name("my_feature_flag")
                .active(true)
                .path("/group/project/-/feature_flags/1/edit")
                .reference("[feature_flag:1]")
                .build();
    }

    public static GitLabWorkItemsFeaturesHealthStatus workItemsFeaturesHealthStatus() {
        return GitLabWorkItemsFeaturesHealthStatusBuilder.builder()
                .healthStatus(GitLabWorkItemsFeaturesHealthStatusHealthStatus.ON_TRACK)
                .build();
    }

    public static GitLabWorkItemsFeaturesHierarchy workItemsFeaturesHierarchy() {
        return GitLabWorkItemsFeaturesHierarchyBuilder.builder()
                .parent(workItemsFeaturesHierarchyParent())
                .hasParent(true)
                .build();
    }

    public static GitLabWorkItemsFeaturesHierarchyParent workItemsFeaturesHierarchyParent() {
        return GitLabWorkItemsFeaturesHierarchyParentBuilder.builder()
                .id(3_000_000_000L)
                .globalId("gid://gitlab/WorkItem/1")
                .iid(3_000_000_000L)
                .title("Plan first milestone")
                .titleHtml("<p>Plan first milestone</p>")
                .state("opened")
                .confidential(true)
                .workItemType(workItemsType())
                .reference("gitlab-org/example#42")
                .webUrl("https://gitlab.example.com/groups/example/-/work_items/42")
                .webPath("/groups/example/-/work_items/42")
                .namespace(CommonCatalogFixtures.namespaceBasic())
                .build();
    }

    public static GitLabWorkItemsFeaturesIteration workItemsFeaturesIteration() {
        return GitLabWorkItemsFeaturesIterationBuilder.builder()
                .iteration(CommonCatalogFixtures.iteration())
                .build();
    }

    public static GitLabWorkItemsFeaturesLabels workItemsFeaturesLabels() {
        return GitLabWorkItemsFeaturesLabelsBuilder.builder()
                .allowsScopedLabels(true)
                .labels(List.of(workItemsLabel()))
                .build();
    }

    public static GitLabWorkItemsFeaturesLinkedItems workItemsFeaturesLinkedItems() {
        return GitLabWorkItemsFeaturesLinkedItemsBuilder.builder()
                .blockingCount(1)
                .blockedByCount(1)
                .build();
    }

    public static GitLabWorkItemsFeaturesNotifications workItemsFeaturesNotifications() {
        return GitLabWorkItemsFeaturesNotificationsBuilder.builder()
                .subscribed(true)
                .build();
    }

    public static GitLabWorkItemsFeaturesProgress workItemsFeaturesProgress() {
        return GitLabWorkItemsFeaturesProgressBuilder.builder()
                .progress(1)
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .currentValue(1)
                .startValue(1)
                .endValue(1)
                .build();
    }

    public static GitLabWorkItemsFeaturesRelatedBranch workItemsFeaturesRelatedBranch() {
        return GitLabWorkItemsFeaturesRelatedBranchBuilder.builder()
                .name("1-my-feature-branch")
                .comparePath("/group/project/-/compare/master...1-fix")
                .pipelineStatus(CommonCatalogFixtures.detailedStatusEntity())
                .build();
    }

    public static GitLabWorkItemsFeaturesRequirementLegacy workItemsFeaturesRequirementLegacy() {
        return GitLabWorkItemsFeaturesRequirementLegacyBuilder.builder()
                .legacyIid(3_000_000_000L)
                .build();
    }

    public static GitLabWorkItemsFeaturesStartAndDueDate workItemsFeaturesStartAndDueDate() {
        return GitLabWorkItemsFeaturesStartAndDueDateBuilder.builder()
                .startDate(LocalDate.parse("2026-01-01"))
                .dueDate(LocalDate.parse("2026-01-01"))
                .rollUp(true)
                .isFixed(true)
                .startDateSourcingWorkItem(workItemsFeaturesWorkItemReference())
                .startDateSourcingMilestone(CommonCatalogFixtures.milestone())
                .dueDateSourcingWorkItem(workItemsFeaturesWorkItemReference())
                .dueDateSourcingMilestone(CommonCatalogFixtures.milestone())
                .build();
    }

    public static GitLabWorkItemsFeaturesStatus workItemsFeaturesStatus() {
        return GitLabWorkItemsFeaturesStatusBuilder.builder()
                .status(workItemsFeaturesStatusStatusObject())
                .build();
    }

    public static GitLabWorkItemsFeaturesStatusStatusObject workItemsFeaturesStatusStatusObject() {
        return GitLabWorkItemsFeaturesStatusStatusObjectBuilder.builder()
                .id("gid://gitlab/WorkItems::Statuses::SystemDefined::Status/1")
                .name("To do")
                .iconName(GitLabWorkItemsFeaturesStatusStatusObjectIconName.STATUS_NEUTRAL)
                .color("#737278")
                .position(1)
                .description("description")
                .category(GitLabWorkItemsFeaturesStatusStatusObjectCategory.TRIAGE)
                .build();
    }

    public static GitLabWorkItemsFeaturesTimeTracking workItemsFeaturesTimeTracking() {
        return GitLabWorkItemsFeaturesTimeTrackingBuilder.builder()
                .timeEstimate(1)
                .totalTimeSpent(1)
                .humanReadableAttributes(workItemsFeaturesTimeTrackingHumanReadableAttributes())
                .timelogs(List.of(workItemsFeaturesTimeTrackingTimelog()))
                .build();
    }

    public static GitLabWorkItemsFeaturesTimeTrackingHumanReadableAttributes
            workItemsFeaturesTimeTrackingHumanReadableAttributes() {
        return GitLabWorkItemsFeaturesTimeTrackingHumanReadableAttributesBuilder.builder()
                .timeEstimate("3h 30m")
                .totalTimeSpent("1h 15m")
                .build();
    }

    public static GitLabWorkItemsFeaturesTimeTrackingTimelog workItemsFeaturesTimeTrackingTimelog() {
        return GitLabWorkItemsFeaturesTimeTrackingTimelogBuilder.builder()
                .id(3_000_000_000L)
                .spentAt(Instant.parse("2026-01-01T00:00:00Z"))
                .timeSpent(1)
                .user(CommonCatalogFixtures.userBasic())
                .summary("Reviewed MR")
                .build();
    }

    public static GitLabWorkItemsFeaturesVerificationStatus workItemsFeaturesVerificationStatus() {
        return GitLabWorkItemsFeaturesVerificationStatusBuilder.builder()
                .verificationStatus(GitLabWorkItemsFeaturesVerificationStatusVerificationStatus.SATISFIED)
                .build();
    }

    public static GitLabWorkItemsFeaturesWeight workItemsFeaturesWeight() {
        return GitLabWorkItemsFeaturesWeightBuilder.builder()
                .weight(1)
                .rolledUpWeight(1)
                .rolledUpCompletedWeight(1)
                .build();
    }

    public static GitLabWorkItemsFeaturesWorkItemReference workItemsFeaturesWorkItemReference() {
        return GitLabWorkItemsFeaturesWorkItemReferenceBuilder.builder()
                .id(3_000_000_000L)
                .globalId("gid://gitlab/WorkItem/1")
                .iid(3_000_000_000L)
                .title("Plan first milestone")
                .titleHtml("<p>Plan first milestone</p>")
                .state("opened")
                .confidential(true)
                .workItemType(workItemsType())
                .reference("gitlab-org/example#42")
                .webUrl("https://gitlab.example.com/groups/example/-/work_items/42")
                .webPath("/groups/example/-/work_items/42")
                .build();
    }

    public static GitLabWorkItemsLabel workItemsLabel() {
        return GitLabWorkItemsLabelBuilder.builder()
                .id(3_000_000_000L)
                .title("bug")
                .description("Bug reports")
                .color("#FF0000")
                .textColor("#FFFFFF")
                .build();
    }

    public static GitLabWorkItemsLinkedResource workItemsLinkedResource() {
        return GitLabWorkItemsLinkedResourceBuilder.builder()
                .url("https://example.zoom.us/j/123456789")
                .build();
    }

    public static GitLabWorkItemsLinkedWorkItem workItemsLinkedWorkItem() {
        return GitLabWorkItemsLinkedWorkItemBuilder.builder()
                .id(3_000_000_000L)
                .globalId("gid://gitlab/WorkItem/1")
                .iid(3_000_000_000L)
                .title("Fix the bug")
                .state("opened")
                .confidential(true)
                .imported(true)
                .hidden(true)
                .lockVersion(1)
                .createdAt(Instant.parse("2026-01-01T00:00:00Z"))
                .updatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .closedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .titleHtml("<p>Fix the bug</p>")
                .author(workItemsAuthor())
                .externalAuthor("user@example.com")
                .closedBy(workItemsAuthor())
                .workItemType(workItemsType())
                .namespace(CommonCatalogFixtures.namespaceBasic())
                .createNoteEmail("issue-1@example.com")
                .duplicatedToWorkItemUrl("https://gitlab.example.com/groups/gitlab-org/-/work_items/2")
                .movedToWorkItemUrl("https://gitlab.example.com/groups/gitlab-org/-/work_items/3")
                .movedToId(3_000_000_000L)
                .reference("gitlab-org#1")
                .webUrl("https://gitlab.example.com/groups/gitlab-org/-/work_items/1")
                .webPath("/groups/gitlab-org/-/work_items/1")
                .userPermissions(workItemsPermissions())
                .userDiscussionsCount(1)
                .hasChildren(true)
                .features(workItemsFeaturesEntity())
                .linkId(3_000_000_000L)
                .linkType(GitLabWorkItemsLinkedWorkItemLinkType.RELATES_TO)
                .linkCreatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .linkUpdatedAt(Instant.parse("2026-01-01T00:00:00Z"))
                .build();
    }

    public static GitLabWorkItemsPermissions workItemsPermissions() {
        return GitLabWorkItemsPermissionsBuilder.builder()
                .readWorkItem(true)
                .updateWorkItem(true)
                .deleteWorkItem(true)
                .adminWorkItem(true)
                .updateWorkItemHierarchy(true)
                .setWorkItemMetadata(true)
                .createNote(true)
                .adminWorkItemLink(true)
                .markNoteAsInternal(true)
                .reportSpam(true)
                .moveWorkItem(true)
                .cloneWorkItem(true)
                .summarizeComments(true)
                .build();
    }

    public static GitLabWorkItemsType workItemsType() {
        return GitLabWorkItemsTypeBuilder.builder()
                .id(3_000_000_000L)
                .name("Issue")
                .iconName("work-item-issue")
                .build();
    }
}
