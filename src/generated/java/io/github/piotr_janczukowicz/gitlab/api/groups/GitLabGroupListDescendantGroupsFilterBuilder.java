package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabGroupListDescendantGroupsFilterBuilder {

    private Boolean statistics;
    private Boolean archived;
    private List<Integer> skipGroups;
    private Boolean allAvailable;
    private GitLabVisibility visibility;
    private String search;
    private Boolean owned;
    private GitLabGroupListDescendantGroupsOrderBy orderBy;
    private GitLabGroupListDescendantGroupsSort sort;
    private GitLabGroupListDescendantGroupsMinAccessLevel minAccessLevel;
    private Boolean topLevelOnly;
    private LocalDate markedForDeletionOn;
    private Boolean active;
    private String repositoryStorage;
    private Boolean withCustomAttributes;
    private Map<String, Object> customAttributes;

    private GitLabGroupListDescendantGroupsFilterBuilder() {}

    public static GitLabGroupListDescendantGroupsFilterBuilder builder() {
        return new GitLabGroupListDescendantGroupsFilterBuilder();
    }

    public static GitLabGroupListDescendantGroupsFilterBuilder builder(final GitLabGroupListDescendantGroupsFilter from) {
        return new GitLabGroupListDescendantGroupsFilterBuilder()
                .statistics(from.statistics())
                .archived(from.archived())
                .skipGroups(from.skipGroups())
                .allAvailable(from.allAvailable())
                .visibility(from.visibility())
                .search(from.search())
                .owned(from.owned())
                .orderBy(from.orderBy())
                .sort(from.sort())
                .minAccessLevel(from.minAccessLevel())
                .topLevelOnly(from.topLevelOnly())
                .markedForDeletionOn(from.markedForDeletionOn())
                .active(from.active())
                .repositoryStorage(from.repositoryStorage())
                .withCustomAttributes(from.withCustomAttributes())
                .customAttributes(from.customAttributes());
    }

    public GitLabGroupListDescendantGroupsFilterBuilder statistics(final Boolean statistics) {
        this.statistics = statistics;
        return this;
    }

    public GitLabGroupListDescendantGroupsFilterBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitLabGroupListDescendantGroupsFilterBuilder skipGroups(final List<Integer> skipGroups) {
        this.skipGroups = skipGroups;
        return this;
    }

    public GitLabGroupListDescendantGroupsFilterBuilder allAvailable(final Boolean allAvailable) {
        this.allAvailable = allAvailable;
        return this;
    }

    public GitLabGroupListDescendantGroupsFilterBuilder visibility(final GitLabVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabGroupListDescendantGroupsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupListDescendantGroupsFilterBuilder owned(final Boolean owned) {
        this.owned = owned;
        return this;
    }

    public GitLabGroupListDescendantGroupsFilterBuilder orderBy(final GitLabGroupListDescendantGroupsOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabGroupListDescendantGroupsFilterBuilder sort(final GitLabGroupListDescendantGroupsSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupListDescendantGroupsFilterBuilder minAccessLevel(final GitLabGroupListDescendantGroupsMinAccessLevel minAccessLevel) {
        this.minAccessLevel = minAccessLevel;
        return this;
    }

    public GitLabGroupListDescendantGroupsFilterBuilder topLevelOnly(final Boolean topLevelOnly) {
        this.topLevelOnly = topLevelOnly;
        return this;
    }

    public GitLabGroupListDescendantGroupsFilterBuilder markedForDeletionOn(final LocalDate markedForDeletionOn) {
        this.markedForDeletionOn = markedForDeletionOn;
        return this;
    }

    public GitLabGroupListDescendantGroupsFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabGroupListDescendantGroupsFilterBuilder repositoryStorage(final String repositoryStorage) {
        this.repositoryStorage = repositoryStorage;
        return this;
    }

    public GitLabGroupListDescendantGroupsFilterBuilder withCustomAttributes(final Boolean withCustomAttributes) {
        this.withCustomAttributes = withCustomAttributes;
        return this;
    }

    public GitLabGroupListDescendantGroupsFilterBuilder customAttributes(final Map<String, Object> customAttributes) {
        this.customAttributes = customAttributes;
        return this;
    }

    public GitLabGroupListDescendantGroupsFilter build() {
        return new GitLabGroupListDescendantGroupsFilter(statistics, archived, skipGroups, allAvailable, visibility, search, owned, orderBy, sort, minAccessLevel, topLevelOnly, markedForDeletionOn, active, repositoryStorage, withCustomAttributes, customAttributes);
    }
}
