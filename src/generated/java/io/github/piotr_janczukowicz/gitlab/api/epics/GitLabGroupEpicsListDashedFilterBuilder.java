package io.github.piotr_janczukowicz.gitlab.api.epics;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabGroupEpicsListDashedFilterBuilder {

    private GitLabGroupEpicsListDashedOrderBy orderBy;
    private GitLabGroupEpicsListDashedSort sort;
    private String search;
    private GitLabGroupEpicsListDashedState state;
    private Long authorId;
    private String authorUsername;
    private List<String> labels;
    private Boolean withLabelsDetails;
    private Instant createdAfter;
    private Instant createdBefore;
    private Instant updatedAfter;
    private Instant updatedBefore;
    private Boolean includeAncestorGroups;
    private Boolean includeDescendantGroups;
    private String myReactionEmoji;
    private Boolean confidential;
    private List<String> notLabels;
    private Long notAuthorId;
    private String notAuthorUsername;

    private GitLabGroupEpicsListDashedFilterBuilder() {}

    public static GitLabGroupEpicsListDashedFilterBuilder builder() {
        return new GitLabGroupEpicsListDashedFilterBuilder();
    }

    public static GitLabGroupEpicsListDashedFilterBuilder builder(final GitLabGroupEpicsListDashedFilter from) {
        return new GitLabGroupEpicsListDashedFilterBuilder()
                .orderBy(from.orderBy())
                .sort(from.sort())
                .search(from.search())
                .state(from.state())
                .authorId(from.authorId())
                .authorUsername(from.authorUsername())
                .labels(from.labels())
                .withLabelsDetails(from.withLabelsDetails())
                .createdAfter(from.createdAfter())
                .createdBefore(from.createdBefore())
                .updatedAfter(from.updatedAfter())
                .updatedBefore(from.updatedBefore())
                .includeAncestorGroups(from.includeAncestorGroups())
                .includeDescendantGroups(from.includeDescendantGroups())
                .myReactionEmoji(from.myReactionEmoji())
                .confidential(from.confidential())
                .notLabels(from.notLabels())
                .notAuthorId(from.notAuthorId())
                .notAuthorUsername(from.notAuthorUsername());
    }

    public GitLabGroupEpicsListDashedFilterBuilder orderBy(final GitLabGroupEpicsListDashedOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabGroupEpicsListDashedFilterBuilder sort(final GitLabGroupEpicsListDashedSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupEpicsListDashedFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupEpicsListDashedFilterBuilder state(final GitLabGroupEpicsListDashedState state) {
        this.state = state;
        return this;
    }

    public GitLabGroupEpicsListDashedFilterBuilder authorId(final Long authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabGroupEpicsListDashedFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabGroupEpicsListDashedFilterBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabGroupEpicsListDashedFilterBuilder withLabelsDetails(final Boolean withLabelsDetails) {
        this.withLabelsDetails = withLabelsDetails;
        return this;
    }

    public GitLabGroupEpicsListDashedFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabGroupEpicsListDashedFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabGroupEpicsListDashedFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabGroupEpicsListDashedFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabGroupEpicsListDashedFilterBuilder includeAncestorGroups(final Boolean includeAncestorGroups) {
        this.includeAncestorGroups = includeAncestorGroups;
        return this;
    }

    public GitLabGroupEpicsListDashedFilterBuilder includeDescendantGroups(final Boolean includeDescendantGroups) {
        this.includeDescendantGroups = includeDescendantGroups;
        return this;
    }

    public GitLabGroupEpicsListDashedFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabGroupEpicsListDashedFilterBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabGroupEpicsListDashedFilterBuilder notLabels(final List<String> notLabels) {
        this.notLabels = notLabels;
        return this;
    }

    public GitLabGroupEpicsListDashedFilterBuilder notAuthorId(final Long notAuthorId) {
        this.notAuthorId = notAuthorId;
        return this;
    }

    public GitLabGroupEpicsListDashedFilterBuilder notAuthorUsername(final String notAuthorUsername) {
        this.notAuthorUsername = notAuthorUsername;
        return this;
    }

    public GitLabGroupEpicsListDashedFilter build() {
        return new GitLabGroupEpicsListDashedFilter(orderBy, sort, search, state, authorId, authorUsername, labels, withLabelsDetails, createdAfter, createdBefore, updatedAfter, updatedBefore, includeAncestorGroups, includeDescendantGroups, myReactionEmoji, confidential, notLabels, notAuthorId, notAuthorUsername);
    }
}
