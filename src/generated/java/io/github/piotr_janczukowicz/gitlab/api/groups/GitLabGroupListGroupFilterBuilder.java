package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabGroupListGroupFilterBuilder {

    private Boolean statistics;
    private Boolean archived;
    private List<Integer> skipGroups;
    private Boolean allAvailable;
    private GitLabVisibility visibility;
    private String search;
    private Boolean owned;
    private GitLabGroupListGroupOrderBy orderBy;
    private GitLabGroupListGroupSort sort;
    private GitLabGroupListGroupMinAccessLevel minAccessLevel;
    private Boolean topLevelOnly;
    private LocalDate markedForDeletionOn;
    private Boolean active;
    private String repositoryStorage;
    private Boolean withCustomAttributes;
    private Map<String, Object> customAttributes;

    private GitLabGroupListGroupFilterBuilder() {}

    public static GitLabGroupListGroupFilterBuilder builder() {
        return new GitLabGroupListGroupFilterBuilder();
    }

    public static GitLabGroupListGroupFilterBuilder builder(final GitLabGroupListGroupFilter from) {
        return new GitLabGroupListGroupFilterBuilder()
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

    public GitLabGroupListGroupFilterBuilder statistics(final Boolean statistics) {
        this.statistics = statistics;
        return this;
    }

    public GitLabGroupListGroupFilterBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitLabGroupListGroupFilterBuilder skipGroups(final List<Integer> skipGroups) {
        this.skipGroups = skipGroups;
        return this;
    }

    public GitLabGroupListGroupFilterBuilder allAvailable(final Boolean allAvailable) {
        this.allAvailable = allAvailable;
        return this;
    }

    public GitLabGroupListGroupFilterBuilder visibility(final GitLabVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabGroupListGroupFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupListGroupFilterBuilder owned(final Boolean owned) {
        this.owned = owned;
        return this;
    }

    public GitLabGroupListGroupFilterBuilder orderBy(final GitLabGroupListGroupOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabGroupListGroupFilterBuilder sort(final GitLabGroupListGroupSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupListGroupFilterBuilder minAccessLevel(final GitLabGroupListGroupMinAccessLevel minAccessLevel) {
        this.minAccessLevel = minAccessLevel;
        return this;
    }

    public GitLabGroupListGroupFilterBuilder topLevelOnly(final Boolean topLevelOnly) {
        this.topLevelOnly = topLevelOnly;
        return this;
    }

    public GitLabGroupListGroupFilterBuilder markedForDeletionOn(final LocalDate markedForDeletionOn) {
        this.markedForDeletionOn = markedForDeletionOn;
        return this;
    }

    public GitLabGroupListGroupFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabGroupListGroupFilterBuilder repositoryStorage(final String repositoryStorage) {
        this.repositoryStorage = repositoryStorage;
        return this;
    }

    public GitLabGroupListGroupFilterBuilder withCustomAttributes(final Boolean withCustomAttributes) {
        this.withCustomAttributes = withCustomAttributes;
        return this;
    }

    public GitLabGroupListGroupFilterBuilder customAttributes(final Map<String, Object> customAttributes) {
        this.customAttributes = customAttributes;
        return this;
    }

    public GitLabGroupListGroupFilter build() {
        return new GitLabGroupListGroupFilter(statistics, archived, skipGroups, allAvailable, visibility, search, owned, orderBy, sort, minAccessLevel, topLevelOnly, markedForDeletionOn, active, repositoryStorage, withCustomAttributes, customAttributes);
    }
}
