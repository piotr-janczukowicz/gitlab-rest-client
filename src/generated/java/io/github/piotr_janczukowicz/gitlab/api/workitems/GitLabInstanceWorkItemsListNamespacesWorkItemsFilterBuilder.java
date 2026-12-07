package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder {

    private String cursor;
    private List<Long> ids;
    private List<String> iids;
    private GitLabInstanceWorkItemsListNamespacesWorkItemsState state;
    private List<Long> workItemTypeIds;
    private List<String> workItemTypeNames;
    private String authorUsername;
    private List<String> assigneeUsernames;
    private GitLabInstanceWorkItemsListNamespacesWorkItemsAssigneeWildcardId assigneeWildcardId;
    private List<String> labelName;
    private List<String> milestoneTitle;
    private GitLabInstanceWorkItemsListNamespacesWorkItemsMilestoneWildcardId milestoneWildcardId;
    private String myReactionEmoji;
    private Instant createdBefore;
    private Instant createdAfter;
    private Instant updatedBefore;
    private Instant updatedAfter;
    private Instant closedBefore;
    private Instant closedAfter;
    private Instant dueBefore;
    private Instant dueAfter;
    private Integer relativeDateFiltersCreatedAfterAmount;
    private GitLabWorkItemsRelativeDateFiltersCreatedAfterUnit relativeDateFiltersCreatedAfterUnit;
    private Integer relativeDateFiltersCreatedBeforeAmount;
    private GitLabWorkItemsRelativeDateFiltersCreatedBeforeUnit relativeDateFiltersCreatedBeforeUnit;
    private Integer relativeDateFiltersUpdatedAfterAmount;
    private GitLabWorkItemsRelativeDateFiltersUpdatedAfterUnit relativeDateFiltersUpdatedAfterUnit;
    private Integer relativeDateFiltersUpdatedBeforeAmount;
    private GitLabWorkItemsRelativeDateFiltersUpdatedBeforeUnit relativeDateFiltersUpdatedBeforeUnit;
    private Integer relativeDateFiltersClosedAfterAmount;
    private GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersClosedAfterUnit relativeDateFiltersClosedAfterUnit;
    private Integer relativeDateFiltersClosedBeforeAmount;
    private GitLabWorkItemsRelativeDateFiltersClosedBeforeUnit relativeDateFiltersClosedBeforeUnit;
    private Integer relativeDateFiltersDueAfterAmount;
    private GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersDueAfterUnit relativeDateFiltersDueAfterUnit;
    private Integer relativeDateFiltersDueBeforeAmount;
    private GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersDueBeforeUnit relativeDateFiltersDueBeforeUnit;
    private String search;
    private List<GitLabInstanceWorkItemsListNamespacesWorkItemsIn> in;
    private LocalDate timeframeStart;
    private LocalDate timeframeEnd;
    private Boolean confidential;
    private GitLabInstanceWorkItemsListNamespacesWorkItemsSubscribed subscribed;
    private List<Long> parentIds;
    private GitLabInstanceWorkItemsListNamespacesWorkItemsParentWildcardId parentWildcardId;
    private Boolean includeDescendantWorkItems;
    private List<String> releaseTag;
    private GitLabInstanceWorkItemsListNamespacesWorkItemsReleaseTagWildcardId releaseTagWildcardId;
    private String crmContactId;
    private String crmOrganizationId;
    private List<String> notAssigneeUsernames;
    private List<String> notAuthorUsername;
    private List<String> notLabelName;
    private List<String> notMilestoneTitle;
    private GitLabInstanceWorkItemsListNamespacesWorkItemsNotMilestoneWildcardId notMilestoneWildcardId;
    private String notMyReactionEmoji;
    private List<Long> notParentIds;
    private List<String> notReleaseTag;
    private List<Long> notWorkItemTypeIds;
    private List<String> notWorkItemTypeNames;
    private Long notIterationId;
    private GitLabInstanceWorkItemsListNamespacesWorkItemsNotIterationWildcardId notIterationWildcardId;
    private List<GitLabInstanceWorkItemsListNamespacesWorkItemsNotHealthStatusFilter> notHealthStatusFilter;
    private String notWeight;
    private List<String> orAssigneeUsernames;
    private List<String> orAuthorUsernames;
    private List<String> orLabelNames;
    private Long iterationId;
    private GitLabInstanceWorkItemsListNamespacesWorkItemsIterationWildcardId iterationWildcardId;
    private List<Long> iterationCadenceId;
    private List<GitLabInstanceWorkItemsListNamespacesWorkItemsHealthStatusFilter> healthStatusFilter;
    private String weight;
    private GitLabInstanceWorkItemsListNamespacesWorkItemsWeightWildcardId weightWildcardId;
    private Long customFieldCustomFieldId;
    private String customFieldCustomFieldName;
    private List<Long> customFieldSelectedOptionIds;
    private List<String> customFieldSelectedOptionValues;
    private Long statusId;
    private String statusName;
    private GitLabWorkItemsVerificationStatusWidgetVerificationStatus verificationStatusWidgetVerificationStatus;
    private Integer progressWidgetGreaterThanOrEqualTo;
    private Integer progressWidgetLessThanOrEqualTo;
    private GitLabInstanceWorkItemsListNamespacesWorkItemsOrderBy orderBy;
    private GitLabInstanceWorkItemsListNamespacesWorkItemsSort sort;
    private String fields;
    private String features;
    private Boolean includeAncestors;
    private Boolean includeDescendants;
    private Boolean includeArchived;

    private GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder() {}

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder builder() {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder();
    }

    public static GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder builder(final GitLabInstanceWorkItemsListNamespacesWorkItemsFilter from) {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder()
                .cursor(from.cursor())
                .ids(from.ids())
                .iids(from.iids())
                .state(from.state())
                .workItemTypeIds(from.workItemTypeIds())
                .workItemTypeNames(from.workItemTypeNames())
                .authorUsername(from.authorUsername())
                .assigneeUsernames(from.assigneeUsernames())
                .assigneeWildcardId(from.assigneeWildcardId())
                .labelName(from.labelName())
                .milestoneTitle(from.milestoneTitle())
                .milestoneWildcardId(from.milestoneWildcardId())
                .myReactionEmoji(from.myReactionEmoji())
                .createdBefore(from.createdBefore())
                .createdAfter(from.createdAfter())
                .updatedBefore(from.updatedBefore())
                .updatedAfter(from.updatedAfter())
                .closedBefore(from.closedBefore())
                .closedAfter(from.closedAfter())
                .dueBefore(from.dueBefore())
                .dueAfter(from.dueAfter())
                .relativeDateFiltersCreatedAfterAmount(from.relativeDateFiltersCreatedAfterAmount())
                .relativeDateFiltersCreatedAfterUnit(from.relativeDateFiltersCreatedAfterUnit())
                .relativeDateFiltersCreatedBeforeAmount(from.relativeDateFiltersCreatedBeforeAmount())
                .relativeDateFiltersCreatedBeforeUnit(from.relativeDateFiltersCreatedBeforeUnit())
                .relativeDateFiltersUpdatedAfterAmount(from.relativeDateFiltersUpdatedAfterAmount())
                .relativeDateFiltersUpdatedAfterUnit(from.relativeDateFiltersUpdatedAfterUnit())
                .relativeDateFiltersUpdatedBeforeAmount(from.relativeDateFiltersUpdatedBeforeAmount())
                .relativeDateFiltersUpdatedBeforeUnit(from.relativeDateFiltersUpdatedBeforeUnit())
                .relativeDateFiltersClosedAfterAmount(from.relativeDateFiltersClosedAfterAmount())
                .relativeDateFiltersClosedAfterUnit(from.relativeDateFiltersClosedAfterUnit())
                .relativeDateFiltersClosedBeforeAmount(from.relativeDateFiltersClosedBeforeAmount())
                .relativeDateFiltersClosedBeforeUnit(from.relativeDateFiltersClosedBeforeUnit())
                .relativeDateFiltersDueAfterAmount(from.relativeDateFiltersDueAfterAmount())
                .relativeDateFiltersDueAfterUnit(from.relativeDateFiltersDueAfterUnit())
                .relativeDateFiltersDueBeforeAmount(from.relativeDateFiltersDueBeforeAmount())
                .relativeDateFiltersDueBeforeUnit(from.relativeDateFiltersDueBeforeUnit())
                .search(from.search())
                .in(from.in())
                .timeframeStart(from.timeframeStart())
                .timeframeEnd(from.timeframeEnd())
                .confidential(from.confidential())
                .subscribed(from.subscribed())
                .parentIds(from.parentIds())
                .parentWildcardId(from.parentWildcardId())
                .includeDescendantWorkItems(from.includeDescendantWorkItems())
                .releaseTag(from.releaseTag())
                .releaseTagWildcardId(from.releaseTagWildcardId())
                .crmContactId(from.crmContactId())
                .crmOrganizationId(from.crmOrganizationId())
                .notAssigneeUsernames(from.notAssigneeUsernames())
                .notAuthorUsername(from.notAuthorUsername())
                .notLabelName(from.notLabelName())
                .notMilestoneTitle(from.notMilestoneTitle())
                .notMilestoneWildcardId(from.notMilestoneWildcardId())
                .notMyReactionEmoji(from.notMyReactionEmoji())
                .notParentIds(from.notParentIds())
                .notReleaseTag(from.notReleaseTag())
                .notWorkItemTypeIds(from.notWorkItemTypeIds())
                .notWorkItemTypeNames(from.notWorkItemTypeNames())
                .notIterationId(from.notIterationId())
                .notIterationWildcardId(from.notIterationWildcardId())
                .notHealthStatusFilter(from.notHealthStatusFilter())
                .notWeight(from.notWeight())
                .orAssigneeUsernames(from.orAssigneeUsernames())
                .orAuthorUsernames(from.orAuthorUsernames())
                .orLabelNames(from.orLabelNames())
                .iterationId(from.iterationId())
                .iterationWildcardId(from.iterationWildcardId())
                .iterationCadenceId(from.iterationCadenceId())
                .healthStatusFilter(from.healthStatusFilter())
                .weight(from.weight())
                .weightWildcardId(from.weightWildcardId())
                .customFieldCustomFieldId(from.customFieldCustomFieldId())
                .customFieldCustomFieldName(from.customFieldCustomFieldName())
                .customFieldSelectedOptionIds(from.customFieldSelectedOptionIds())
                .customFieldSelectedOptionValues(from.customFieldSelectedOptionValues())
                .statusId(from.statusId())
                .statusName(from.statusName())
                .verificationStatusWidgetVerificationStatus(from.verificationStatusWidgetVerificationStatus())
                .progressWidgetGreaterThanOrEqualTo(from.progressWidgetGreaterThanOrEqualTo())
                .progressWidgetLessThanOrEqualTo(from.progressWidgetLessThanOrEqualTo())
                .orderBy(from.orderBy())
                .sort(from.sort())
                .fields(from.fields())
                .features(from.features())
                .includeAncestors(from.includeAncestors())
                .includeDescendants(from.includeDescendants())
                .includeArchived(from.includeArchived());
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder ids(final List<Long> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder iids(final List<String> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder state(final GitLabInstanceWorkItemsListNamespacesWorkItemsState state) {
        this.state = state;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder workItemTypeIds(final List<Long> workItemTypeIds) {
        this.workItemTypeIds = workItemTypeIds;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder workItemTypeNames(final List<String> workItemTypeNames) {
        this.workItemTypeNames = workItemTypeNames;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder assigneeWildcardId(final GitLabInstanceWorkItemsListNamespacesWorkItemsAssigneeWildcardId assigneeWildcardId) {
        this.assigneeWildcardId = assigneeWildcardId;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder milestoneTitle(final List<String> milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder milestoneWildcardId(final GitLabInstanceWorkItemsListNamespacesWorkItemsMilestoneWildcardId milestoneWildcardId) {
        this.milestoneWildcardId = milestoneWildcardId;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder closedBefore(final Instant closedBefore) {
        this.closedBefore = closedBefore;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder closedAfter(final Instant closedAfter) {
        this.closedAfter = closedAfter;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder dueBefore(final Instant dueBefore) {
        this.dueBefore = dueBefore;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder dueAfter(final Instant dueAfter) {
        this.dueAfter = dueAfter;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder relativeDateFiltersCreatedAfterAmount(final Integer relativeDateFiltersCreatedAfterAmount) {
        this.relativeDateFiltersCreatedAfterAmount = relativeDateFiltersCreatedAfterAmount;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder relativeDateFiltersCreatedAfterUnit(final GitLabWorkItemsRelativeDateFiltersCreatedAfterUnit relativeDateFiltersCreatedAfterUnit) {
        this.relativeDateFiltersCreatedAfterUnit = relativeDateFiltersCreatedAfterUnit;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder relativeDateFiltersCreatedBeforeAmount(final Integer relativeDateFiltersCreatedBeforeAmount) {
        this.relativeDateFiltersCreatedBeforeAmount = relativeDateFiltersCreatedBeforeAmount;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder relativeDateFiltersCreatedBeforeUnit(final GitLabWorkItemsRelativeDateFiltersCreatedBeforeUnit relativeDateFiltersCreatedBeforeUnit) {
        this.relativeDateFiltersCreatedBeforeUnit = relativeDateFiltersCreatedBeforeUnit;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder relativeDateFiltersUpdatedAfterAmount(final Integer relativeDateFiltersUpdatedAfterAmount) {
        this.relativeDateFiltersUpdatedAfterAmount = relativeDateFiltersUpdatedAfterAmount;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder relativeDateFiltersUpdatedAfterUnit(final GitLabWorkItemsRelativeDateFiltersUpdatedAfterUnit relativeDateFiltersUpdatedAfterUnit) {
        this.relativeDateFiltersUpdatedAfterUnit = relativeDateFiltersUpdatedAfterUnit;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder relativeDateFiltersUpdatedBeforeAmount(final Integer relativeDateFiltersUpdatedBeforeAmount) {
        this.relativeDateFiltersUpdatedBeforeAmount = relativeDateFiltersUpdatedBeforeAmount;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder relativeDateFiltersUpdatedBeforeUnit(final GitLabWorkItemsRelativeDateFiltersUpdatedBeforeUnit relativeDateFiltersUpdatedBeforeUnit) {
        this.relativeDateFiltersUpdatedBeforeUnit = relativeDateFiltersUpdatedBeforeUnit;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder relativeDateFiltersClosedAfterAmount(final Integer relativeDateFiltersClosedAfterAmount) {
        this.relativeDateFiltersClosedAfterAmount = relativeDateFiltersClosedAfterAmount;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder relativeDateFiltersClosedAfterUnit(final GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersClosedAfterUnit relativeDateFiltersClosedAfterUnit) {
        this.relativeDateFiltersClosedAfterUnit = relativeDateFiltersClosedAfterUnit;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder relativeDateFiltersClosedBeforeAmount(final Integer relativeDateFiltersClosedBeforeAmount) {
        this.relativeDateFiltersClosedBeforeAmount = relativeDateFiltersClosedBeforeAmount;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder relativeDateFiltersClosedBeforeUnit(final GitLabWorkItemsRelativeDateFiltersClosedBeforeUnit relativeDateFiltersClosedBeforeUnit) {
        this.relativeDateFiltersClosedBeforeUnit = relativeDateFiltersClosedBeforeUnit;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder relativeDateFiltersDueAfterAmount(final Integer relativeDateFiltersDueAfterAmount) {
        this.relativeDateFiltersDueAfterAmount = relativeDateFiltersDueAfterAmount;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder relativeDateFiltersDueAfterUnit(final GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersDueAfterUnit relativeDateFiltersDueAfterUnit) {
        this.relativeDateFiltersDueAfterUnit = relativeDateFiltersDueAfterUnit;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder relativeDateFiltersDueBeforeAmount(final Integer relativeDateFiltersDueBeforeAmount) {
        this.relativeDateFiltersDueBeforeAmount = relativeDateFiltersDueBeforeAmount;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder relativeDateFiltersDueBeforeUnit(final GitLabInstanceWorkItemsListNamespacesWorkItemsRelativeDateFiltersDueBeforeUnit relativeDateFiltersDueBeforeUnit) {
        this.relativeDateFiltersDueBeforeUnit = relativeDateFiltersDueBeforeUnit;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder in(final List<GitLabInstanceWorkItemsListNamespacesWorkItemsIn> in) {
        this.in = in;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder timeframeStart(final LocalDate timeframeStart) {
        this.timeframeStart = timeframeStart;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder timeframeEnd(final LocalDate timeframeEnd) {
        this.timeframeEnd = timeframeEnd;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder subscribed(final GitLabInstanceWorkItemsListNamespacesWorkItemsSubscribed subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder parentIds(final List<Long> parentIds) {
        this.parentIds = parentIds;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder parentWildcardId(final GitLabInstanceWorkItemsListNamespacesWorkItemsParentWildcardId parentWildcardId) {
        this.parentWildcardId = parentWildcardId;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder includeDescendantWorkItems(final Boolean includeDescendantWorkItems) {
        this.includeDescendantWorkItems = includeDescendantWorkItems;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder releaseTag(final List<String> releaseTag) {
        this.releaseTag = releaseTag;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder releaseTagWildcardId(final GitLabInstanceWorkItemsListNamespacesWorkItemsReleaseTagWildcardId releaseTagWildcardId) {
        this.releaseTagWildcardId = releaseTagWildcardId;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder crmContactId(final String crmContactId) {
        this.crmContactId = crmContactId;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder crmOrganizationId(final String crmOrganizationId) {
        this.crmOrganizationId = crmOrganizationId;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder notAssigneeUsernames(final List<String> notAssigneeUsernames) {
        this.notAssigneeUsernames = notAssigneeUsernames;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder notAuthorUsername(final List<String> notAuthorUsername) {
        this.notAuthorUsername = notAuthorUsername;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder notLabelName(final List<String> notLabelName) {
        this.notLabelName = notLabelName;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder notMilestoneTitle(final List<String> notMilestoneTitle) {
        this.notMilestoneTitle = notMilestoneTitle;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder notMilestoneWildcardId(final GitLabInstanceWorkItemsListNamespacesWorkItemsNotMilestoneWildcardId notMilestoneWildcardId) {
        this.notMilestoneWildcardId = notMilestoneWildcardId;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder notMyReactionEmoji(final String notMyReactionEmoji) {
        this.notMyReactionEmoji = notMyReactionEmoji;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder notParentIds(final List<Long> notParentIds) {
        this.notParentIds = notParentIds;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder notReleaseTag(final List<String> notReleaseTag) {
        this.notReleaseTag = notReleaseTag;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder notWorkItemTypeIds(final List<Long> notWorkItemTypeIds) {
        this.notWorkItemTypeIds = notWorkItemTypeIds;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder notWorkItemTypeNames(final List<String> notWorkItemTypeNames) {
        this.notWorkItemTypeNames = notWorkItemTypeNames;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder notIterationId(final Long notIterationId) {
        this.notIterationId = notIterationId;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder notIterationWildcardId(final GitLabInstanceWorkItemsListNamespacesWorkItemsNotIterationWildcardId notIterationWildcardId) {
        this.notIterationWildcardId = notIterationWildcardId;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder notHealthStatusFilter(final List<GitLabInstanceWorkItemsListNamespacesWorkItemsNotHealthStatusFilter> notHealthStatusFilter) {
        this.notHealthStatusFilter = notHealthStatusFilter;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder notWeight(final String notWeight) {
        this.notWeight = notWeight;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder orAssigneeUsernames(final List<String> orAssigneeUsernames) {
        this.orAssigneeUsernames = orAssigneeUsernames;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder orAuthorUsernames(final List<String> orAuthorUsernames) {
        this.orAuthorUsernames = orAuthorUsernames;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder orLabelNames(final List<String> orLabelNames) {
        this.orLabelNames = orLabelNames;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder iterationId(final Long iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder iterationWildcardId(final GitLabInstanceWorkItemsListNamespacesWorkItemsIterationWildcardId iterationWildcardId) {
        this.iterationWildcardId = iterationWildcardId;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder iterationCadenceId(final List<Long> iterationCadenceId) {
        this.iterationCadenceId = iterationCadenceId;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder healthStatusFilter(final List<GitLabInstanceWorkItemsListNamespacesWorkItemsHealthStatusFilter> healthStatusFilter) {
        this.healthStatusFilter = healthStatusFilter;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder weight(final String weight) {
        this.weight = weight;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder weightWildcardId(final GitLabInstanceWorkItemsListNamespacesWorkItemsWeightWildcardId weightWildcardId) {
        this.weightWildcardId = weightWildcardId;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder customFieldCustomFieldId(final Long customFieldCustomFieldId) {
        this.customFieldCustomFieldId = customFieldCustomFieldId;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder customFieldCustomFieldName(final String customFieldCustomFieldName) {
        this.customFieldCustomFieldName = customFieldCustomFieldName;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder customFieldSelectedOptionIds(final List<Long> customFieldSelectedOptionIds) {
        this.customFieldSelectedOptionIds = customFieldSelectedOptionIds;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder customFieldSelectedOptionValues(final List<String> customFieldSelectedOptionValues) {
        this.customFieldSelectedOptionValues = customFieldSelectedOptionValues;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder statusId(final Long statusId) {
        this.statusId = statusId;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder statusName(final String statusName) {
        this.statusName = statusName;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder verificationStatusWidgetVerificationStatus(final GitLabWorkItemsVerificationStatusWidgetVerificationStatus verificationStatusWidgetVerificationStatus) {
        this.verificationStatusWidgetVerificationStatus = verificationStatusWidgetVerificationStatus;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder progressWidgetGreaterThanOrEqualTo(final Integer progressWidgetGreaterThanOrEqualTo) {
        this.progressWidgetGreaterThanOrEqualTo = progressWidgetGreaterThanOrEqualTo;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder progressWidgetLessThanOrEqualTo(final Integer progressWidgetLessThanOrEqualTo) {
        this.progressWidgetLessThanOrEqualTo = progressWidgetLessThanOrEqualTo;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder orderBy(final GitLabInstanceWorkItemsListNamespacesWorkItemsOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder sort(final GitLabInstanceWorkItemsListNamespacesWorkItemsSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder fields(final String fields) {
        this.fields = fields;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder features(final String features) {
        this.features = features;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder includeAncestors(final Boolean includeAncestors) {
        this.includeAncestors = includeAncestors;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder includeDescendants(final Boolean includeDescendants) {
        this.includeDescendants = includeDescendants;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilterBuilder includeArchived(final Boolean includeArchived) {
        this.includeArchived = includeArchived;
        return this;
    }

    public GitLabInstanceWorkItemsListNamespacesWorkItemsFilter build() {
        return new GitLabInstanceWorkItemsListNamespacesWorkItemsFilter(cursor, ids, iids, state, workItemTypeIds, workItemTypeNames, authorUsername, assigneeUsernames, assigneeWildcardId, labelName, milestoneTitle, milestoneWildcardId, myReactionEmoji, createdBefore, createdAfter, updatedBefore, updatedAfter, closedBefore, closedAfter, dueBefore, dueAfter, relativeDateFiltersCreatedAfterAmount, relativeDateFiltersCreatedAfterUnit, relativeDateFiltersCreatedBeforeAmount, relativeDateFiltersCreatedBeforeUnit, relativeDateFiltersUpdatedAfterAmount, relativeDateFiltersUpdatedAfterUnit, relativeDateFiltersUpdatedBeforeAmount, relativeDateFiltersUpdatedBeforeUnit, relativeDateFiltersClosedAfterAmount, relativeDateFiltersClosedAfterUnit, relativeDateFiltersClosedBeforeAmount, relativeDateFiltersClosedBeforeUnit, relativeDateFiltersDueAfterAmount, relativeDateFiltersDueAfterUnit, relativeDateFiltersDueBeforeAmount, relativeDateFiltersDueBeforeUnit, search, in, timeframeStart, timeframeEnd, confidential, subscribed, parentIds, parentWildcardId, includeDescendantWorkItems, releaseTag, releaseTagWildcardId, crmContactId, crmOrganizationId, notAssigneeUsernames, notAuthorUsername, notLabelName, notMilestoneTitle, notMilestoneWildcardId, notMyReactionEmoji, notParentIds, notReleaseTag, notWorkItemTypeIds, notWorkItemTypeNames, notIterationId, notIterationWildcardId, notHealthStatusFilter, notWeight, orAssigneeUsernames, orAuthorUsernames, orLabelNames, iterationId, iterationWildcardId, iterationCadenceId, healthStatusFilter, weight, weightWildcardId, customFieldCustomFieldId, customFieldCustomFieldName, customFieldSelectedOptionIds, customFieldSelectedOptionValues, statusId, statusName, verificationStatusWidgetVerificationStatus, progressWidgetGreaterThanOrEqualTo, progressWidgetLessThanOrEqualTo, orderBy, sort, fields, features, includeAncestors, includeDescendants, includeArchived);
    }
}
