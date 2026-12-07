package io.github.piotr_janczukowicz.gitlab.api.workitems;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;

@Generated
public final class GitLabProjectWorkItemsListWorkItemsFilterBuilder {

    private String cursor;
    private List<Long> ids;
    private List<String> iids;
    private GitLabProjectWorkItemsListWorkItemsState state;
    private List<Long> workItemTypeIds;
    private List<String> workItemTypeNames;
    private String authorUsername;
    private List<String> assigneeUsernames;
    private GitLabProjectWorkItemsListWorkItemsAssigneeWildcardId assigneeWildcardId;
    private List<String> labelName;
    private List<String> milestoneTitle;
    private GitLabProjectWorkItemsListWorkItemsMilestoneWildcardId milestoneWildcardId;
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
    private GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersCreatedAfterUnit relativeDateFiltersCreatedAfterUnit;
    private Integer relativeDateFiltersCreatedBeforeAmount;
    private GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersCreatedBeforeUnit relativeDateFiltersCreatedBeforeUnit;
    private Integer relativeDateFiltersUpdatedAfterAmount;
    private GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersUpdatedAfterUnit relativeDateFiltersUpdatedAfterUnit;
    private Integer relativeDateFiltersUpdatedBeforeAmount;
    private GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersUpdatedBeforeUnit relativeDateFiltersUpdatedBeforeUnit;
    private Integer relativeDateFiltersClosedAfterAmount;
    private GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersClosedAfterUnit relativeDateFiltersClosedAfterUnit;
    private Integer relativeDateFiltersClosedBeforeAmount;
    private GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersClosedBeforeUnit relativeDateFiltersClosedBeforeUnit;
    private Integer relativeDateFiltersDueAfterAmount;
    private GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersDueAfterUnit relativeDateFiltersDueAfterUnit;
    private Integer relativeDateFiltersDueBeforeAmount;
    private GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersDueBeforeUnit relativeDateFiltersDueBeforeUnit;
    private String search;
    private List<GitLabProjectWorkItemsListWorkItemsIn> in;
    private LocalDate timeframeStart;
    private LocalDate timeframeEnd;
    private Boolean confidential;
    private GitLabProjectWorkItemsListWorkItemsSubscribed subscribed;
    private List<Long> parentIds;
    private GitLabProjectWorkItemsListWorkItemsParentWildcardId parentWildcardId;
    private Boolean includeDescendantWorkItems;
    private List<String> releaseTag;
    private GitLabProjectWorkItemsListWorkItemsReleaseTagWildcardId releaseTagWildcardId;
    private String crmContactId;
    private String crmOrganizationId;
    private List<String> notAssigneeUsernames;
    private List<String> notAuthorUsername;
    private List<String> notLabelName;
    private List<String> notMilestoneTitle;
    private GitLabProjectWorkItemsListWorkItemsNotMilestoneWildcardId notMilestoneWildcardId;
    private String notMyReactionEmoji;
    private List<Long> notParentIds;
    private List<String> notReleaseTag;
    private List<Long> notWorkItemTypeIds;
    private List<String> notWorkItemTypeNames;
    private Long notIterationId;
    private GitLabProjectWorkItemsListWorkItemsNotIterationWildcardId notIterationWildcardId;
    private List<GitLabProjectWorkItemsListWorkItemsNotHealthStatusFilter> notHealthStatusFilter;
    private String notWeight;
    private List<String> orAssigneeUsernames;
    private List<String> orAuthorUsernames;
    private List<String> orLabelNames;
    private Long iterationId;
    private GitLabProjectWorkItemsListWorkItemsIterationWildcardId iterationWildcardId;
    private List<Long> iterationCadenceId;
    private List<GitLabProjectWorkItemsListWorkItemsHealthStatusFilter> healthStatusFilter;
    private String weight;
    private GitLabProjectWorkItemsListWorkItemsWeightWildcardId weightWildcardId;
    private Long customFieldCustomFieldId;
    private String customFieldCustomFieldName;
    private List<Long> customFieldSelectedOptionIds;
    private List<String> customFieldSelectedOptionValues;
    private Long statusId;
    private String statusName;
    private GitLabProjectWorkItemsListWorkItemsVerificationStatusWidgetVerificationStatus verificationStatusWidgetVerificationStatus;
    private Integer progressWidgetGreaterThanOrEqualTo;
    private Integer progressWidgetLessThanOrEqualTo;
    private GitLabProjectWorkItemsListWorkItemsOrderBy orderBy;
    private GitLabProjectWorkItemsListWorkItemsSort sort;
    private String fields;
    private String features;

    private GitLabProjectWorkItemsListWorkItemsFilterBuilder() {}

    public static GitLabProjectWorkItemsListWorkItemsFilterBuilder builder() {
        return new GitLabProjectWorkItemsListWorkItemsFilterBuilder();
    }

    public static GitLabProjectWorkItemsListWorkItemsFilterBuilder builder(final GitLabProjectWorkItemsListWorkItemsFilter from) {
        return new GitLabProjectWorkItemsListWorkItemsFilterBuilder()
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
                .features(from.features());
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder ids(final List<Long> ids) {
        this.ids = ids;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder iids(final List<String> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder state(final GitLabProjectWorkItemsListWorkItemsState state) {
        this.state = state;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder workItemTypeIds(final List<Long> workItemTypeIds) {
        this.workItemTypeIds = workItemTypeIds;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder workItemTypeNames(final List<String> workItemTypeNames) {
        this.workItemTypeNames = workItemTypeNames;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder assigneeUsernames(final List<String> assigneeUsernames) {
        this.assigneeUsernames = assigneeUsernames;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder assigneeWildcardId(final GitLabProjectWorkItemsListWorkItemsAssigneeWildcardId assigneeWildcardId) {
        this.assigneeWildcardId = assigneeWildcardId;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder labelName(final List<String> labelName) {
        this.labelName = labelName;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder milestoneTitle(final List<String> milestoneTitle) {
        this.milestoneTitle = milestoneTitle;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder milestoneWildcardId(final GitLabProjectWorkItemsListWorkItemsMilestoneWildcardId milestoneWildcardId) {
        this.milestoneWildcardId = milestoneWildcardId;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder closedBefore(final Instant closedBefore) {
        this.closedBefore = closedBefore;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder closedAfter(final Instant closedAfter) {
        this.closedAfter = closedAfter;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder dueBefore(final Instant dueBefore) {
        this.dueBefore = dueBefore;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder dueAfter(final Instant dueAfter) {
        this.dueAfter = dueAfter;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder relativeDateFiltersCreatedAfterAmount(final Integer relativeDateFiltersCreatedAfterAmount) {
        this.relativeDateFiltersCreatedAfterAmount = relativeDateFiltersCreatedAfterAmount;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder relativeDateFiltersCreatedAfterUnit(final GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersCreatedAfterUnit relativeDateFiltersCreatedAfterUnit) {
        this.relativeDateFiltersCreatedAfterUnit = relativeDateFiltersCreatedAfterUnit;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder relativeDateFiltersCreatedBeforeAmount(final Integer relativeDateFiltersCreatedBeforeAmount) {
        this.relativeDateFiltersCreatedBeforeAmount = relativeDateFiltersCreatedBeforeAmount;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder relativeDateFiltersCreatedBeforeUnit(final GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersCreatedBeforeUnit relativeDateFiltersCreatedBeforeUnit) {
        this.relativeDateFiltersCreatedBeforeUnit = relativeDateFiltersCreatedBeforeUnit;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder relativeDateFiltersUpdatedAfterAmount(final Integer relativeDateFiltersUpdatedAfterAmount) {
        this.relativeDateFiltersUpdatedAfterAmount = relativeDateFiltersUpdatedAfterAmount;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder relativeDateFiltersUpdatedAfterUnit(final GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersUpdatedAfterUnit relativeDateFiltersUpdatedAfterUnit) {
        this.relativeDateFiltersUpdatedAfterUnit = relativeDateFiltersUpdatedAfterUnit;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder relativeDateFiltersUpdatedBeforeAmount(final Integer relativeDateFiltersUpdatedBeforeAmount) {
        this.relativeDateFiltersUpdatedBeforeAmount = relativeDateFiltersUpdatedBeforeAmount;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder relativeDateFiltersUpdatedBeforeUnit(final GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersUpdatedBeforeUnit relativeDateFiltersUpdatedBeforeUnit) {
        this.relativeDateFiltersUpdatedBeforeUnit = relativeDateFiltersUpdatedBeforeUnit;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder relativeDateFiltersClosedAfterAmount(final Integer relativeDateFiltersClosedAfterAmount) {
        this.relativeDateFiltersClosedAfterAmount = relativeDateFiltersClosedAfterAmount;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder relativeDateFiltersClosedAfterUnit(final GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersClosedAfterUnit relativeDateFiltersClosedAfterUnit) {
        this.relativeDateFiltersClosedAfterUnit = relativeDateFiltersClosedAfterUnit;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder relativeDateFiltersClosedBeforeAmount(final Integer relativeDateFiltersClosedBeforeAmount) {
        this.relativeDateFiltersClosedBeforeAmount = relativeDateFiltersClosedBeforeAmount;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder relativeDateFiltersClosedBeforeUnit(final GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersClosedBeforeUnit relativeDateFiltersClosedBeforeUnit) {
        this.relativeDateFiltersClosedBeforeUnit = relativeDateFiltersClosedBeforeUnit;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder relativeDateFiltersDueAfterAmount(final Integer relativeDateFiltersDueAfterAmount) {
        this.relativeDateFiltersDueAfterAmount = relativeDateFiltersDueAfterAmount;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder relativeDateFiltersDueAfterUnit(final GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersDueAfterUnit relativeDateFiltersDueAfterUnit) {
        this.relativeDateFiltersDueAfterUnit = relativeDateFiltersDueAfterUnit;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder relativeDateFiltersDueBeforeAmount(final Integer relativeDateFiltersDueBeforeAmount) {
        this.relativeDateFiltersDueBeforeAmount = relativeDateFiltersDueBeforeAmount;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder relativeDateFiltersDueBeforeUnit(final GitLabProjectWorkItemsListWorkItemsRelativeDateFiltersDueBeforeUnit relativeDateFiltersDueBeforeUnit) {
        this.relativeDateFiltersDueBeforeUnit = relativeDateFiltersDueBeforeUnit;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder in(final List<GitLabProjectWorkItemsListWorkItemsIn> in) {
        this.in = in;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder timeframeStart(final LocalDate timeframeStart) {
        this.timeframeStart = timeframeStart;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder timeframeEnd(final LocalDate timeframeEnd) {
        this.timeframeEnd = timeframeEnd;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder subscribed(final GitLabProjectWorkItemsListWorkItemsSubscribed subscribed) {
        this.subscribed = subscribed;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder parentIds(final List<Long> parentIds) {
        this.parentIds = parentIds;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder parentWildcardId(final GitLabProjectWorkItemsListWorkItemsParentWildcardId parentWildcardId) {
        this.parentWildcardId = parentWildcardId;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder includeDescendantWorkItems(final Boolean includeDescendantWorkItems) {
        this.includeDescendantWorkItems = includeDescendantWorkItems;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder releaseTag(final List<String> releaseTag) {
        this.releaseTag = releaseTag;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder releaseTagWildcardId(final GitLabProjectWorkItemsListWorkItemsReleaseTagWildcardId releaseTagWildcardId) {
        this.releaseTagWildcardId = releaseTagWildcardId;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder crmContactId(final String crmContactId) {
        this.crmContactId = crmContactId;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder crmOrganizationId(final String crmOrganizationId) {
        this.crmOrganizationId = crmOrganizationId;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder notAssigneeUsernames(final List<String> notAssigneeUsernames) {
        this.notAssigneeUsernames = notAssigneeUsernames;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder notAuthorUsername(final List<String> notAuthorUsername) {
        this.notAuthorUsername = notAuthorUsername;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder notLabelName(final List<String> notLabelName) {
        this.notLabelName = notLabelName;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder notMilestoneTitle(final List<String> notMilestoneTitle) {
        this.notMilestoneTitle = notMilestoneTitle;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder notMilestoneWildcardId(final GitLabProjectWorkItemsListWorkItemsNotMilestoneWildcardId notMilestoneWildcardId) {
        this.notMilestoneWildcardId = notMilestoneWildcardId;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder notMyReactionEmoji(final String notMyReactionEmoji) {
        this.notMyReactionEmoji = notMyReactionEmoji;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder notParentIds(final List<Long> notParentIds) {
        this.notParentIds = notParentIds;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder notReleaseTag(final List<String> notReleaseTag) {
        this.notReleaseTag = notReleaseTag;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder notWorkItemTypeIds(final List<Long> notWorkItemTypeIds) {
        this.notWorkItemTypeIds = notWorkItemTypeIds;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder notWorkItemTypeNames(final List<String> notWorkItemTypeNames) {
        this.notWorkItemTypeNames = notWorkItemTypeNames;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder notIterationId(final Long notIterationId) {
        this.notIterationId = notIterationId;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder notIterationWildcardId(final GitLabProjectWorkItemsListWorkItemsNotIterationWildcardId notIterationWildcardId) {
        this.notIterationWildcardId = notIterationWildcardId;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder notHealthStatusFilter(final List<GitLabProjectWorkItemsListWorkItemsNotHealthStatusFilter> notHealthStatusFilter) {
        this.notHealthStatusFilter = notHealthStatusFilter;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder notWeight(final String notWeight) {
        this.notWeight = notWeight;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder orAssigneeUsernames(final List<String> orAssigneeUsernames) {
        this.orAssigneeUsernames = orAssigneeUsernames;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder orAuthorUsernames(final List<String> orAuthorUsernames) {
        this.orAuthorUsernames = orAuthorUsernames;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder orLabelNames(final List<String> orLabelNames) {
        this.orLabelNames = orLabelNames;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder iterationId(final Long iterationId) {
        this.iterationId = iterationId;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder iterationWildcardId(final GitLabProjectWorkItemsListWorkItemsIterationWildcardId iterationWildcardId) {
        this.iterationWildcardId = iterationWildcardId;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder iterationCadenceId(final List<Long> iterationCadenceId) {
        this.iterationCadenceId = iterationCadenceId;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder healthStatusFilter(final List<GitLabProjectWorkItemsListWorkItemsHealthStatusFilter> healthStatusFilter) {
        this.healthStatusFilter = healthStatusFilter;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder weight(final String weight) {
        this.weight = weight;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder weightWildcardId(final GitLabProjectWorkItemsListWorkItemsWeightWildcardId weightWildcardId) {
        this.weightWildcardId = weightWildcardId;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder customFieldCustomFieldId(final Long customFieldCustomFieldId) {
        this.customFieldCustomFieldId = customFieldCustomFieldId;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder customFieldCustomFieldName(final String customFieldCustomFieldName) {
        this.customFieldCustomFieldName = customFieldCustomFieldName;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder customFieldSelectedOptionIds(final List<Long> customFieldSelectedOptionIds) {
        this.customFieldSelectedOptionIds = customFieldSelectedOptionIds;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder customFieldSelectedOptionValues(final List<String> customFieldSelectedOptionValues) {
        this.customFieldSelectedOptionValues = customFieldSelectedOptionValues;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder statusId(final Long statusId) {
        this.statusId = statusId;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder statusName(final String statusName) {
        this.statusName = statusName;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder verificationStatusWidgetVerificationStatus(final GitLabProjectWorkItemsListWorkItemsVerificationStatusWidgetVerificationStatus verificationStatusWidgetVerificationStatus) {
        this.verificationStatusWidgetVerificationStatus = verificationStatusWidgetVerificationStatus;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder progressWidgetGreaterThanOrEqualTo(final Integer progressWidgetGreaterThanOrEqualTo) {
        this.progressWidgetGreaterThanOrEqualTo = progressWidgetGreaterThanOrEqualTo;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder progressWidgetLessThanOrEqualTo(final Integer progressWidgetLessThanOrEqualTo) {
        this.progressWidgetLessThanOrEqualTo = progressWidgetLessThanOrEqualTo;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder orderBy(final GitLabProjectWorkItemsListWorkItemsOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder sort(final GitLabProjectWorkItemsListWorkItemsSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder fields(final String fields) {
        this.fields = fields;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilterBuilder features(final String features) {
        this.features = features;
        return this;
    }

    public GitLabProjectWorkItemsListWorkItemsFilter build() {
        return new GitLabProjectWorkItemsListWorkItemsFilter(cursor, ids, iids, state, workItemTypeIds, workItemTypeNames, authorUsername, assigneeUsernames, assigneeWildcardId, labelName, milestoneTitle, milestoneWildcardId, myReactionEmoji, createdBefore, createdAfter, updatedBefore, updatedAfter, closedBefore, closedAfter, dueBefore, dueAfter, relativeDateFiltersCreatedAfterAmount, relativeDateFiltersCreatedAfterUnit, relativeDateFiltersCreatedBeforeAmount, relativeDateFiltersCreatedBeforeUnit, relativeDateFiltersUpdatedAfterAmount, relativeDateFiltersUpdatedAfterUnit, relativeDateFiltersUpdatedBeforeAmount, relativeDateFiltersUpdatedBeforeUnit, relativeDateFiltersClosedAfterAmount, relativeDateFiltersClosedAfterUnit, relativeDateFiltersClosedBeforeAmount, relativeDateFiltersClosedBeforeUnit, relativeDateFiltersDueAfterAmount, relativeDateFiltersDueAfterUnit, relativeDateFiltersDueBeforeAmount, relativeDateFiltersDueBeforeUnit, search, in, timeframeStart, timeframeEnd, confidential, subscribed, parentIds, parentWildcardId, includeDescendantWorkItems, releaseTag, releaseTagWildcardId, crmContactId, crmOrganizationId, notAssigneeUsernames, notAuthorUsername, notLabelName, notMilestoneTitle, notMilestoneWildcardId, notMyReactionEmoji, notParentIds, notReleaseTag, notWorkItemTypeIds, notWorkItemTypeNames, notIterationId, notIterationWildcardId, notHealthStatusFilter, notWeight, orAssigneeUsernames, orAuthorUsernames, orLabelNames, iterationId, iterationWildcardId, iterationCadenceId, healthStatusFilter, weight, weightWildcardId, customFieldCustomFieldId, customFieldCustomFieldName, customFieldSelectedOptionIds, customFieldSelectedOptionValues, statusId, statusName, verificationStatusWidgetVerificationStatus, progressWidgetGreaterThanOrEqualTo, progressWidgetLessThanOrEqualTo, orderBy, sort, fields, features);
    }
}
