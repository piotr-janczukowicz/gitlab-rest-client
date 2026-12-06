package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabUserStarredProjectsListFilterBuilder {

    private GitLabUserStarredProjectsListOrderBy orderBy;
    private GitLabUserStarredProjectsListSort sort;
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
    private GitLabUserStarredProjectsListMinAccessLevel minAccessLevel;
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

    private GitLabUserStarredProjectsListFilterBuilder() {}

    public static GitLabUserStarredProjectsListFilterBuilder builder() {
        return new GitLabUserStarredProjectsListFilterBuilder();
    }

    public static GitLabUserStarredProjectsListFilterBuilder builder(final GitLabUserStarredProjectsListFilter from) {
        return new GitLabUserStarredProjectsListFilterBuilder()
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

    public GitLabUserStarredProjectsListFilterBuilder orderBy(final GitLabUserStarredProjectsListOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabUserStarredProjectsListFilterBuilder sort(final GitLabUserStarredProjectsListSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabUserStarredProjectsListFilterBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitLabUserStarredProjectsListFilterBuilder visibility(final GitLabVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabUserStarredProjectsListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabUserStarredProjectsListFilterBuilder searchNamespaces(final Boolean searchNamespaces) {
        this.searchNamespaces = searchNamespaces;
        return this;
    }

    public GitLabUserStarredProjectsListFilterBuilder owned(final Boolean owned) {
        this.owned = owned;
        return this;
    }

    public GitLabUserStarredProjectsListFilterBuilder starred(final Boolean starred) {
        this.starred = starred;
        return this;
    }

    public GitLabUserStarredProjectsListFilterBuilder imported(final Boolean imported) {
        this.imported = imported;
        return this;
    }

    public GitLabUserStarredProjectsListFilterBuilder membership(final Boolean membership) {
        this.membership = membership;
        return this;
    }

    public GitLabUserStarredProjectsListFilterBuilder withIssuesEnabled(final Boolean withIssuesEnabled) {
        this.withIssuesEnabled = withIssuesEnabled;
        return this;
    }

    public GitLabUserStarredProjectsListFilterBuilder withMergeRequestsEnabled(final Boolean withMergeRequestsEnabled) {
        this.withMergeRequestsEnabled = withMergeRequestsEnabled;
        return this;
    }

    public GitLabUserStarredProjectsListFilterBuilder withProgrammingLanguage(final String withProgrammingLanguage) {
        this.withProgrammingLanguage = withProgrammingLanguage;
        return this;
    }

    public GitLabUserStarredProjectsListFilterBuilder minAccessLevel(final GitLabUserStarredProjectsListMinAccessLevel minAccessLevel) {
        this.minAccessLevel = minAccessLevel;
        return this;
    }

    public GitLabUserStarredProjectsListFilterBuilder idAfter(final Integer idAfter) {
        this.idAfter = idAfter;
        return this;
    }

    public GitLabUserStarredProjectsListFilterBuilder idBefore(final Integer idBefore) {
        this.idBefore = idBefore;
        return this;
    }

    public GitLabUserStarredProjectsListFilterBuilder lastActivityAfter(final Instant lastActivityAfter) {
        this.lastActivityAfter = lastActivityAfter;
        return this;
    }

    public GitLabUserStarredProjectsListFilterBuilder lastActivityBefore(final Instant lastActivityBefore) {
        this.lastActivityBefore = lastActivityBefore;
        return this;
    }

    public GitLabUserStarredProjectsListFilterBuilder repositoryStorage(final String repositoryStorage) {
        this.repositoryStorage = repositoryStorage;
        return this;
    }

    public GitLabUserStarredProjectsListFilterBuilder topic(final List<String> topic) {
        this.topic = topic;
        return this;
    }

    public GitLabUserStarredProjectsListFilterBuilder topicId(final Long topicId) {
        this.topicId = topicId;
        return this;
    }

    public GitLabUserStarredProjectsListFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabUserStarredProjectsListFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabUserStarredProjectsListFilterBuilder includePendingDelete(final Boolean includePendingDelete) {
        this.includePendingDelete = includePendingDelete;
        return this;
    }

    public GitLabUserStarredProjectsListFilterBuilder markedForDeletionOn(final LocalDate markedForDeletionOn) {
        this.markedForDeletionOn = markedForDeletionOn;
        return this;
    }

    public GitLabUserStarredProjectsListFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabUserStarredProjectsListFilterBuilder wikiChecksumFailed(final Boolean wikiChecksumFailed) {
        this.wikiChecksumFailed = wikiChecksumFailed;
        return this;
    }

    public GitLabUserStarredProjectsListFilterBuilder repositoryChecksumFailed(final Boolean repositoryChecksumFailed) {
        this.repositoryChecksumFailed = repositoryChecksumFailed;
        return this;
    }

    public GitLabUserStarredProjectsListFilterBuilder includeHidden(final Boolean includeHidden) {
        this.includeHidden = includeHidden;
        return this;
    }

    public GitLabUserStarredProjectsListFilterBuilder simple(final Boolean simple) {
        this.simple = simple;
        return this;
    }

    public GitLabUserStarredProjectsListFilterBuilder statistics(final Boolean statistics) {
        this.statistics = statistics;
        return this;
    }

    public GitLabUserStarredProjectsListFilterBuilder withCustomAttributes(final Boolean withCustomAttributes) {
        this.withCustomAttributes = withCustomAttributes;
        return this;
    }

    public GitLabUserStarredProjectsListFilterBuilder customAttributes(final Map<String, Object> customAttributes) {
        this.customAttributes = customAttributes;
        return this;
    }

    public GitLabUserStarredProjectsListFilter build() {
        return new GitLabUserStarredProjectsListFilter(orderBy, sort, archived, visibility, search, searchNamespaces, owned, starred, imported, membership, withIssuesEnabled, withMergeRequestsEnabled, withProgrammingLanguage, minAccessLevel, idAfter, idBefore, lastActivityAfter, lastActivityBefore, repositoryStorage, topic, topicId, updatedBefore, updatedAfter, includePendingDelete, markedForDeletionOn, active, wikiChecksumFailed, repositoryChecksumFailed, includeHidden, simple, statistics, withCustomAttributes, customAttributes);
    }
}
