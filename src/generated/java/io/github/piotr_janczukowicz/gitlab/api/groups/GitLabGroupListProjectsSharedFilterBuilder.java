package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import java.util.Map;

@Generated
public final class GitLabGroupListProjectsSharedFilterBuilder {

    private Boolean archived;
    private GitLabVisibility visibility;
    private String search;
    private GitLabGroupListProjectsSharedOrderBy orderBy;
    private GitLabGroupListProjectsSharedSort sort;
    private Boolean simple;
    private Boolean starred;
    private Boolean withIssuesEnabled;
    private Boolean withMergeRequestsEnabled;
    private GitLabGroupListProjectsSharedMinAccessLevel minAccessLevel;
    private Boolean withCustomAttributes;
    private Map<String, Object> customAttributes;

    private GitLabGroupListProjectsSharedFilterBuilder() {}

    public static GitLabGroupListProjectsSharedFilterBuilder builder() {
        return new GitLabGroupListProjectsSharedFilterBuilder();
    }

    public static GitLabGroupListProjectsSharedFilterBuilder builder(final GitLabGroupListProjectsSharedFilter from) {
        return new GitLabGroupListProjectsSharedFilterBuilder()
                .archived(from.archived())
                .visibility(from.visibility())
                .search(from.search())
                .orderBy(from.orderBy())
                .sort(from.sort())
                .simple(from.simple())
                .starred(from.starred())
                .withIssuesEnabled(from.withIssuesEnabled())
                .withMergeRequestsEnabled(from.withMergeRequestsEnabled())
                .minAccessLevel(from.minAccessLevel())
                .withCustomAttributes(from.withCustomAttributes())
                .customAttributes(from.customAttributes());
    }

    public GitLabGroupListProjectsSharedFilterBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitLabGroupListProjectsSharedFilterBuilder visibility(final GitLabVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabGroupListProjectsSharedFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupListProjectsSharedFilterBuilder orderBy(final GitLabGroupListProjectsSharedOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabGroupListProjectsSharedFilterBuilder sort(final GitLabGroupListProjectsSharedSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupListProjectsSharedFilterBuilder simple(final Boolean simple) {
        this.simple = simple;
        return this;
    }

    public GitLabGroupListProjectsSharedFilterBuilder starred(final Boolean starred) {
        this.starred = starred;
        return this;
    }

    public GitLabGroupListProjectsSharedFilterBuilder withIssuesEnabled(final Boolean withIssuesEnabled) {
        this.withIssuesEnabled = withIssuesEnabled;
        return this;
    }

    public GitLabGroupListProjectsSharedFilterBuilder withMergeRequestsEnabled(final Boolean withMergeRequestsEnabled) {
        this.withMergeRequestsEnabled = withMergeRequestsEnabled;
        return this;
    }

    public GitLabGroupListProjectsSharedFilterBuilder minAccessLevel(final GitLabGroupListProjectsSharedMinAccessLevel minAccessLevel) {
        this.minAccessLevel = minAccessLevel;
        return this;
    }

    public GitLabGroupListProjectsSharedFilterBuilder withCustomAttributes(final Boolean withCustomAttributes) {
        this.withCustomAttributes = withCustomAttributes;
        return this;
    }

    public GitLabGroupListProjectsSharedFilterBuilder customAttributes(final Map<String, Object> customAttributes) {
        this.customAttributes = customAttributes;
        return this;
    }

    public GitLabGroupListProjectsSharedFilter build() {
        return new GitLabGroupListProjectsSharedFilter(archived, visibility, search, orderBy, sort, simple, starred, withIssuesEnabled, withMergeRequestsEnabled, minAccessLevel, withCustomAttributes, customAttributes);
    }
}
