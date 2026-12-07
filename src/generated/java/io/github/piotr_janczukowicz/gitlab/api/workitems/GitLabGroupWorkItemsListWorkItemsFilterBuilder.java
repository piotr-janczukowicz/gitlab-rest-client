package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabGroupWorkItemsListWorkItemsFilterBuilder {

    private String cursor;
    private List<Long> ids;
    private List<String> iids;
    private GitLabGroupWorkItemsListWorkItemsState state;
    private List<Long> workItemTypeIds;
    private List<String> workItemTypeNames;
    private String authorUsername;
    private List<String> assigneeUsernames;
    private GitLabGroupWorkItemsListWorkItemsAssigneeWildcardId assigneeWildcardId;
    private List<String> labelName;
    private List<String> milestoneTitle;
    private GitLabGroupWorkItemsListWorkItemsMilestoneWildcardId milestoneWildcardId;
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
    private GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersCreatedAfterUnit relativeDateFiltersCreatedAfterUnit;
    private Integer relativeDateFiltersCreatedBeforeAmount;
    private GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersCreatedBeforeUnit relativeDateFiltersCreatedBeforeUnit;
    private Integer relativeDateFiltersUpdatedAfterAmount;
    private GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersUpdatedAfterUnit relativeDateFiltersUpdatedAfterUnit;
    private Integer relativeDateFiltersUpdatedBeforeAmount;
    private GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersUpdatedBeforeUnit relativeDateFiltersUpdatedBeforeUnit;
    private Integer relativeDateFiltersClosedAfterAmount;
    private GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersClosedAfterUnit relativeDateFiltersClosedAfterUnit;
    private Integer relativeDateFiltersClosedBeforeAmount;
    private GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersClosedBeforeUnit relativeDateFiltersClosedBeforeUnit;
    private Integer relativeDateFiltersDueAfterAmount;
    private GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersDueAfterUnit relativeDateFiltersDueAfterUnit;
    private Integer relativeDateFiltersDueBeforeAmount;
    private GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersDueBeforeUnit relativeDateFiltersDueBeforeUnit;
    private String search;
    private List<GitLabGroupWorkItemsListWorkItemsIn> in;
    private LocalDate timeframeStart;
    private LocalDate timeframeEnd;
    private Boolean confidential;
    private GitLabGroupWorkItemsListWorkItemsSubscribed subscribed;
    private List<Long> parentIds;
    private GitLabGroupWorkItemsListWorkItemsParentWildcardId parentWildcardId;
    private Boolean includeDescendantWorkItems;
    private List<String> releaseTag;
    private GitLabGroupWorkItemsListWorkItemsReleaseTagWildcardId releaseTagWildcardId;
    private String crmContactId;
    private String crmOrganizationId;
    private List<String> notAssigneeUsernames;
    private List<String> notAuthorUsername;
    private List<String> notLabelName;
    private List<String> notMilestoneTitle;
    private GitLabGroupWorkItemsListWorkItemsNotMilestoneWildcardId notMilestoneWildcardId;
    private String notMyReactionEmoji;
    private List<Long> notParentIds;
    private List<String> notReleaseTag;
    private List<Long> notWorkItemTypeIds;
    private List<String> notWorkItemTypeNames;
    private Long notIterationId;
    private GitLabGroupWorkItemsListWorkItemsNotIterationWildcardId notIterationWildcardId;
    private List<GitLabGroupWorkItemsListWorkItemsNotHealthStatusFilter> notHealthStatusFilter;
    private String notWeight;
    private List<String> orAssigneeUsernames;
    private List<String> orAuthorUsernames;
    private List<String> orLabelNames;
    private Long iterationId;
    private GitLabGroupWorkItemsListWorkItemsIterationWildcardId iterationWildcardId;
    private List<Long> iterationCadenceId;
    private List<GitLabGroupWorkItemsListWorkItemsHealthStatusFilter> healthStatusFilter;
    private String weight;
    private GitLabGroupWorkItemsListWorkItemsWeightWildcardId weightWildcardId;
    private Long customFieldCustomFieldId;
    private String customFieldCustomFieldName;
    private List<Long> customFieldSelectedOptionIds;
    private List<String> customFieldSelectedOptionValues;
    private Long statusId;
    private String statusName;
    private GitLabGroupWorkItemsListWorkItemsVerificationStatusWidgetVerificationStatus verificationStatusWidgetVerificationStatus;
    private Integer progressWidgetGreaterThanOrEqualTo;
    private Integer progressWidgetLessThanOrEqualTo;
    private GitLabGroupWorkItemsListWorkItemsOrderBy orderBy;
    private GitLabGroupWorkItemsListWorkItemsSort sort;
    private String fields;
    private String features;
    private Boolean includeAncestors;
    private Boolean includeDescendants;
    private Boolean includeArchived;

    private GitLabGroupWorkItemsListWorkItemsFilterBuilder() {}

    public static GitLabGroupWorkItemsListWorkItemsFilterBuilder builder() {
        return new GitLabGroupWorkItemsListWorkItemsFilterBuilder();
    }

    public static GitLabGroupWorkItemsListWorkItemsFilterBuilder builder(final GitLabGroupWorkItemsListWorkItemsFilter from) {
        return new GitLabGroupWorkItemsListWorkItemsFilterBuilder()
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

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder ids(final List<Long> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder iids(final List<String> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder state(final GitLabGroupWorkItemsListWorkItemsState state) {
        this.state = state;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder workItemTypeIds(final List<Long> workItemTypeIds) {
        this.workItemTypeIds = workItemTypeIds;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder workItemTypeNames(final List<String> workItemTypeNames) {
        this.workItemTypeNames = workItemTypeNames;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder assigneeWildcardId(final GitLabGroupWorkItemsListWorkItemsAssigneeWildcardId assigneeWildcardId) {
        this.assigneeWildcardId = assigneeWildcardId;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder milestoneTitle(final List<String> milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder milestoneWildcardId(final GitLabGroupWorkItemsListWorkItemsMilestoneWildcardId milestoneWildcardId) {
        this.milestoneWildcardId = milestoneWildcardId;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder closedBefore(final Instant closedBefore) {
        this.closedBefore = closedBefore;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder closedAfter(final Instant closedAfter) {
        this.closedAfter = closedAfter;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder dueBefore(final Instant dueBefore) {
        this.dueBefore = dueBefore;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder dueAfter(final Instant dueAfter) {
        this.dueAfter = dueAfter;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder relativeDateFiltersCreatedAfterAmount(final Integer relativeDateFiltersCreatedAfterAmount) {
        this.relativeDateFiltersCreatedAfterAmount = relativeDateFiltersCreatedAfterAmount;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder relativeDateFiltersCreatedAfterUnit(final GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersCreatedAfterUnit relativeDateFiltersCreatedAfterUnit) {
        this.relativeDateFiltersCreatedAfterUnit = relativeDateFiltersCreatedAfterUnit;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder relativeDateFiltersCreatedBeforeAmount(final Integer relativeDateFiltersCreatedBeforeAmount) {
        this.relativeDateFiltersCreatedBeforeAmount = relativeDateFiltersCreatedBeforeAmount;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder relativeDateFiltersCreatedBeforeUnit(final GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersCreatedBeforeUnit relativeDateFiltersCreatedBeforeUnit) {
        this.relativeDateFiltersCreatedBeforeUnit = relativeDateFiltersCreatedBeforeUnit;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder relativeDateFiltersUpdatedAfterAmount(final Integer relativeDateFiltersUpdatedAfterAmount) {
        this.relativeDateFiltersUpdatedAfterAmount = relativeDateFiltersUpdatedAfterAmount;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder relativeDateFiltersUpdatedAfterUnit(final GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersUpdatedAfterUnit relativeDateFiltersUpdatedAfterUnit) {
        this.relativeDateFiltersUpdatedAfterUnit = relativeDateFiltersUpdatedAfterUnit;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder relativeDateFiltersUpdatedBeforeAmount(final Integer relativeDateFiltersUpdatedBeforeAmount) {
        this.relativeDateFiltersUpdatedBeforeAmount = relativeDateFiltersUpdatedBeforeAmount;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder relativeDateFiltersUpdatedBeforeUnit(final GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersUpdatedBeforeUnit relativeDateFiltersUpdatedBeforeUnit) {
        this.relativeDateFiltersUpdatedBeforeUnit = relativeDateFiltersUpdatedBeforeUnit;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder relativeDateFiltersClosedAfterAmount(final Integer relativeDateFiltersClosedAfterAmount) {
        this.relativeDateFiltersClosedAfterAmount = relativeDateFiltersClosedAfterAmount;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder relativeDateFiltersClosedAfterUnit(final GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersClosedAfterUnit relativeDateFiltersClosedAfterUnit) {
        this.relativeDateFiltersClosedAfterUnit = relativeDateFiltersClosedAfterUnit;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder relativeDateFiltersClosedBeforeAmount(final Integer relativeDateFiltersClosedBeforeAmount) {
        this.relativeDateFiltersClosedBeforeAmount = relativeDateFiltersClosedBeforeAmount;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder relativeDateFiltersClosedBeforeUnit(final GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersClosedBeforeUnit relativeDateFiltersClosedBeforeUnit) {
        this.relativeDateFiltersClosedBeforeUnit = relativeDateFiltersClosedBeforeUnit;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder relativeDateFiltersDueAfterAmount(final Integer relativeDateFiltersDueAfterAmount) {
        this.relativeDateFiltersDueAfterAmount = relativeDateFiltersDueAfterAmount;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder relativeDateFiltersDueAfterUnit(final GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersDueAfterUnit relativeDateFiltersDueAfterUnit) {
        this.relativeDateFiltersDueAfterUnit = relativeDateFiltersDueAfterUnit;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder relativeDateFiltersDueBeforeAmount(final Integer relativeDateFiltersDueBeforeAmount) {
        this.relativeDateFiltersDueBeforeAmount = relativeDateFiltersDueBeforeAmount;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder relativeDateFiltersDueBeforeUnit(final GitLabGroupWorkItemsListWorkItemsRelativeDateFiltersDueBeforeUnit relativeDateFiltersDueBeforeUnit) {
        this.relativeDateFiltersDueBeforeUnit = relativeDateFiltersDueBeforeUnit;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder in(final List<GitLabGroupWorkItemsListWorkItemsIn> in) {
        this.in = in;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder timeframeStart(final LocalDate timeframeStart) {
        this.timeframeStart = timeframeStart;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder timeframeEnd(final LocalDate timeframeEnd) {
        this.timeframeEnd = timeframeEnd;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder subscribed(final GitLabGroupWorkItemsListWorkItemsSubscribed subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder parentIds(final List<Long> parentIds) {
        this.parentIds = parentIds;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder parentWildcardId(final GitLabGroupWorkItemsListWorkItemsParentWildcardId parentWildcardId) {
        this.parentWildcardId = parentWildcardId;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder includeDescendantWorkItems(final Boolean includeDescendantWorkItems) {
        this.includeDescendantWorkItems = includeDescendantWorkItems;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder releaseTag(final List<String> releaseTag) {
        this.releaseTag = releaseTag;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder releaseTagWildcardId(final GitLabGroupWorkItemsListWorkItemsReleaseTagWildcardId releaseTagWildcardId) {
        this.releaseTagWildcardId = releaseTagWildcardId;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder crmContactId(final String crmContactId) {
        this.crmContactId = crmContactId;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder crmOrganizationId(final String crmOrganizationId) {
        this.crmOrganizationId = crmOrganizationId;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder notAssigneeUsernames(final List<String> notAssigneeUsernames) {
        this.notAssigneeUsernames = notAssigneeUsernames;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder notAuthorUsername(final List<String> notAuthorUsername) {
        this.notAuthorUsername = notAuthorUsername;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder notLabelName(final List<String> notLabelName) {
        this.notLabelName = notLabelName;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder notMilestoneTitle(final List<String> notMilestoneTitle) {
        this.notMilestoneTitle = notMilestoneTitle;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder notMilestoneWildcardId(final GitLabGroupWorkItemsListWorkItemsNotMilestoneWildcardId notMilestoneWildcardId) {
        this.notMilestoneWildcardId = notMilestoneWildcardId;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder notMyReactionEmoji(final String notMyReactionEmoji) {
        this.notMyReactionEmoji = notMyReactionEmoji;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder notParentIds(final List<Long> notParentIds) {
        this.notParentIds = notParentIds;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder notReleaseTag(final List<String> notReleaseTag) {
        this.notReleaseTag = notReleaseTag;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder notWorkItemTypeIds(final List<Long> notWorkItemTypeIds) {
        this.notWorkItemTypeIds = notWorkItemTypeIds;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder notWorkItemTypeNames(final List<String> notWorkItemTypeNames) {
        this.notWorkItemTypeNames = notWorkItemTypeNames;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder notIterationId(final Long notIterationId) {
        this.notIterationId = notIterationId;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder notIterationWildcardId(final GitLabGroupWorkItemsListWorkItemsNotIterationWildcardId notIterationWildcardId) {
        this.notIterationWildcardId = notIterationWildcardId;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder notHealthStatusFilter(final List<GitLabGroupWorkItemsListWorkItemsNotHealthStatusFilter> notHealthStatusFilter) {
        this.notHealthStatusFilter = notHealthStatusFilter;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder notWeight(final String notWeight) {
        this.notWeight = notWeight;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder orAssigneeUsernames(final List<String> orAssigneeUsernames) {
        this.orAssigneeUsernames = orAssigneeUsernames;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder orAuthorUsernames(final List<String> orAuthorUsernames) {
        this.orAuthorUsernames = orAuthorUsernames;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder orLabelNames(final List<String> orLabelNames) {
        this.orLabelNames = orLabelNames;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder iterationId(final Long iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder iterationWildcardId(final GitLabGroupWorkItemsListWorkItemsIterationWildcardId iterationWildcardId) {
        this.iterationWildcardId = iterationWildcardId;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder iterationCadenceId(final List<Long> iterationCadenceId) {
        this.iterationCadenceId = iterationCadenceId;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder healthStatusFilter(final List<GitLabGroupWorkItemsListWorkItemsHealthStatusFilter> healthStatusFilter) {
        this.healthStatusFilter = healthStatusFilter;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder weight(final String weight) {
        this.weight = weight;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder weightWildcardId(final GitLabGroupWorkItemsListWorkItemsWeightWildcardId weightWildcardId) {
        this.weightWildcardId = weightWildcardId;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder customFieldCustomFieldId(final Long customFieldCustomFieldId) {
        this.customFieldCustomFieldId = customFieldCustomFieldId;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder customFieldCustomFieldName(final String customFieldCustomFieldName) {
        this.customFieldCustomFieldName = customFieldCustomFieldName;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder customFieldSelectedOptionIds(final List<Long> customFieldSelectedOptionIds) {
        this.customFieldSelectedOptionIds = customFieldSelectedOptionIds;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder customFieldSelectedOptionValues(final List<String> customFieldSelectedOptionValues) {
        this.customFieldSelectedOptionValues = customFieldSelectedOptionValues;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder statusId(final Long statusId) {
        this.statusId = statusId;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder statusName(final String statusName) {
        this.statusName = statusName;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder verificationStatusWidgetVerificationStatus(final GitLabGroupWorkItemsListWorkItemsVerificationStatusWidgetVerificationStatus verificationStatusWidgetVerificationStatus) {
        this.verificationStatusWidgetVerificationStatus = verificationStatusWidgetVerificationStatus;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder progressWidgetGreaterThanOrEqualTo(final Integer progressWidgetGreaterThanOrEqualTo) {
        this.progressWidgetGreaterThanOrEqualTo = progressWidgetGreaterThanOrEqualTo;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder progressWidgetLessThanOrEqualTo(final Integer progressWidgetLessThanOrEqualTo) {
        this.progressWidgetLessThanOrEqualTo = progressWidgetLessThanOrEqualTo;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder orderBy(final GitLabGroupWorkItemsListWorkItemsOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder sort(final GitLabGroupWorkItemsListWorkItemsSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder fields(final String fields) {
        this.fields = fields;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder features(final String features) {
        this.features = features;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder includeAncestors(final Boolean includeAncestors) {
        this.includeAncestors = includeAncestors;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder includeDescendants(final Boolean includeDescendants) {
        this.includeDescendants = includeDescendants;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilterBuilder includeArchived(final Boolean includeArchived) {
        this.includeArchived = includeArchived;
        return this;
    }

    public GitLabGroupWorkItemsListWorkItemsFilter build() {
        return new GitLabGroupWorkItemsListWorkItemsFilter(cursor, ids, iids, state, workItemTypeIds, workItemTypeNames, authorUsername, assigneeUsernames, assigneeWildcardId, labelName, milestoneTitle, milestoneWildcardId, myReactionEmoji, createdBefore, createdAfter, updatedBefore, updatedAfter, closedBefore, closedAfter, dueBefore, dueAfter, relativeDateFiltersCreatedAfterAmount, relativeDateFiltersCreatedAfterUnit, relativeDateFiltersCreatedBeforeAmount, relativeDateFiltersCreatedBeforeUnit, relativeDateFiltersUpdatedAfterAmount, relativeDateFiltersUpdatedAfterUnit, relativeDateFiltersUpdatedBeforeAmount, relativeDateFiltersUpdatedBeforeUnit, relativeDateFiltersClosedAfterAmount, relativeDateFiltersClosedAfterUnit, relativeDateFiltersClosedBeforeAmount, relativeDateFiltersClosedBeforeUnit, relativeDateFiltersDueAfterAmount, relativeDateFiltersDueAfterUnit, relativeDateFiltersDueBeforeAmount, relativeDateFiltersDueBeforeUnit, search, in, timeframeStart, timeframeEnd, confidential, subscribed, parentIds, parentWildcardId, includeDescendantWorkItems, releaseTag, releaseTagWildcardId, crmContactId, crmOrganizationId, notAssigneeUsernames, notAuthorUsername, notLabelName, notMilestoneTitle, notMilestoneWildcardId, notMyReactionEmoji, notParentIds, notReleaseTag, notWorkItemTypeIds, notWorkItemTypeNames, notIterationId, notIterationWildcardId, notHealthStatusFilter, notWeight, orAssigneeUsernames, orAuthorUsernames, orLabelNames, iterationId, iterationWildcardId, iterationCadenceId, healthStatusFilter, weight, weightWildcardId, customFieldCustomFieldId, customFieldCustomFieldName, customFieldSelectedOptionIds, customFieldSelectedOptionValues, statusId, statusName, verificationStatusWidgetVerificationStatus, progressWidgetGreaterThanOrEqualTo, progressWidgetLessThanOrEqualTo, orderBy, sort, fields, features, includeAncestors, includeDescendants, includeArchived);
    }
}
