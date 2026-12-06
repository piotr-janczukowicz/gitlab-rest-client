package io.github.piotr_janczukowicz.gitlab.api.epics;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabGroupEpicsListFilterBuilder {

    private GitLabGroupEpicsListOrderBy orderBy;
    private GitLabGroupEpicsListSort sort;
    private String search;
    private GitLabGroupEpicsListState state;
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

    private GitLabGroupEpicsListFilterBuilder() {}

    public static GitLabGroupEpicsListFilterBuilder builder() {
        return new GitLabGroupEpicsListFilterBuilder();
    }

    public static GitLabGroupEpicsListFilterBuilder builder(final GitLabGroupEpicsListFilter from) {
        return new GitLabGroupEpicsListFilterBuilder()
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

    public GitLabGroupEpicsListFilterBuilder orderBy(final GitLabGroupEpicsListOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabGroupEpicsListFilterBuilder sort(final GitLabGroupEpicsListSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupEpicsListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupEpicsListFilterBuilder state(final GitLabGroupEpicsListState state) {
        this.state = state;
        return this;
    }

    public GitLabGroupEpicsListFilterBuilder authorId(final Long authorId) {
        this.authorId = authorId;
        return this;
    }

    public GitLabGroupEpicsListFilterBuilder authorUsername(final String authorUsername) {
        this.authorUsername = authorUsername;
        return this;
    }

    public GitLabGroupEpicsListFilterBuilder labels(final List<String> labels) {
        this.labels = labels;
        return this;
    }

    public GitLabGroupEpicsListFilterBuilder withLabelsDetails(final Boolean withLabelsDetails) {
        this.withLabelsDetails = withLabelsDetails;
        return this;
    }

    public GitLabGroupEpicsListFilterBuilder createdAfter(final Instant createdAfter) {
        this.createdAfter = createdAfter;
        return this;
    }

    public GitLabGroupEpicsListFilterBuilder createdBefore(final Instant createdBefore) {
        this.createdBefore = createdBefore;
        return this;
    }

    public GitLabGroupEpicsListFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabGroupEpicsListFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabGroupEpicsListFilterBuilder includeAncestorGroups(final Boolean includeAncestorGroups) {
        this.includeAncestorGroups = includeAncestorGroups;
        return this;
    }

    public GitLabGroupEpicsListFilterBuilder includeDescendantGroups(final Boolean includeDescendantGroups) {
        this.includeDescendantGroups = includeDescendantGroups;
        return this;
    }

    public GitLabGroupEpicsListFilterBuilder myReactionEmoji(final String myReactionEmoji) {
        this.myReactionEmoji = myReactionEmoji;
        return this;
    }

    public GitLabGroupEpicsListFilterBuilder confidential(final Boolean confidential) {
        this.confidential = confidential;
        return this;
    }

    public GitLabGroupEpicsListFilterBuilder notLabels(final List<String> notLabels) {
        this.notLabels = notLabels;
        return this;
    }

    public GitLabGroupEpicsListFilterBuilder notAuthorId(final Long notAuthorId) {
        this.notAuthorId = notAuthorId;
        return this;
    }

    public GitLabGroupEpicsListFilterBuilder notAuthorUsername(final String notAuthorUsername) {
        this.notAuthorUsername = notAuthorUsername;
        return this;
    }

    public GitLabGroupEpicsListFilter build() {
        return new GitLabGroupEpicsListFilter(orderBy, sort, search, state, authorId, authorUsername, labels, withLabelsDetails, createdAfter, createdBefore, updatedAfter, updatedBefore, includeAncestorGroups, includeDescendantGroups, myReactionEmoji, confidential, notLabels, notAuthorId, notAuthorUsername);
    }
}
