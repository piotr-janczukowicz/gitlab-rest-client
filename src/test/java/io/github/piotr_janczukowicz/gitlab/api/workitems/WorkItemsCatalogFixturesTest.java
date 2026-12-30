package io.github.piotr_janczukowicz.gitlab.api.workitems;

import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class WorkItemsCatalogFixturesTest {

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsCreateWorkItemFeaturesIsCopied() {
        final GitLabGroupWorkItemsCreateWorkItemFeatures fixture =
                WorkItemsCatalogFixtures.groupWorkItemsCreateWorkItemFeatures();

        assertThat(GitLabGroupWorkItemsCreateWorkItemFeaturesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsCreateWorkItemFeaturesAgentPlanIsCopied() {
        final GitLabGroupWorkItemsCreateWorkItemFeaturesAgentPlan fixture =
                WorkItemsCatalogFixtures.groupWorkItemsCreateWorkItemFeaturesAgentPlan();

        assertThat(GitLabGroupWorkItemsCreateWorkItemFeaturesAgentPlanBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsCreateWorkItemFeaturesAssigneesIsCopied() {
        final GitLabGroupWorkItemsCreateWorkItemFeaturesAssignees fixture =
                WorkItemsCatalogFixtures.groupWorkItemsCreateWorkItemFeaturesAssignees();

        assertThat(GitLabGroupWorkItemsCreateWorkItemFeaturesAssigneesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsCreateWorkItemFeaturesColorIsCopied() {
        final GitLabGroupWorkItemsCreateWorkItemFeaturesColor fixture =
                WorkItemsCatalogFixtures.groupWorkItemsCreateWorkItemFeaturesColor();

        assertThat(GitLabGroupWorkItemsCreateWorkItemFeaturesColorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsCreateWorkItemFeaturesCrmContactsIsCopied() {
        final GitLabGroupWorkItemsCreateWorkItemFeaturesCrmContacts fixture =
                WorkItemsCatalogFixtures.groupWorkItemsCreateWorkItemFeaturesCrmContacts();

        assertThat(GitLabGroupWorkItemsCreateWorkItemFeaturesCrmContactsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsCreateWorkItemFeaturesCustomFieldIsCopied() {
        final GitLabGroupWorkItemsCreateWorkItemFeaturesCustomField fixture =
                WorkItemsCatalogFixtures.groupWorkItemsCreateWorkItemFeaturesCustomField();

        assertThat(GitLabGroupWorkItemsCreateWorkItemFeaturesCustomFieldBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsCreateWorkItemFeaturesDescriptionIsCopied() {
        final GitLabGroupWorkItemsCreateWorkItemFeaturesDescription fixture =
                WorkItemsCatalogFixtures.groupWorkItemsCreateWorkItemFeaturesDescription();

        assertThat(GitLabGroupWorkItemsCreateWorkItemFeaturesDescriptionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsCreateWorkItemFeaturesHealthStatusIsCopied() {
        final GitLabGroupWorkItemsCreateWorkItemFeaturesHealthStatus fixture =
                WorkItemsCatalogFixtures.groupWorkItemsCreateWorkItemFeaturesHealthStatus();

        assertThat(GitLabGroupWorkItemsCreateWorkItemFeaturesHealthStatusBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsCreateWorkItemFeaturesHierarchyIsCopied() {
        final GitLabGroupWorkItemsCreateWorkItemFeaturesHierarchy fixture =
                WorkItemsCatalogFixtures.groupWorkItemsCreateWorkItemFeaturesHierarchy();

        assertThat(GitLabGroupWorkItemsCreateWorkItemFeaturesHierarchyBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsCreateWorkItemFeaturesIterationIsCopied() {
        final GitLabGroupWorkItemsCreateWorkItemFeaturesIteration fixture =
                WorkItemsCatalogFixtures.groupWorkItemsCreateWorkItemFeaturesIteration();

        assertThat(GitLabGroupWorkItemsCreateWorkItemFeaturesIterationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsCreateWorkItemFeaturesLabelsIsCopied() {
        final GitLabGroupWorkItemsCreateWorkItemFeaturesLabels fixture =
                WorkItemsCatalogFixtures.groupWorkItemsCreateWorkItemFeaturesLabels();

        assertThat(GitLabGroupWorkItemsCreateWorkItemFeaturesLabelsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsCreateWorkItemFeaturesLinkedItemsIsCopied() {
        final GitLabGroupWorkItemsCreateWorkItemFeaturesLinkedItems fixture =
                WorkItemsCatalogFixtures.groupWorkItemsCreateWorkItemFeaturesLinkedItems();

        assertThat(GitLabGroupWorkItemsCreateWorkItemFeaturesLinkedItemsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsCreateWorkItemFeaturesMilestoneIsCopied() {
        final GitLabGroupWorkItemsCreateWorkItemFeaturesMilestone fixture =
                WorkItemsCatalogFixtures.groupWorkItemsCreateWorkItemFeaturesMilestone();

        assertThat(GitLabGroupWorkItemsCreateWorkItemFeaturesMilestoneBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsCreateWorkItemFeaturesStartAndDueDateIsCopied() {
        final GitLabGroupWorkItemsCreateWorkItemFeaturesStartAndDueDate fixture =
                WorkItemsCatalogFixtures.groupWorkItemsCreateWorkItemFeaturesStartAndDueDate();

        assertThat(GitLabGroupWorkItemsCreateWorkItemFeaturesStartAndDueDateBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsCreateWorkItemFeaturesStatusIsCopied() {
        final GitLabGroupWorkItemsCreateWorkItemFeaturesStatus fixture =
                WorkItemsCatalogFixtures.groupWorkItemsCreateWorkItemFeaturesStatus();

        assertThat(GitLabGroupWorkItemsCreateWorkItemFeaturesStatusBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsCreateWorkItemFeaturesWeightIsCopied() {
        final GitLabGroupWorkItemsCreateWorkItemFeaturesWeight fixture =
                WorkItemsCatalogFixtures.groupWorkItemsCreateWorkItemFeaturesWeight();

        assertThat(GitLabGroupWorkItemsCreateWorkItemFeaturesWeightBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsCreateWorkItemPayloadIsCopied() {
        final GitLabGroupWorkItemsCreateWorkItemPayload fixture =
                WorkItemsCatalogFixtures.groupWorkItemsCreateWorkItemPayload();

        assertThat(GitLabGroupWorkItemsCreateWorkItemPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsCreateWorkItemsDiscussionPayloadIsCopied() {
        final GitLabGroupWorkItemsCreateWorkItemsDiscussionPayload fixture =
                WorkItemsCatalogFixtures.groupWorkItemsCreateWorkItemsDiscussionPayload();

        assertThat(GitLabGroupWorkItemsCreateWorkItemsDiscussionPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsCreateWorkItemsDiscussionsNotePayloadIsCopied() {
        final GitLabGroupWorkItemsCreateWorkItemsDiscussionsNotePayload fixture =
                WorkItemsCatalogFixtures.groupWorkItemsCreateWorkItemsDiscussionsNotePayload();

        assertThat(GitLabGroupWorkItemsCreateWorkItemsDiscussionsNotePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsCreateWorkItemsNotePayloadIsCopied() {
        final GitLabGroupWorkItemsCreateWorkItemsNotePayload fixture =
                WorkItemsCatalogFixtures.groupWorkItemsCreateWorkItemsNotePayload();

        assertThat(GitLabGroupWorkItemsCreateWorkItemsNotePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsGetWorkItemFilterIsCopied() {
        final GitLabGroupWorkItemsGetWorkItemFilter fixture =
                WorkItemsCatalogFixtures.groupWorkItemsGetWorkItemFilter();

        assertThat(GitLabGroupWorkItemsGetWorkItemFilterBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsListWorkItemsAwardEmojiFilterIsCopied() {
        final GitLabGroupWorkItemsListWorkItemsAwardEmojiFilter fixture =
                WorkItemsCatalogFixtures.groupWorkItemsListWorkItemsAwardEmojiFilter();

        assertThat(GitLabGroupWorkItemsListWorkItemsAwardEmojiFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsListWorkItemsChildrenFilterIsCopied() {
        final GitLabGroupWorkItemsListWorkItemsChildrenFilter fixture =
                WorkItemsCatalogFixtures.groupWorkItemsListWorkItemsChildrenFilter();

        assertThat(GitLabGroupWorkItemsListWorkItemsChildrenFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsListWorkItemsClosingMergeRequestsFilterIsCopied() {
        final GitLabGroupWorkItemsListWorkItemsClosingMergeRequestsFilter fixture =
                WorkItemsCatalogFixtures.groupWorkItemsListWorkItemsClosingMergeRequestsFilter();

        assertThat(GitLabGroupWorkItemsListWorkItemsClosingMergeRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsListWorkItemsCurrentUserTodosFilterIsCopied() {
        final GitLabGroupWorkItemsListWorkItemsCurrentUserTodosFilter fixture =
                WorkItemsCatalogFixtures.groupWorkItemsListWorkItemsCurrentUserTodosFilter();

        assertThat(GitLabGroupWorkItemsListWorkItemsCurrentUserTodosFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsListWorkItemsDiscussionsFilterIsCopied() {
        final GitLabGroupWorkItemsListWorkItemsDiscussionsFilter fixture =
                WorkItemsCatalogFixtures.groupWorkItemsListWorkItemsDiscussionsFilter();

        assertThat(GitLabGroupWorkItemsListWorkItemsDiscussionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsListWorkItemsDiscussionsNotesFilterIsCopied() {
        final GitLabGroupWorkItemsListWorkItemsDiscussionsNotesFilter fixture =
                WorkItemsCatalogFixtures.groupWorkItemsListWorkItemsDiscussionsNotesFilter();

        assertThat(GitLabGroupWorkItemsListWorkItemsDiscussionsNotesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsListWorkItemsEmailParticipantsFilterIsCopied() {
        final GitLabGroupWorkItemsListWorkItemsEmailParticipantsFilter fixture =
                WorkItemsCatalogFixtures.groupWorkItemsListWorkItemsEmailParticipantsFilter();

        assertThat(GitLabGroupWorkItemsListWorkItemsEmailParticipantsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsListWorkItemsFeatureFlagsFilterIsCopied() {
        final GitLabGroupWorkItemsListWorkItemsFeatureFlagsFilter fixture =
                WorkItemsCatalogFixtures.groupWorkItemsListWorkItemsFeatureFlagsFilter();

        assertThat(GitLabGroupWorkItemsListWorkItemsFeatureFlagsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsListWorkItemsFilterIsCopied() {
        final GitLabGroupWorkItemsListWorkItemsFilter fixture =
                WorkItemsCatalogFixtures.groupWorkItemsListWorkItemsFilter();

        assertThat(GitLabGroupWorkItemsListWorkItemsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsListWorkItemsLinkedItemsFilterIsCopied() {
        final GitLabGroupWorkItemsListWorkItemsLinkedItemsFilter fixture =
                WorkItemsCatalogFixtures.groupWorkItemsListWorkItemsLinkedItemsFilter();

        assertThat(GitLabGroupWorkItemsListWorkItemsLinkedItemsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsListWorkItemsLinkedResourcesFilterIsCopied() {
        final GitLabGroupWorkItemsListWorkItemsLinkedResourcesFilter fixture =
                WorkItemsCatalogFixtures.groupWorkItemsListWorkItemsLinkedResourcesFilter();

        assertThat(GitLabGroupWorkItemsListWorkItemsLinkedResourcesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsListWorkItemsNotesFilterIsCopied() {
        final GitLabGroupWorkItemsListWorkItemsNotesFilter fixture =
                WorkItemsCatalogFixtures.groupWorkItemsListWorkItemsNotesFilter();

        assertThat(GitLabGroupWorkItemsListWorkItemsNotesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsListWorkItemsRelatedBranchesFilterIsCopied() {
        final GitLabGroupWorkItemsListWorkItemsRelatedBranchesFilter fixture =
                WorkItemsCatalogFixtures.groupWorkItemsListWorkItemsRelatedBranchesFilter();

        assertThat(GitLabGroupWorkItemsListWorkItemsRelatedBranchesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsListWorkItemsRelatedMergeRequestsFilterIsCopied() {
        final GitLabGroupWorkItemsListWorkItemsRelatedMergeRequestsFilter fixture =
                WorkItemsCatalogFixtures.groupWorkItemsListWorkItemsRelatedMergeRequestsFilter();

        assertThat(GitLabGroupWorkItemsListWorkItemsRelatedMergeRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsListWorkItemsResourceLabelEventsFilterIsCopied() {
        final GitLabGroupWorkItemsListWorkItemsResourceLabelEventsFilter fixture =
                WorkItemsCatalogFixtures.groupWorkItemsListWorkItemsResourceLabelEventsFilter();

        assertThat(GitLabGroupWorkItemsListWorkItemsResourceLabelEventsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsUpdateWorkItemFeaturesIsCopied() {
        final GitLabGroupWorkItemsUpdateWorkItemFeatures fixture =
                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeatures();

        assertThat(GitLabGroupWorkItemsUpdateWorkItemFeaturesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsUpdateWorkItemFeaturesAgentPlanIsCopied() {
        final GitLabGroupWorkItemsUpdateWorkItemFeaturesAgentPlan fixture =
                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesAgentPlan();

        assertThat(GitLabGroupWorkItemsUpdateWorkItemFeaturesAgentPlanBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsUpdateWorkItemFeaturesAssigneesIsCopied() {
        final GitLabGroupWorkItemsUpdateWorkItemFeaturesAssignees fixture =
                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesAssignees();

        assertThat(GitLabGroupWorkItemsUpdateWorkItemFeaturesAssigneesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsUpdateWorkItemFeaturesAwardEmojiIsCopied() {
        final GitLabGroupWorkItemsUpdateWorkItemFeaturesAwardEmoji fixture =
                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesAwardEmoji();

        assertThat(GitLabGroupWorkItemsUpdateWorkItemFeaturesAwardEmojiBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsUpdateWorkItemFeaturesColorIsCopied() {
        final GitLabGroupWorkItemsUpdateWorkItemFeaturesColor fixture =
                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesColor();

        assertThat(GitLabGroupWorkItemsUpdateWorkItemFeaturesColorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsUpdateWorkItemFeaturesCrmContactsIsCopied() {
        final GitLabGroupWorkItemsUpdateWorkItemFeaturesCrmContacts fixture =
                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCrmContacts();

        assertThat(GitLabGroupWorkItemsUpdateWorkItemFeaturesCrmContactsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsUpdateWorkItemFeaturesCurrentUserTodosIsCopied() {
        final GitLabGroupWorkItemsUpdateWorkItemFeaturesCurrentUserTodos fixture =
                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCurrentUserTodos();

        assertThat(GitLabGroupWorkItemsUpdateWorkItemFeaturesCurrentUserTodosBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsUpdateWorkItemFeaturesCustomFieldIsCopied() {
        final GitLabGroupWorkItemsUpdateWorkItemFeaturesCustomField fixture =
                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesCustomField();

        assertThat(GitLabGroupWorkItemsUpdateWorkItemFeaturesCustomFieldBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsUpdateWorkItemFeaturesDescriptionIsCopied() {
        final GitLabGroupWorkItemsUpdateWorkItemFeaturesDescription fixture =
                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesDescription();

        assertThat(GitLabGroupWorkItemsUpdateWorkItemFeaturesDescriptionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsUpdateWorkItemFeaturesHealthStatusIsCopied() {
        final GitLabGroupWorkItemsUpdateWorkItemFeaturesHealthStatus fixture =
                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesHealthStatus();

        assertThat(GitLabGroupWorkItemsUpdateWorkItemFeaturesHealthStatusBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsUpdateWorkItemFeaturesHierarchyIsCopied() {
        final GitLabGroupWorkItemsUpdateWorkItemFeaturesHierarchy fixture =
                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesHierarchy();

        assertThat(GitLabGroupWorkItemsUpdateWorkItemFeaturesHierarchyBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsUpdateWorkItemFeaturesIterationIsCopied() {
        final GitLabGroupWorkItemsUpdateWorkItemFeaturesIteration fixture =
                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesIteration();

        assertThat(GitLabGroupWorkItemsUpdateWorkItemFeaturesIterationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsUpdateWorkItemFeaturesLabelsIsCopied() {
        final GitLabGroupWorkItemsUpdateWorkItemFeaturesLabels fixture =
                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesLabels();

        assertThat(GitLabGroupWorkItemsUpdateWorkItemFeaturesLabelsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsUpdateWorkItemFeaturesMilestoneIsCopied() {
        final GitLabGroupWorkItemsUpdateWorkItemFeaturesMilestone fixture =
                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesMilestone();

        assertThat(GitLabGroupWorkItemsUpdateWorkItemFeaturesMilestoneBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsUpdateWorkItemFeaturesNotesIsCopied() {
        final GitLabGroupWorkItemsUpdateWorkItemFeaturesNotes fixture =
                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesNotes();

        assertThat(GitLabGroupWorkItemsUpdateWorkItemFeaturesNotesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsUpdateWorkItemFeaturesNotificationsIsCopied() {
        final GitLabGroupWorkItemsUpdateWorkItemFeaturesNotifications fixture =
                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesNotifications();

        assertThat(GitLabGroupWorkItemsUpdateWorkItemFeaturesNotificationsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsUpdateWorkItemFeaturesProgressIsCopied() {
        final GitLabGroupWorkItemsUpdateWorkItemFeaturesProgress fixture =
                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesProgress();

        assertThat(GitLabGroupWorkItemsUpdateWorkItemFeaturesProgressBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsUpdateWorkItemFeaturesStartAndDueDateIsCopied() {
        final GitLabGroupWorkItemsUpdateWorkItemFeaturesStartAndDueDate fixture =
                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesStartAndDueDate();

        assertThat(GitLabGroupWorkItemsUpdateWorkItemFeaturesStartAndDueDateBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsUpdateWorkItemFeaturesStatusIsCopied() {
        final GitLabGroupWorkItemsUpdateWorkItemFeaturesStatus fixture =
                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesStatus();

        assertThat(GitLabGroupWorkItemsUpdateWorkItemFeaturesStatusBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsUpdateWorkItemFeaturesTimeTrackingIsCopied() {
        final GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTracking fixture =
                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesTimeTracking();

        assertThat(GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTrackingBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelogIsCopied() {
        final GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelog fixture =
                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelog();

        assertThat(GitLabGroupWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelogBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsUpdateWorkItemFeaturesVerificationStatusIsCopied() {
        final GitLabGroupWorkItemsUpdateWorkItemFeaturesVerificationStatus fixture =
                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesVerificationStatus();

        assertThat(GitLabGroupWorkItemsUpdateWorkItemFeaturesVerificationStatusBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsUpdateWorkItemFeaturesWeightIsCopied() {
        final GitLabGroupWorkItemsUpdateWorkItemFeaturesWeight fixture =
                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemFeaturesWeight();

        assertThat(GitLabGroupWorkItemsUpdateWorkItemFeaturesWeightBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsUpdateWorkItemPayloadIsCopied() {
        final GitLabGroupWorkItemsUpdateWorkItemPayload fixture =
                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemPayload();

        assertThat(GitLabGroupWorkItemsUpdateWorkItemPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsUpdateWorkItemsChildrenPayloadIsCopied() {
        final GitLabGroupWorkItemsUpdateWorkItemsChildrenPayload fixture =
                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemsChildrenPayload();

        assertThat(GitLabGroupWorkItemsUpdateWorkItemsChildrenPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsUpdateWorkItemsDiscussionPayloadIsCopied() {
        final GitLabGroupWorkItemsUpdateWorkItemsDiscussionPayload fixture =
                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemsDiscussionPayload();

        assertThat(GitLabGroupWorkItemsUpdateWorkItemsDiscussionPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsUpdateWorkItemsDiscussionsNotePayloadIsCopied() {
        final GitLabGroupWorkItemsUpdateWorkItemsDiscussionsNotePayload fixture =
                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemsDiscussionsNotePayload();

        assertThat(GitLabGroupWorkItemsUpdateWorkItemsDiscussionsNotePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenGroupWorkItemsUpdateWorkItemsNotePayloadIsCopied() {
        final GitLabGroupWorkItemsUpdateWorkItemsNotePayload fixture =
                WorkItemsCatalogFixtures.groupWorkItemsUpdateWorkItemsNotePayload();

        assertThat(GitLabGroupWorkItemsUpdateWorkItemsNotePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsCreateNamespacesWorkItemFeaturesIsCopied() {
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeatures fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemFeatures();

        assertThat(GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsCreateNamespacesWorkItemFeaturesAgentPlanIsCopied() {
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAgentPlan fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemFeaturesAgentPlan();

        assertThat(GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAgentPlanBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsCreateNamespacesWorkItemFeaturesAssigneesIsCopied() {
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAssignees fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemFeaturesAssignees();

        assertThat(GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesAssigneesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsCreateNamespacesWorkItemFeaturesColorIsCopied() {
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesColor fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemFeaturesColor();

        assertThat(GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesColorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsCreateNamespacesWorkItemFeaturesCrmContactsIsCopied() {
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCrmContacts fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemFeaturesCrmContacts();

        assertThat(GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCrmContactsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsCreateNamespacesWorkItemFeaturesCustomFieldIsCopied() {
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCustomField fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemFeaturesCustomField();

        assertThat(GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesCustomFieldBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsCreateNamespacesWorkItemFeaturesDescriptionIsCopied() {
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesDescription fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemFeaturesDescription();

        assertThat(GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesDescriptionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsCreateNamespacesWorkItemFeaturesHealthStatusIsCopied() {
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHealthStatus fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemFeaturesHealthStatus();

        assertThat(GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHealthStatusBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsCreateNamespacesWorkItemFeaturesHierarchyIsCopied() {
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHierarchy fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemFeaturesHierarchy();

        assertThat(GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesHierarchyBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsCreateNamespacesWorkItemFeaturesIterationIsCopied() {
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesIteration fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemFeaturesIteration();

        assertThat(GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesIterationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsCreateNamespacesWorkItemFeaturesLabelsIsCopied() {
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLabels fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemFeaturesLabels();

        assertThat(GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLabelsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItemsIsCopied() {
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItems fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItems();

        assertThat(GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesLinkedItemsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsCreateNamespacesWorkItemFeaturesMilestoneIsCopied() {
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesMilestone fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemFeaturesMilestone();

        assertThat(GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesMilestoneBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsCreateNamespacesWorkItemFeaturesStartAndDueDateIsCopied() {
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStartAndDueDate fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemFeaturesStartAndDueDate();

        assertThat(GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStartAndDueDateBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsCreateNamespacesWorkItemFeaturesStatusIsCopied() {
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStatus fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemFeaturesStatus();

        assertThat(GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesStatusBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsCreateNamespacesWorkItemFeaturesWeightIsCopied() {
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesWeight fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemFeaturesWeight();

        assertThat(GitLabInstanceWorkItemsCreateNamespacesWorkItemFeaturesWeightBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsCreateNamespacesWorkItemPayloadIsCopied() {
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemPayload fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemPayload();

        assertThat(GitLabInstanceWorkItemsCreateNamespacesWorkItemPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsCreateNamespacesWorkItemsDiscussionPayloadIsCopied() {
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionPayload fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemsDiscussionPayload();

        assertThat(GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsCreateNamespacesWorkItemsDiscussionsNotePayloadIsCopied() {
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionsNotePayload fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemsDiscussionsNotePayload();

        assertThat(GitLabInstanceWorkItemsCreateNamespacesWorkItemsDiscussionsNotePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsCreateNamespacesWorkItemsNotePayloadIsCopied() {
        final GitLabInstanceWorkItemsCreateNamespacesWorkItemsNotePayload fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsCreateNamespacesWorkItemsNotePayload();

        assertThat(GitLabInstanceWorkItemsCreateNamespacesWorkItemsNotePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsGetNamespacesWorkItemFilterIsCopied() {
        final GitLabInstanceWorkItemsGetNamespacesWorkItemFilter fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsGetNamespacesWorkItemFilter();

        assertThat(GitLabInstanceWorkItemsGetNamespacesWorkItemFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsListNamespacesWorkItemsAwardEmojiFilterIsCopied() {
        final GitLabInstanceWorkItemsListNamespacesWorkItemsAwardEmojiFilter fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsAwardEmojiFilter();

        assertThat(GitLabInstanceWorkItemsListNamespacesWorkItemsAwardEmojiFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsListNamespacesWorkItemsChildrenFilterIsCopied() {
        final GitLabInstanceWorkItemsListNamespacesWorkItemsChildrenFilter fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsChildrenFilter();

        assertThat(GitLabInstanceWorkItemsListNamespacesWorkItemsChildrenFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenInstanceWorkItemsListNamespacesWorkItemsClosingMergeRequestsFilterIsCopied() {
        final GitLabInstanceWorkItemsListNamespacesWorkItemsClosingMergeRequestsFilter fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsClosingMergeRequestsFilter();

        assertThat(GitLabInstanceWorkItemsListNamespacesWorkItemsClosingMergeRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsListNamespacesWorkItemsCurrentUserTodosFilterIsCopied() {
        final GitLabInstanceWorkItemsListNamespacesWorkItemsCurrentUserTodosFilter fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsCurrentUserTodosFilter();

        assertThat(GitLabInstanceWorkItemsListNamespacesWorkItemsCurrentUserTodosFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsListNamespacesWorkItemsDiscussionsFilterIsCopied() {
        final GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsFilter fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsDiscussionsFilter();

        assertThat(GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsListNamespacesWorkItemsDiscussionsNotesFilterIsCopied() {
        final GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsNotesFilter fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsDiscussionsNotesFilter();

        assertThat(GitLabInstanceWorkItemsListNamespacesWorkItemsDiscussionsNotesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilterIsCopied() {
        final GitLabInstanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilter fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilter();

        assertThat(GitLabInstanceWorkItemsListNamespacesWorkItemsEmailParticipantsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsListNamespacesWorkItemsFeatureFlagsFilterIsCopied() {
        final GitLabInstanceWorkItemsListNamespacesWorkItemsFeatureFlagsFilter fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsFeatureFlagsFilter();

        assertThat(GitLabInstanceWorkItemsListNamespacesWorkItemsFeatureFlagsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsListNamespacesWorkItemsFilterIsCopied() {
        final GitLabInstanceWorkItemsListNamespacesWorkItemsFilter fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsFilter();

        assertThat(GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsListNamespacesWorkItemsLinkedItemsFilterIsCopied() {
        final GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsFilter fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsLinkedItemsFilter();

        assertThat(GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedItemsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsListNamespacesWorkItemsLinkedResourcesFilterIsCopied() {
        final GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedResourcesFilter fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsLinkedResourcesFilter();

        assertThat(GitLabInstanceWorkItemsListNamespacesWorkItemsLinkedResourcesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsListNamespacesWorkItemsNotesFilterIsCopied() {
        final GitLabInstanceWorkItemsListNamespacesWorkItemsNotesFilter fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsNotesFilter();

        assertThat(GitLabInstanceWorkItemsListNamespacesWorkItemsNotesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsListNamespacesWorkItemsRelatedBranchesFilterIsCopied() {
        final GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedBranchesFilter fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsRelatedBranchesFilter();

        assertThat(GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedBranchesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenInstanceWorkItemsListNamespacesWorkItemsRelatedMergeRequestsFilterIsCopied() {
        final GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedMergeRequestsFilter fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsRelatedMergeRequestsFilter();

        assertThat(GitLabInstanceWorkItemsListNamespacesWorkItemsRelatedMergeRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsListNamespacesWorkItemsResourceLabelEventsFilterIsCopied() {
        final GitLabInstanceWorkItemsListNamespacesWorkItemsResourceLabelEventsFilter fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsListNamespacesWorkItemsResourceLabelEventsFilter();

        assertThat(GitLabInstanceWorkItemsListNamespacesWorkItemsResourceLabelEventsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsUpdateNamespacesWorkItemFeaturesIsCopied() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeatures fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeatures();

        assertThat(GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAgentPlanIsCopied() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAgentPlan fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesAgentPlan();

        assertThat(GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAgentPlanBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAssigneesIsCopied() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAssignees fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesAssignees();

        assertThat(GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAssigneesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmojiIsCopied() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmoji fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmoji();

        assertThat(GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesAwardEmojiBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsUpdateNamespacesWorkItemFeaturesColorIsCopied() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesColor fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesColor();

        assertThat(GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesColorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContactsIsCopied() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContacts fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContacts();

        assertThat(GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCrmContactsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCurrentUserTodosIsCopied() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCurrentUserTodos fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCurrentUserTodos();

        assertThat(GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCurrentUserTodosBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomFieldIsCopied() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomField();

        assertThat(GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesCustomFieldBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsUpdateNamespacesWorkItemFeaturesDescriptionIsCopied() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesDescription fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesDescription();

        assertThat(GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesDescriptionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHealthStatusIsCopied() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHealthStatus fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesHealthStatus();

        assertThat(GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHealthStatusBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHierarchyIsCopied() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHierarchy fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesHierarchy();

        assertThat(GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesHierarchyBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsUpdateNamespacesWorkItemFeaturesIterationIsCopied() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesIteration fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesIteration();

        assertThat(GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesIterationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsUpdateNamespacesWorkItemFeaturesLabelsIsCopied() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesLabels fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesLabels();

        assertThat(GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesLabelsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsUpdateNamespacesWorkItemFeaturesMilestoneIsCopied() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesMilestone fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesMilestone();

        assertThat(GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesMilestoneBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotesIsCopied() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotes fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesNotes();

        assertThat(GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotificationsIsCopied() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotifications fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesNotifications();

        assertThat(GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesNotificationsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsUpdateNamespacesWorkItemFeaturesProgressIsCopied() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesProgress fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesProgress();

        assertThat(GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesProgressBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStartAndDueDateIsCopied() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStartAndDueDate fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesStartAndDueDate();

        assertThat(GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStartAndDueDateBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStatusIsCopied() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStatus fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesStatus();

        assertThat(GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesStatusBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTrackingIsCopied() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTracking fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTracking();

        assertThat(GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTrackingBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTrackingTimelogIsCopied() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTrackingTimelog fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTrackingTimelog();

        assertThat(GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesTimeTrackingTimelogBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void
            builder_shouldEqualTheFixture_whenInstanceWorkItemsUpdateNamespacesWorkItemFeaturesVerificationStatusIsCopied() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesVerificationStatus fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesVerificationStatus();

        assertThat(GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesVerificationStatusBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsUpdateNamespacesWorkItemFeaturesWeightIsCopied() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesWeight fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemFeaturesWeight();

        assertThat(GitLabInstanceWorkItemsUpdateNamespacesWorkItemFeaturesWeightBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsUpdateNamespacesWorkItemPayloadIsCopied() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayload fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemPayload();

        assertThat(GitLabInstanceWorkItemsUpdateNamespacesWorkItemPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsUpdateNamespacesWorkItemsChildrenPayloadIsCopied() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemsChildrenPayload fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemsChildrenPayload();

        assertThat(GitLabInstanceWorkItemsUpdateNamespacesWorkItemsChildrenPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionPayloadIsCopied() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionPayload fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemsDiscussionPayload();

        assertThat(GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionsNotePayloadIsCopied() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionsNotePayload fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemsDiscussionsNotePayload();

        assertThat(GitLabInstanceWorkItemsUpdateNamespacesWorkItemsDiscussionsNotePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenInstanceWorkItemsUpdateNamespacesWorkItemsNotePayloadIsCopied() {
        final GitLabInstanceWorkItemsUpdateNamespacesWorkItemsNotePayload fixture =
                WorkItemsCatalogFixtures.instanceWorkItemsUpdateNamespacesWorkItemsNotePayload();

        assertThat(GitLabInstanceWorkItemsUpdateNamespacesWorkItemsNotePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsCreateWorkItemFeaturesIsCopied() {
        final GitLabProjectWorkItemsCreateWorkItemFeatures fixture =
                WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemFeatures();

        assertThat(GitLabProjectWorkItemsCreateWorkItemFeaturesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsCreateWorkItemFeaturesAgentPlanIsCopied() {
        final GitLabProjectWorkItemsCreateWorkItemFeaturesAgentPlan fixture =
                WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemFeaturesAgentPlan();

        assertThat(GitLabProjectWorkItemsCreateWorkItemFeaturesAgentPlanBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsCreateWorkItemFeaturesAssigneesIsCopied() {
        final GitLabProjectWorkItemsCreateWorkItemFeaturesAssignees fixture =
                WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemFeaturesAssignees();

        assertThat(GitLabProjectWorkItemsCreateWorkItemFeaturesAssigneesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsCreateWorkItemFeaturesColorIsCopied() {
        final GitLabProjectWorkItemsCreateWorkItemFeaturesColor fixture =
                WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemFeaturesColor();

        assertThat(GitLabProjectWorkItemsCreateWorkItemFeaturesColorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsCreateWorkItemFeaturesCrmContactsIsCopied() {
        final GitLabProjectWorkItemsCreateWorkItemFeaturesCrmContacts fixture =
                WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemFeaturesCrmContacts();

        assertThat(GitLabProjectWorkItemsCreateWorkItemFeaturesCrmContactsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsCreateWorkItemFeaturesCustomFieldIsCopied() {
        final GitLabProjectWorkItemsCreateWorkItemFeaturesCustomField fixture =
                WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemFeaturesCustomField();

        assertThat(GitLabProjectWorkItemsCreateWorkItemFeaturesCustomFieldBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsCreateWorkItemFeaturesDescriptionIsCopied() {
        final GitLabProjectWorkItemsCreateWorkItemFeaturesDescription fixture =
                WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemFeaturesDescription();

        assertThat(GitLabProjectWorkItemsCreateWorkItemFeaturesDescriptionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsCreateWorkItemFeaturesHealthStatusIsCopied() {
        final GitLabProjectWorkItemsCreateWorkItemFeaturesHealthStatus fixture =
                WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemFeaturesHealthStatus();

        assertThat(GitLabProjectWorkItemsCreateWorkItemFeaturesHealthStatusBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsCreateWorkItemFeaturesHierarchyIsCopied() {
        final GitLabProjectWorkItemsCreateWorkItemFeaturesHierarchy fixture =
                WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemFeaturesHierarchy();

        assertThat(GitLabProjectWorkItemsCreateWorkItemFeaturesHierarchyBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsCreateWorkItemFeaturesIterationIsCopied() {
        final GitLabProjectWorkItemsCreateWorkItemFeaturesIteration fixture =
                WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemFeaturesIteration();

        assertThat(GitLabProjectWorkItemsCreateWorkItemFeaturesIterationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsCreateWorkItemFeaturesLabelsIsCopied() {
        final GitLabProjectWorkItemsCreateWorkItemFeaturesLabels fixture =
                WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemFeaturesLabels();

        assertThat(GitLabProjectWorkItemsCreateWorkItemFeaturesLabelsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsCreateWorkItemFeaturesLinkedItemsIsCopied() {
        final GitLabProjectWorkItemsCreateWorkItemFeaturesLinkedItems fixture =
                WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemFeaturesLinkedItems();

        assertThat(GitLabProjectWorkItemsCreateWorkItemFeaturesLinkedItemsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsCreateWorkItemFeaturesMilestoneIsCopied() {
        final GitLabProjectWorkItemsCreateWorkItemFeaturesMilestone fixture =
                WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemFeaturesMilestone();

        assertThat(GitLabProjectWorkItemsCreateWorkItemFeaturesMilestoneBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsCreateWorkItemFeaturesStartAndDueDateIsCopied() {
        final GitLabProjectWorkItemsCreateWorkItemFeaturesStartAndDueDate fixture =
                WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemFeaturesStartAndDueDate();

        assertThat(GitLabProjectWorkItemsCreateWorkItemFeaturesStartAndDueDateBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsCreateWorkItemFeaturesStatusIsCopied() {
        final GitLabProjectWorkItemsCreateWorkItemFeaturesStatus fixture =
                WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemFeaturesStatus();

        assertThat(GitLabProjectWorkItemsCreateWorkItemFeaturesStatusBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsCreateWorkItemFeaturesWeightIsCopied() {
        final GitLabProjectWorkItemsCreateWorkItemFeaturesWeight fixture =
                WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemFeaturesWeight();

        assertThat(GitLabProjectWorkItemsCreateWorkItemFeaturesWeightBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsCreateWorkItemPayloadIsCopied() {
        final GitLabProjectWorkItemsCreateWorkItemPayload fixture =
                WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemPayload();

        assertThat(GitLabProjectWorkItemsCreateWorkItemPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsCreateWorkItemsDiscussionPayloadIsCopied() {
        final GitLabProjectWorkItemsCreateWorkItemsDiscussionPayload fixture =
                WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemsDiscussionPayload();

        assertThat(GitLabProjectWorkItemsCreateWorkItemsDiscussionPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsCreateWorkItemsDiscussionsNotePayloadIsCopied() {
        final GitLabProjectWorkItemsCreateWorkItemsDiscussionsNotePayload fixture =
                WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemsDiscussionsNotePayload();

        assertThat(GitLabProjectWorkItemsCreateWorkItemsDiscussionsNotePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsCreateWorkItemsNotePayloadIsCopied() {
        final GitLabProjectWorkItemsCreateWorkItemsNotePayload fixture =
                WorkItemsCatalogFixtures.projectWorkItemsCreateWorkItemsNotePayload();

        assertThat(GitLabProjectWorkItemsCreateWorkItemsNotePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsGetWorkItemFilterIsCopied() {
        final GitLabProjectWorkItemsGetWorkItemFilter fixture =
                WorkItemsCatalogFixtures.projectWorkItemsGetWorkItemFilter();

        assertThat(GitLabProjectWorkItemsGetWorkItemFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsListWorkItemsAwardEmojiFilterIsCopied() {
        final GitLabProjectWorkItemsListWorkItemsAwardEmojiFilter fixture =
                WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsAwardEmojiFilter();

        assertThat(GitLabProjectWorkItemsListWorkItemsAwardEmojiFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsListWorkItemsChildrenFilterIsCopied() {
        final GitLabProjectWorkItemsListWorkItemsChildrenFilter fixture =
                WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsChildrenFilter();

        assertThat(GitLabProjectWorkItemsListWorkItemsChildrenFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsListWorkItemsClosingMergeRequestsFilterIsCopied() {
        final GitLabProjectWorkItemsListWorkItemsClosingMergeRequestsFilter fixture =
                WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsClosingMergeRequestsFilter();

        assertThat(GitLabProjectWorkItemsListWorkItemsClosingMergeRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsListWorkItemsCurrentUserTodosFilterIsCopied() {
        final GitLabProjectWorkItemsListWorkItemsCurrentUserTodosFilter fixture =
                WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsCurrentUserTodosFilter();

        assertThat(GitLabProjectWorkItemsListWorkItemsCurrentUserTodosFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsListWorkItemsDiscussionsFilterIsCopied() {
        final GitLabProjectWorkItemsListWorkItemsDiscussionsFilter fixture =
                WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsDiscussionsFilter();

        assertThat(GitLabProjectWorkItemsListWorkItemsDiscussionsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsListWorkItemsDiscussionsNotesFilterIsCopied() {
        final GitLabProjectWorkItemsListWorkItemsDiscussionsNotesFilter fixture =
                WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsDiscussionsNotesFilter();

        assertThat(GitLabProjectWorkItemsListWorkItemsDiscussionsNotesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsListWorkItemsEmailParticipantsFilterIsCopied() {
        final GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilter fixture =
                WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsEmailParticipantsFilter();

        assertThat(GitLabProjectWorkItemsListWorkItemsEmailParticipantsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsListWorkItemsFeatureFlagsFilterIsCopied() {
        final GitLabProjectWorkItemsListWorkItemsFeatureFlagsFilter fixture =
                WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsFeatureFlagsFilter();

        assertThat(GitLabProjectWorkItemsListWorkItemsFeatureFlagsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsListWorkItemsFilterIsCopied() {
        final GitLabProjectWorkItemsListWorkItemsFilter fixture =
                WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsFilter();

        assertThat(GitLabProjectWorkItemsListWorkItemsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsListWorkItemsLinkedItemsFilterIsCopied() {
        final GitLabProjectWorkItemsListWorkItemsLinkedItemsFilter fixture =
                WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsLinkedItemsFilter();

        assertThat(GitLabProjectWorkItemsListWorkItemsLinkedItemsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsListWorkItemsLinkedResourcesFilterIsCopied() {
        final GitLabProjectWorkItemsListWorkItemsLinkedResourcesFilter fixture =
                WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsLinkedResourcesFilter();

        assertThat(GitLabProjectWorkItemsListWorkItemsLinkedResourcesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsListWorkItemsNotesFilterIsCopied() {
        final GitLabProjectWorkItemsListWorkItemsNotesFilter fixture =
                WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsNotesFilter();

        assertThat(GitLabProjectWorkItemsListWorkItemsNotesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsListWorkItemsRelatedBranchesFilterIsCopied() {
        final GitLabProjectWorkItemsListWorkItemsRelatedBranchesFilter fixture =
                WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsRelatedBranchesFilter();

        assertThat(GitLabProjectWorkItemsListWorkItemsRelatedBranchesFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsListWorkItemsRelatedMergeRequestsFilterIsCopied() {
        final GitLabProjectWorkItemsListWorkItemsRelatedMergeRequestsFilter fixture =
                WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsRelatedMergeRequestsFilter();

        assertThat(GitLabProjectWorkItemsListWorkItemsRelatedMergeRequestsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsListWorkItemsResourceLabelEventsFilterIsCopied() {
        final GitLabProjectWorkItemsListWorkItemsResourceLabelEventsFilter fixture =
                WorkItemsCatalogFixtures.projectWorkItemsListWorkItemsResourceLabelEventsFilter();

        assertThat(GitLabProjectWorkItemsListWorkItemsResourceLabelEventsFilterBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsUpdateWorkItemFeaturesIsCopied() {
        final GitLabProjectWorkItemsUpdateWorkItemFeatures fixture =
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeatures();

        assertThat(GitLabProjectWorkItemsUpdateWorkItemFeaturesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsUpdateWorkItemFeaturesAgentPlanIsCopied() {
        final GitLabProjectWorkItemsUpdateWorkItemFeaturesAgentPlan fixture =
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesAgentPlan();

        assertThat(GitLabProjectWorkItemsUpdateWorkItemFeaturesAgentPlanBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsUpdateWorkItemFeaturesAssigneesIsCopied() {
        final GitLabProjectWorkItemsUpdateWorkItemFeaturesAssignees fixture =
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesAssignees();

        assertThat(GitLabProjectWorkItemsUpdateWorkItemFeaturesAssigneesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsUpdateWorkItemFeaturesAwardEmojiIsCopied() {
        final GitLabProjectWorkItemsUpdateWorkItemFeaturesAwardEmoji fixture =
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesAwardEmoji();

        assertThat(GitLabProjectWorkItemsUpdateWorkItemFeaturesAwardEmojiBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsUpdateWorkItemFeaturesColorIsCopied() {
        final GitLabProjectWorkItemsUpdateWorkItemFeaturesColor fixture =
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesColor();

        assertThat(GitLabProjectWorkItemsUpdateWorkItemFeaturesColorBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsUpdateWorkItemFeaturesCrmContactsIsCopied() {
        final GitLabProjectWorkItemsUpdateWorkItemFeaturesCrmContacts fixture =
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCrmContacts();

        assertThat(GitLabProjectWorkItemsUpdateWorkItemFeaturesCrmContactsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsUpdateWorkItemFeaturesCurrentUserTodosIsCopied() {
        final GitLabProjectWorkItemsUpdateWorkItemFeaturesCurrentUserTodos fixture =
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCurrentUserTodos();

        assertThat(GitLabProjectWorkItemsUpdateWorkItemFeaturesCurrentUserTodosBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsUpdateWorkItemFeaturesCustomFieldIsCopied() {
        final GitLabProjectWorkItemsUpdateWorkItemFeaturesCustomField fixture =
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesCustomField();

        assertThat(GitLabProjectWorkItemsUpdateWorkItemFeaturesCustomFieldBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsUpdateWorkItemFeaturesDescriptionIsCopied() {
        final GitLabProjectWorkItemsUpdateWorkItemFeaturesDescription fixture =
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesDescription();

        assertThat(GitLabProjectWorkItemsUpdateWorkItemFeaturesDescriptionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsUpdateWorkItemFeaturesHealthStatusIsCopied() {
        final GitLabProjectWorkItemsUpdateWorkItemFeaturesHealthStatus fixture =
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesHealthStatus();

        assertThat(GitLabProjectWorkItemsUpdateWorkItemFeaturesHealthStatusBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsUpdateWorkItemFeaturesHierarchyIsCopied() {
        final GitLabProjectWorkItemsUpdateWorkItemFeaturesHierarchy fixture =
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesHierarchy();

        assertThat(GitLabProjectWorkItemsUpdateWorkItemFeaturesHierarchyBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsUpdateWorkItemFeaturesIterationIsCopied() {
        final GitLabProjectWorkItemsUpdateWorkItemFeaturesIteration fixture =
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesIteration();

        assertThat(GitLabProjectWorkItemsUpdateWorkItemFeaturesIterationBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsUpdateWorkItemFeaturesLabelsIsCopied() {
        final GitLabProjectWorkItemsUpdateWorkItemFeaturesLabels fixture =
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesLabels();

        assertThat(GitLabProjectWorkItemsUpdateWorkItemFeaturesLabelsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsUpdateWorkItemFeaturesMilestoneIsCopied() {
        final GitLabProjectWorkItemsUpdateWorkItemFeaturesMilestone fixture =
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesMilestone();

        assertThat(GitLabProjectWorkItemsUpdateWorkItemFeaturesMilestoneBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsUpdateWorkItemFeaturesNotesIsCopied() {
        final GitLabProjectWorkItemsUpdateWorkItemFeaturesNotes fixture =
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesNotes();

        assertThat(GitLabProjectWorkItemsUpdateWorkItemFeaturesNotesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsUpdateWorkItemFeaturesNotificationsIsCopied() {
        final GitLabProjectWorkItemsUpdateWorkItemFeaturesNotifications fixture =
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesNotifications();

        assertThat(GitLabProjectWorkItemsUpdateWorkItemFeaturesNotificationsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsUpdateWorkItemFeaturesProgressIsCopied() {
        final GitLabProjectWorkItemsUpdateWorkItemFeaturesProgress fixture =
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesProgress();

        assertThat(GitLabProjectWorkItemsUpdateWorkItemFeaturesProgressBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsUpdateWorkItemFeaturesStartAndDueDateIsCopied() {
        final GitLabProjectWorkItemsUpdateWorkItemFeaturesStartAndDueDate fixture =
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesStartAndDueDate();

        assertThat(GitLabProjectWorkItemsUpdateWorkItemFeaturesStartAndDueDateBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsUpdateWorkItemFeaturesStatusIsCopied() {
        final GitLabProjectWorkItemsUpdateWorkItemFeaturesStatus fixture =
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesStatus();

        assertThat(GitLabProjectWorkItemsUpdateWorkItemFeaturesStatusBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsUpdateWorkItemFeaturesTimeTrackingIsCopied() {
        final GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTracking fixture =
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesTimeTracking();

        assertThat(GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTrackingBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelogIsCopied() {
        final GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelog fixture =
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelog();

        assertThat(GitLabProjectWorkItemsUpdateWorkItemFeaturesTimeTrackingTimelogBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsUpdateWorkItemFeaturesVerificationStatusIsCopied() {
        final GitLabProjectWorkItemsUpdateWorkItemFeaturesVerificationStatus fixture =
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesVerificationStatus();

        assertThat(GitLabProjectWorkItemsUpdateWorkItemFeaturesVerificationStatusBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsUpdateWorkItemFeaturesWeightIsCopied() {
        final GitLabProjectWorkItemsUpdateWorkItemFeaturesWeight fixture =
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemFeaturesWeight();

        assertThat(GitLabProjectWorkItemsUpdateWorkItemFeaturesWeightBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsUpdateWorkItemPayloadIsCopied() {
        final GitLabProjectWorkItemsUpdateWorkItemPayload fixture =
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemPayload();

        assertThat(GitLabProjectWorkItemsUpdateWorkItemPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsUpdateWorkItemsChildrenPayloadIsCopied() {
        final GitLabProjectWorkItemsUpdateWorkItemsChildrenPayload fixture =
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemsChildrenPayload();

        assertThat(GitLabProjectWorkItemsUpdateWorkItemsChildrenPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsUpdateWorkItemsDiscussionPayloadIsCopied() {
        final GitLabProjectWorkItemsUpdateWorkItemsDiscussionPayload fixture =
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemsDiscussionPayload();

        assertThat(GitLabProjectWorkItemsUpdateWorkItemsDiscussionPayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsUpdateWorkItemsDiscussionsNotePayloadIsCopied() {
        final GitLabProjectWorkItemsUpdateWorkItemsDiscussionsNotePayload fixture =
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemsDiscussionsNotePayload();

        assertThat(GitLabProjectWorkItemsUpdateWorkItemsDiscussionsNotePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenProjectWorkItemsUpdateWorkItemsNotePayloadIsCopied() {
        final GitLabProjectWorkItemsUpdateWorkItemsNotePayload fixture =
                WorkItemsCatalogFixtures.projectWorkItemsUpdateWorkItemsNotePayload();

        assertThat(GitLabProjectWorkItemsUpdateWorkItemsNotePayloadBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemBasicIsCopied() {
        final GitLabWorkItemBasic fixture = WorkItemsCatalogFixtures.workItemBasic();

        assertThat(GitLabWorkItemBasicBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsAuthorIsCopied() {
        final GitLabWorkItemsAuthor fixture = WorkItemsCatalogFixtures.workItemsAuthor();

        assertThat(GitLabWorkItemsAuthorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsEmailParticipantIsCopied() {
        final GitLabWorkItemsEmailParticipant fixture = WorkItemsCatalogFixtures.workItemsEmailParticipant();

        assertThat(GitLabWorkItemsEmailParticipantBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesAgentPlanIsCopied() {
        final GitLabWorkItemsFeaturesAgentPlan fixture = WorkItemsCatalogFixtures.workItemsFeaturesAgentPlan();

        assertThat(GitLabWorkItemsFeaturesAgentPlanBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesAgentPresenceIsCopied() {
        final GitLabWorkItemsFeaturesAgentPresence fixture = WorkItemsCatalogFixtures.workItemsFeaturesAgentPresence();

        assertThat(GitLabWorkItemsFeaturesAgentPresenceBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesAgentPresenceUserPermissionsIsCopied() {
        final GitLabWorkItemsFeaturesAgentPresenceUserPermissions fixture =
                WorkItemsCatalogFixtures.workItemsFeaturesAgentPresenceUserPermissions();

        assertThat(GitLabWorkItemsFeaturesAgentPresenceUserPermissionsBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesAwardEmojiIsCopied() {
        final GitLabWorkItemsFeaturesAwardEmoji fixture = WorkItemsCatalogFixtures.workItemsFeaturesAwardEmoji();

        assertThat(GitLabWorkItemsFeaturesAwardEmojiBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesClosingMergeRequestIsCopied() {
        final GitLabWorkItemsFeaturesClosingMergeRequest fixture =
                WorkItemsCatalogFixtures.workItemsFeaturesClosingMergeRequest();

        assertThat(GitLabWorkItemsFeaturesClosingMergeRequestBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesColorIsCopied() {
        final GitLabWorkItemsFeaturesColor fixture = WorkItemsCatalogFixtures.workItemsFeaturesColor();

        assertThat(GitLabWorkItemsFeaturesColorBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesCustomFieldsIsCopied() {
        final GitLabWorkItemsFeaturesCustomFields fixture = WorkItemsCatalogFixtures.workItemsFeaturesCustomFields();

        assertThat(GitLabWorkItemsFeaturesCustomFieldsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesCustomFieldsCustomFieldIsCopied() {
        final GitLabWorkItemsFeaturesCustomFieldsCustomField fixture =
                WorkItemsCatalogFixtures.workItemsFeaturesCustomFieldsCustomField();

        assertThat(GitLabWorkItemsFeaturesCustomFieldsCustomFieldBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesCustomFieldsCustomFieldValueIsCopied() {
        final GitLabWorkItemsFeaturesCustomFieldsCustomFieldValue fixture =
                WorkItemsCatalogFixtures.workItemsFeaturesCustomFieldsCustomFieldValue();

        assertThat(GitLabWorkItemsFeaturesCustomFieldsCustomFieldValueBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesCustomFieldsSelectOptionIsCopied() {
        final GitLabWorkItemsFeaturesCustomFieldsSelectOption fixture =
                WorkItemsCatalogFixtures.workItemsFeaturesCustomFieldsSelectOption();

        assertThat(GitLabWorkItemsFeaturesCustomFieldsSelectOptionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesDescriptionIsCopied() {
        final GitLabWorkItemsFeaturesDescription fixture = WorkItemsCatalogFixtures.workItemsFeaturesDescription();

        assertThat(GitLabWorkItemsFeaturesDescriptionBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesDesignsIsCopied() {
        final GitLabWorkItemsFeaturesDesigns fixture = WorkItemsCatalogFixtures.workItemsFeaturesDesigns();

        assertThat(GitLabWorkItemsFeaturesDesignsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesDesignsDesignCollectionIsCopied() {
        final GitLabWorkItemsFeaturesDesignsDesignCollection fixture =
                WorkItemsCatalogFixtures.workItemsFeaturesDesignsDesignCollection();

        assertThat(GitLabWorkItemsFeaturesDesignsDesignCollectionBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesDevelopmentIsCopied() {
        final GitLabWorkItemsFeaturesDevelopment fixture = WorkItemsCatalogFixtures.workItemsFeaturesDevelopment();

        assertThat(GitLabWorkItemsFeaturesDevelopmentBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesEntityIsCopied() {
        final GitLabWorkItemsFeaturesEntity fixture = WorkItemsCatalogFixtures.workItemsFeaturesEntity();

        assertThat(GitLabWorkItemsFeaturesEntityBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesErrorTrackingIsCopied() {
        final GitLabWorkItemsFeaturesErrorTracking fixture = WorkItemsCatalogFixtures.workItemsFeaturesErrorTracking();

        assertThat(GitLabWorkItemsFeaturesErrorTrackingBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesFeatureFlagIsCopied() {
        final GitLabWorkItemsFeaturesFeatureFlag fixture = WorkItemsCatalogFixtures.workItemsFeaturesFeatureFlag();

        assertThat(GitLabWorkItemsFeaturesFeatureFlagBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesHealthStatusIsCopied() {
        final GitLabWorkItemsFeaturesHealthStatus fixture = WorkItemsCatalogFixtures.workItemsFeaturesHealthStatus();

        assertThat(GitLabWorkItemsFeaturesHealthStatusBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesHierarchyIsCopied() {
        final GitLabWorkItemsFeaturesHierarchy fixture = WorkItemsCatalogFixtures.workItemsFeaturesHierarchy();

        assertThat(GitLabWorkItemsFeaturesHierarchyBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesHierarchyParentIsCopied() {
        final GitLabWorkItemsFeaturesHierarchyParent fixture =
                WorkItemsCatalogFixtures.workItemsFeaturesHierarchyParent();

        assertThat(GitLabWorkItemsFeaturesHierarchyParentBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesIterationIsCopied() {
        final GitLabWorkItemsFeaturesIteration fixture = WorkItemsCatalogFixtures.workItemsFeaturesIteration();

        assertThat(GitLabWorkItemsFeaturesIterationBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesLabelsIsCopied() {
        final GitLabWorkItemsFeaturesLabels fixture = WorkItemsCatalogFixtures.workItemsFeaturesLabels();

        assertThat(GitLabWorkItemsFeaturesLabelsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesLinkedItemsIsCopied() {
        final GitLabWorkItemsFeaturesLinkedItems fixture = WorkItemsCatalogFixtures.workItemsFeaturesLinkedItems();

        assertThat(GitLabWorkItemsFeaturesLinkedItemsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesNotificationsIsCopied() {
        final GitLabWorkItemsFeaturesNotifications fixture = WorkItemsCatalogFixtures.workItemsFeaturesNotifications();

        assertThat(GitLabWorkItemsFeaturesNotificationsBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesProgressIsCopied() {
        final GitLabWorkItemsFeaturesProgress fixture = WorkItemsCatalogFixtures.workItemsFeaturesProgress();

        assertThat(GitLabWorkItemsFeaturesProgressBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesRelatedBranchIsCopied() {
        final GitLabWorkItemsFeaturesRelatedBranch fixture = WorkItemsCatalogFixtures.workItemsFeaturesRelatedBranch();

        assertThat(GitLabWorkItemsFeaturesRelatedBranchBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesRequirementLegacyIsCopied() {
        final GitLabWorkItemsFeaturesRequirementLegacy fixture =
                WorkItemsCatalogFixtures.workItemsFeaturesRequirementLegacy();

        assertThat(GitLabWorkItemsFeaturesRequirementLegacyBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesStartAndDueDateIsCopied() {
        final GitLabWorkItemsFeaturesStartAndDueDate fixture =
                WorkItemsCatalogFixtures.workItemsFeaturesStartAndDueDate();

        assertThat(GitLabWorkItemsFeaturesStartAndDueDateBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesStatusIsCopied() {
        final GitLabWorkItemsFeaturesStatus fixture = WorkItemsCatalogFixtures.workItemsFeaturesStatus();

        assertThat(GitLabWorkItemsFeaturesStatusBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesStatusStatusObjectIsCopied() {
        final GitLabWorkItemsFeaturesStatusStatusObject fixture =
                WorkItemsCatalogFixtures.workItemsFeaturesStatusStatusObject();

        assertThat(GitLabWorkItemsFeaturesStatusStatusObjectBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesTimeTrackingIsCopied() {
        final GitLabWorkItemsFeaturesTimeTracking fixture = WorkItemsCatalogFixtures.workItemsFeaturesTimeTracking();

        assertThat(GitLabWorkItemsFeaturesTimeTrackingBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesTimeTrackingHumanReadableAttributesIsCopied() {
        final GitLabWorkItemsFeaturesTimeTrackingHumanReadableAttributes fixture =
                WorkItemsCatalogFixtures.workItemsFeaturesTimeTrackingHumanReadableAttributes();

        assertThat(GitLabWorkItemsFeaturesTimeTrackingHumanReadableAttributesBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesTimeTrackingTimelogIsCopied() {
        final GitLabWorkItemsFeaturesTimeTrackingTimelog fixture =
                WorkItemsCatalogFixtures.workItemsFeaturesTimeTrackingTimelog();

        assertThat(GitLabWorkItemsFeaturesTimeTrackingTimelogBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesVerificationStatusIsCopied() {
        final GitLabWorkItemsFeaturesVerificationStatus fixture =
                WorkItemsCatalogFixtures.workItemsFeaturesVerificationStatus();

        assertThat(GitLabWorkItemsFeaturesVerificationStatusBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesWeightIsCopied() {
        final GitLabWorkItemsFeaturesWeight fixture = WorkItemsCatalogFixtures.workItemsFeaturesWeight();

        assertThat(GitLabWorkItemsFeaturesWeightBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsFeaturesWorkItemReferenceIsCopied() {
        final GitLabWorkItemsFeaturesWorkItemReference fixture =
                WorkItemsCatalogFixtures.workItemsFeaturesWorkItemReference();

        assertThat(GitLabWorkItemsFeaturesWorkItemReferenceBuilder.builder(fixture)
                        .build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsLabelIsCopied() {
        final GitLabWorkItemsLabel fixture = WorkItemsCatalogFixtures.workItemsLabel();

        assertThat(GitLabWorkItemsLabelBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsLinkedResourceIsCopied() {
        final GitLabWorkItemsLinkedResource fixture = WorkItemsCatalogFixtures.workItemsLinkedResource();

        assertThat(GitLabWorkItemsLinkedResourceBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsLinkedWorkItemIsCopied() {
        final GitLabWorkItemsLinkedWorkItem fixture = WorkItemsCatalogFixtures.workItemsLinkedWorkItem();

        assertThat(GitLabWorkItemsLinkedWorkItemBuilder.builder(fixture).build())
                .isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsPermissionsIsCopied() {
        final GitLabWorkItemsPermissions fixture = WorkItemsCatalogFixtures.workItemsPermissions();

        assertThat(GitLabWorkItemsPermissionsBuilder.builder(fixture).build()).isEqualTo(fixture);
    }

    @Test
    void builder_shouldEqualTheFixture_whenWorkItemsTypeIsCopied() {
        final GitLabWorkItemsType fixture = WorkItemsCatalogFixtures.workItemsType();

        assertThat(GitLabWorkItemsTypeBuilder.builder(fixture).build()).isEqualTo(fixture);
    }
}
