package io.github.piotr_janczukowicz.gitlab.api.projectforks;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabProjectForksListFilterBuilder {

    private GitLabProjectForksListOrderBy orderBy;
    private GitLabProjectForksListSort sort;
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
    private GitLabProjectForksListMinAccessLevel minAccessLevel;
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

    private GitLabProjectForksListFilterBuilder() {}

    public static GitLabProjectForksListFilterBuilder builder() {
        return new GitLabProjectForksListFilterBuilder();
    }

    public static GitLabProjectForksListFilterBuilder builder(final GitLabProjectForksListFilter from) {
        return new GitLabProjectForksListFilterBuilder()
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

    public GitLabProjectForksListFilterBuilder orderBy(final GitLabProjectForksListOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabProjectForksListFilterBuilder sort(final GitLabProjectForksListSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectForksListFilterBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitLabProjectForksListFilterBuilder visibility(final GitLabVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabProjectForksListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectForksListFilterBuilder searchNamespaces(final Boolean searchNamespaces) {
        this.searchNamespaces = searchNamespaces;
        return this;
    }

    public GitLabProjectForksListFilterBuilder owned(final Boolean owned) {
        this.owned = owned;
        return this;
    }

    public GitLabProjectForksListFilterBuilder starred(final Boolean starred) {
        this.starred = starred;
        return this;
    }

    public GitLabProjectForksListFilterBuilder imported(final Boolean imported) {
        this.imported = imported;
        return this;
    }

    public GitLabProjectForksListFilterBuilder membership(final Boolean membership) {
        this.membership = membership;
        return this;
    }

    public GitLabProjectForksListFilterBuilder withIssuesEnabled(final Boolean withIssuesEnabled) {
        this.withIssuesEnabled = withIssuesEnabled;
        return this;
    }

    public GitLabProjectForksListFilterBuilder withMergeRequestsEnabled(final Boolean withMergeRequestsEnabled) {
        this.withMergeRequestsEnabled = withMergeRequestsEnabled;
        return this;
    }

    public GitLabProjectForksListFilterBuilder withProgrammingLanguage(final String withProgrammingLanguage) {
        this.withProgrammingLanguage = withProgrammingLanguage;
        return this;
    }

    public GitLabProjectForksListFilterBuilder minAccessLevel(final GitLabProjectForksListMinAccessLevel minAccessLevel) {
        this.minAccessLevel = minAccessLevel;
        return this;
    }

    public GitLabProjectForksListFilterBuilder idAfter(final Integer idAfter) {
        this.idAfter = idAfter;
        return this;
    }

    public GitLabProjectForksListFilterBuilder idBefore(final Integer idBefore) {
        this.idBefore = idBefore;
        return this;
    }

    public GitLabProjectForksListFilterBuilder lastActivityAfter(final Instant lastActivityAfter) {
        this.lastActivityAfter = lastActivityAfter;
        return this;
    }

    public GitLabProjectForksListFilterBuilder lastActivityBefore(final Instant lastActivityBefore) {
        this.lastActivityBefore = lastActivityBefore;
        return this;
    }

    public GitLabProjectForksListFilterBuilder repositoryStorage(final String repositoryStorage) {
        this.repositoryStorage = repositoryStorage;
        return this;
    }

    public GitLabProjectForksListFilterBuilder topic(final List<String> topic) {
        this.topic = topic;
        return this;
    }

    public GitLabProjectForksListFilterBuilder topicId(final Long topicId) {
        this.topicId = topicId;
        return this;
    }

    public GitLabProjectForksListFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabProjectForksListFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabProjectForksListFilterBuilder includePendingDelete(final Boolean includePendingDelete) {
        this.includePendingDelete = includePendingDelete;
        return this;
    }

    public GitLabProjectForksListFilterBuilder markedForDeletionOn(final LocalDate markedForDeletionOn) {
        this.markedForDeletionOn = markedForDeletionOn;
        return this;
    }

    public GitLabProjectForksListFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabProjectForksListFilterBuilder wikiChecksumFailed(final Boolean wikiChecksumFailed) {
        this.wikiChecksumFailed = wikiChecksumFailed;
        return this;
    }

    public GitLabProjectForksListFilterBuilder repositoryChecksumFailed(final Boolean repositoryChecksumFailed) {
        this.repositoryChecksumFailed = repositoryChecksumFailed;
        return this;
    }

    public GitLabProjectForksListFilterBuilder includeHidden(final Boolean includeHidden) {
        this.includeHidden = includeHidden;
        return this;
    }

    public GitLabProjectForksListFilterBuilder simple(final Boolean simple) {
        this.simple = simple;
        return this;
    }

    public GitLabProjectForksListFilterBuilder statistics(final Boolean statistics) {
        this.statistics = statistics;
        return this;
    }

    public GitLabProjectForksListFilterBuilder withCustomAttributes(final Boolean withCustomAttributes) {
        this.withCustomAttributes = withCustomAttributes;
        return this;
    }

    public GitLabProjectForksListFilterBuilder customAttributes(final Map<String, Object> customAttributes) {
        this.customAttributes = customAttributes;
        return this;
    }

    public GitLabProjectForksListFilter build() {
        return new GitLabProjectForksListFilter(orderBy, sort, archived, visibility, search, searchNamespaces, owned, starred, imported, membership, withIssuesEnabled, withMergeRequestsEnabled, withProgrammingLanguage, minAccessLevel, idAfter, idBefore, lastActivityAfter, lastActivityBefore, repositoryStorage, topic, topicId, updatedBefore, updatedAfter, includePendingDelete, markedForDeletionOn, active, wikiChecksumFailed, repositoryChecksumFailed, includeHidden, simple, statistics, withCustomAttributes, customAttributes);
    }
}
