package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabProjectListFilterBuilder {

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
    private GitLabProjectListMinAccessLevel minAccessLevel;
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

    private GitLabProjectListFilterBuilder() {}

    public static GitLabProjectListFilterBuilder builder() {
        return new GitLabProjectListFilterBuilder();
    }

    public static GitLabProjectListFilterBuilder builder(final GitLabProjectListFilter from) {
        return new GitLabProjectListFilterBuilder()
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

    public GitLabProjectListFilterBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitLabProjectListFilterBuilder visibility(final GitLabVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabProjectListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectListFilterBuilder searchNamespaces(final Boolean searchNamespaces) {
        this.searchNamespaces = searchNamespaces;
        return this;
    }

    public GitLabProjectListFilterBuilder owned(final Boolean owned) {
        this.owned = owned;
        return this;
    }

    public GitLabProjectListFilterBuilder starred(final Boolean starred) {
        this.starred = starred;
        return this;
    }

    public GitLabProjectListFilterBuilder imported(final Boolean imported) {
        this.imported = imported;
        return this;
    }

    public GitLabProjectListFilterBuilder membership(final Boolean membership) {
        this.membership = membership;
        return this;
    }

    public GitLabProjectListFilterBuilder withIssuesEnabled(final Boolean withIssuesEnabled) {
        this.withIssuesEnabled = withIssuesEnabled;
        return this;
    }

    public GitLabProjectListFilterBuilder withMergeRequestsEnabled(final Boolean withMergeRequestsEnabled) {
        this.withMergeRequestsEnabled = withMergeRequestsEnabled;
        return this;
    }

    public GitLabProjectListFilterBuilder withProgrammingLanguage(final String withProgrammingLanguage) {
        this.withProgrammingLanguage = withProgrammingLanguage;
        return this;
    }

    public GitLabProjectListFilterBuilder minAccessLevel(final GitLabProjectListMinAccessLevel minAccessLevel) {
        this.minAccessLevel = minAccessLevel;
        return this;
    }

    public GitLabProjectListFilterBuilder idAfter(final Integer idAfter) {
        this.idAfter = idAfter;
        return this;
    }

    public GitLabProjectListFilterBuilder idBefore(final Integer idBefore) {
        this.idBefore = idBefore;
        return this;
    }

    public GitLabProjectListFilterBuilder lastActivityAfter(final Instant lastActivityAfter) {
        this.lastActivityAfter = lastActivityAfter;
        return this;
    }

    public GitLabProjectListFilterBuilder lastActivityBefore(final Instant lastActivityBefore) {
        this.lastActivityBefore = lastActivityBefore;
        return this;
    }

    public GitLabProjectListFilterBuilder repositoryStorage(final String repositoryStorage) {
        this.repositoryStorage = repositoryStorage;
        return this;
    }

    public GitLabProjectListFilterBuilder topic(final List<String> topic) {
        this.topic = topic;
        return this;
    }

    public GitLabProjectListFilterBuilder topicId(final Long topicId) {
        this.topicId = topicId;
        return this;
    }

    public GitLabProjectListFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabProjectListFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabProjectListFilterBuilder includePendingDelete(final Boolean includePendingDelete) {
        this.includePendingDelete = includePendingDelete;
        return this;
    }

    public GitLabProjectListFilterBuilder markedForDeletionOn(final LocalDate markedForDeletionOn) {
        this.markedForDeletionOn = markedForDeletionOn;
        return this;
    }

    public GitLabProjectListFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabProjectListFilterBuilder wikiChecksumFailed(final Boolean wikiChecksumFailed) {
        this.wikiChecksumFailed = wikiChecksumFailed;
        return this;
    }

    public GitLabProjectListFilterBuilder repositoryChecksumFailed(final Boolean repositoryChecksumFailed) {
        this.repositoryChecksumFailed = repositoryChecksumFailed;
        return this;
    }

    public GitLabProjectListFilterBuilder includeHidden(final Boolean includeHidden) {
        this.includeHidden = includeHidden;
        return this;
    }

    public GitLabProjectListFilterBuilder simple(final Boolean simple) {
        this.simple = simple;
        return this;
    }

    public GitLabProjectListFilterBuilder statistics(final Boolean statistics) {
        this.statistics = statistics;
        return this;
    }

    public GitLabProjectListFilterBuilder withCustomAttributes(final Boolean withCustomAttributes) {
        this.withCustomAttributes = withCustomAttributes;
        return this;
    }

    public GitLabProjectListFilterBuilder customAttributes(final Map<String, Object> customAttributes) {
        this.customAttributes = customAttributes;
        return this;
    }

    public GitLabProjectListFilter build() {
        return new GitLabProjectListFilter(archived, visibility, search, searchNamespaces, owned, starred, imported, membership, withIssuesEnabled, withMergeRequestsEnabled, withProgrammingLanguage, minAccessLevel, idAfter, idBefore, lastActivityAfter, lastActivityBefore, repositoryStorage, topic, topicId, updatedBefore, updatedAfter, includePendingDelete, markedForDeletionOn, active, wikiChecksumFailed, repositoryChecksumFailed, includeHidden, simple, statistics, withCustomAttributes, customAttributes);
    }
}
