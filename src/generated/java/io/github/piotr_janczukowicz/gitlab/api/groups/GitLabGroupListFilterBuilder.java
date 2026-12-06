package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabGroupListFilterBuilder {

    private Boolean statistics;
    private Boolean archived;
    private List<Integer> skipGroups;
    private Boolean allAvailable;
    private GitLabVisibility visibility;
    private String search;
    private Boolean owned;
    private GitLabGroupListMinAccessLevel minAccessLevel;
    private Boolean topLevelOnly;
    private LocalDate markedForDeletionOn;
    private Boolean active;
    private String repositoryStorage;
    private Boolean withCustomAttributes;
    private Map<String, Object> customAttributes;

    private GitLabGroupListFilterBuilder() {}

    public static GitLabGroupListFilterBuilder builder() {
        return new GitLabGroupListFilterBuilder();
    }

    public static GitLabGroupListFilterBuilder builder(final GitLabGroupListFilter from) {
        return new GitLabGroupListFilterBuilder()
                .statistics(from.statistics())
                .archived(from.archived())
                .skipGroups(from.skipGroups())
                .allAvailable(from.allAvailable())
                .visibility(from.visibility())
                .search(from.search())
                .owned(from.owned())
                .minAccessLevel(from.minAccessLevel())
                .topLevelOnly(from.topLevelOnly())
                .markedForDeletionOn(from.markedForDeletionOn())
                .active(from.active())
                .repositoryStorage(from.repositoryStorage())
                .withCustomAttributes(from.withCustomAttributes())
                .customAttributes(from.customAttributes());
    }

    public GitLabGroupListFilterBuilder statistics(final Boolean statistics) {
        this.statistics = statistics;
        return this;
    }

    public GitLabGroupListFilterBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitLabGroupListFilterBuilder skipGroups(final List<Integer> skipGroups) {
        this.skipGroups = skipGroups;
        return this;
    }

    public GitLabGroupListFilterBuilder allAvailable(final Boolean allAvailable) {
        this.allAvailable = allAvailable;
        return this;
    }

    public GitLabGroupListFilterBuilder visibility(final GitLabVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabGroupListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupListFilterBuilder owned(final Boolean owned) {
        this.owned = owned;
        return this;
    }

    public GitLabGroupListFilterBuilder minAccessLevel(final GitLabGroupListMinAccessLevel minAccessLevel) {
        this.minAccessLevel = minAccessLevel;
        return this;
    }

    public GitLabGroupListFilterBuilder topLevelOnly(final Boolean topLevelOnly) {
        this.topLevelOnly = topLevelOnly;
        return this;
    }

    public GitLabGroupListFilterBuilder markedForDeletionOn(final LocalDate markedForDeletionOn) {
        this.markedForDeletionOn = markedForDeletionOn;
        return this;
    }

    public GitLabGroupListFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabGroupListFilterBuilder repositoryStorage(final String repositoryStorage) {
        this.repositoryStorage = repositoryStorage;
        return this;
    }

    public GitLabGroupListFilterBuilder withCustomAttributes(final Boolean withCustomAttributes) {
        this.withCustomAttributes = withCustomAttributes;
        return this;
    }

    public GitLabGroupListFilterBuilder customAttributes(final Map<String, Object> customAttributes) {
        this.customAttributes = customAttributes;
        return this;
    }

    public GitLabGroupListFilter build() {
        return new GitLabGroupListFilter(statistics, archived, skipGroups, allAvailable, visibility, search, owned, minAccessLevel, topLevelOnly, markedForDeletionOn, active, repositoryStorage, withCustomAttributes, customAttributes);
    }
}
