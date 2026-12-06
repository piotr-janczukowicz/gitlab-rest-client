package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabUserProjectsListFilterBuilder {

    private GitLabUserProjectsListOrderBy orderBy;
    private GitLabUserProjectsListSort sort;
    private Boolean archived;
    private GitLabVisibility visibility;
    private String search;
    private Boolean searchNamespaces;
    private Boolean owned;
    private Boolean starred;
    private Boolean imported;
    private Boolean membership;
    private Boolean withIssuesEnabled;
    private Boolean withMergeRequestsEnabled;
    private String withProgrammingLanguage;
    private GitLabUserProjectsListMinAccessLevel minAccessLevel;
    private Integer idAfter;
    private Integer idBefore;
    private Instant lastActivityAfter;
    private Instant lastActivityBefore;
    private String repositoryStorage;
    private List<String> topic;
    private Long topicId;
    private Instant updatedBefore;
    private Instant updatedAfter;
    private Boolean includePendingDelete;
    private LocalDate markedForDeletionOn;
    private Boolean active;
    private Boolean wikiChecksumFailed;
    private Boolean repositoryChecksumFailed;
    private Boolean includeHidden;
    private Boolean simple;
    private Boolean statistics;
    private Boolean withCustomAttributes;
    private Map<String, Object> customAttributes;

    private GitLabUserProjectsListFilterBuilder() {}

    public static GitLabUserProjectsListFilterBuilder builder() {
        return new GitLabUserProjectsListFilterBuilder();
    }

    public static GitLabUserProjectsListFilterBuilder builder(final GitLabUserProjectsListFilter from) {
        return new GitLabUserProjectsListFilterBuilder()
                .orderBy(from.orderBy())
                .sort(from.sort())
                .archived(from.archived())
                .visibility(from.visibility())
                .search(from.search())
                .searchNamespaces(from.searchNamespaces())
                .owned(from.owned())
                .starred(from.starred())
                .imported(from.imported())
                .membership(from.membership())
                .withIssuesEnabled(from.withIssuesEnabled())
                .withMergeRequestsEnabled(from.withMergeRequestsEnabled())
                .withProgrammingLanguage(from.withProgrammingLanguage())
                .minAccessLevel(from.minAccessLevel())
                .idAfter(from.idAfter())
                .idBefore(from.idBefore())
                .lastActivityAfter(from.lastActivityAfter())
                .lastActivityBefore(from.lastActivityBefore())
                .repositoryStorage(from.repositoryStorage())
                .topic(from.topic())
                .topicId(from.topicId())
                .updatedBefore(from.updatedBefore())
                .updatedAfter(from.updatedAfter())
                .includePendingDelete(from.includePendingDelete())
                .markedForDeletionOn(from.markedForDeletionOn())
                .active(from.active())
                .wikiChecksumFailed(from.wikiChecksumFailed())
                .repositoryChecksumFailed(from.repositoryChecksumFailed())
                .includeHidden(from.includeHidden())
                .simple(from.simple())
                .statistics(from.statistics())
                .withCustomAttributes(from.withCustomAttributes())
                .customAttributes(from.customAttributes());
    }

    public GitLabUserProjectsListFilterBuilder orderBy(final GitLabUserProjectsListOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabUserProjectsListFilterBuilder sort(final GitLabUserProjectsListSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabUserProjectsListFilterBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitLabUserProjectsListFilterBuilder visibility(final GitLabVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabUserProjectsListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabUserProjectsListFilterBuilder searchNamespaces(final Boolean searchNamespaces) {
        this.searchNamespaces = searchNamespaces;
        return this;
    }

    public GitLabUserProjectsListFilterBuilder owned(final Boolean owned) {
        this.owned = owned;
        return this;
    }

    public GitLabUserProjectsListFilterBuilder starred(final Boolean starred) {
        this.starred = starred;
        return this;
    }

    public GitLabUserProjectsListFilterBuilder imported(final Boolean imported) {
        this.imported = imported;
        return this;
    }

    public GitLabUserProjectsListFilterBuilder membership(final Boolean membership) {
        this.membership = membership;
        return this;
    }

    public GitLabUserProjectsListFilterBuilder withIssuesEnabled(final Boolean withIssuesEnabled) {
        this.withIssuesEnabled = withIssuesEnabled;
        return this;
    }

    public GitLabUserProjectsListFilterBuilder withMergeRequestsEnabled(final Boolean withMergeRequestsEnabled) {
        this.withMergeRequestsEnabled = withMergeRequestsEnabled;
        return this;
    }

    public GitLabUserProjectsListFilterBuilder withProgrammingLanguage(final String withProgrammingLanguage) {
        this.withProgrammingLanguage = withProgrammingLanguage;
        return this;
    }

    public GitLabUserProjectsListFilterBuilder minAccessLevel(final GitLabUserProjectsListMinAccessLevel minAccessLevel) {
        this.minAccessLevel = minAccessLevel;
        return this;
    }

    public GitLabUserProjectsListFilterBuilder idAfter(final Integer idAfter) {
        this.idAfter = idAfter;
        return this;
    }

    public GitLabUserProjectsListFilterBuilder idBefore(final Integer idBefore) {
        this.idBefore = idBefore;
        return this;
    }

    public GitLabUserProjectsListFilterBuilder lastActivityAfter(final Instant lastActivityAfter) {
        this.lastActivityAfter = lastActivityAfter;
        return this;
    }

    public GitLabUserProjectsListFilterBuilder lastActivityBefore(final Instant lastActivityBefore) {
        this.lastActivityBefore = lastActivityBefore;
        return this;
    }

    public GitLabUserProjectsListFilterBuilder repositoryStorage(final String repositoryStorage) {
        this.repositoryStorage = repositoryStorage;
        return this;
    }

    public GitLabUserProjectsListFilterBuilder topic(final List<String> topic) {
        this.topic = topic;
        return this;
    }

    public GitLabUserProjectsListFilterBuilder topicId(final Long topicId) {
        this.topicId = topicId;
        return this;
    }

    public GitLabUserProjectsListFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabUserProjectsListFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabUserProjectsListFilterBuilder includePendingDelete(final Boolean includePendingDelete) {
        this.includePendingDelete = includePendingDelete;
        return this;
    }

    public GitLabUserProjectsListFilterBuilder markedForDeletionOn(final LocalDate markedForDeletionOn) {
        this.markedForDeletionOn = markedForDeletionOn;
        return this;
    }

    public GitLabUserProjectsListFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabUserProjectsListFilterBuilder wikiChecksumFailed(final Boolean wikiChecksumFailed) {
        this.wikiChecksumFailed = wikiChecksumFailed;
        return this;
    }

    public GitLabUserProjectsListFilterBuilder repositoryChecksumFailed(final Boolean repositoryChecksumFailed) {
        this.repositoryChecksumFailed = repositoryChecksumFailed;
        return this;
    }

    public GitLabUserProjectsListFilterBuilder includeHidden(final Boolean includeHidden) {
        this.includeHidden = includeHidden;
        return this;
    }

    public GitLabUserProjectsListFilterBuilder simple(final Boolean simple) {
        this.simple = simple;
        return this;
    }

    public GitLabUserProjectsListFilterBuilder statistics(final Boolean statistics) {
        this.statistics = statistics;
        return this;
    }

    public GitLabUserProjectsListFilterBuilder withCustomAttributes(final Boolean withCustomAttributes) {
        this.withCustomAttributes = withCustomAttributes;
        return this;
    }

    public GitLabUserProjectsListFilterBuilder customAttributes(final Map<String, Object> customAttributes) {
        this.customAttributes = customAttributes;
        return this;
    }

    public GitLabUserProjectsListFilter build() {
        return new GitLabUserProjectsListFilter(orderBy, sort, archived, visibility, search, searchNamespaces, owned, starred, imported, membership, withIssuesEnabled, withMergeRequestsEnabled, withProgrammingLanguage, minAccessLevel, idAfter, idBefore, lastActivityAfter, lastActivityBefore, repositoryStorage, topic, topicId, updatedBefore, updatedAfter, includePendingDelete, markedForDeletionOn, active, wikiChecksumFailed, repositoryChecksumFailed, includeHidden, simple, statistics, withCustomAttributes, customAttributes);
    }
}
