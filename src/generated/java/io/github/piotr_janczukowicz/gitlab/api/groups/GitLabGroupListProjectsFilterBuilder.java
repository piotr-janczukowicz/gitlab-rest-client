package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import java.util.Map;

@Generated
public final class GitLabGroupListProjectsFilterBuilder {

    private Boolean active;
    private Boolean archived;
    private GitLabVisibility visibility;
    private String search;
    private GitLabGroupListProjectsOrderBy orderBy;
    private GitLabGroupListProjectsSort sort;
    private Boolean simple;
    private Boolean owned;
    private Boolean starred;
    private Boolean withIssuesEnabled;
    private Boolean withMergeRequestsEnabled;
    private Boolean withShared;
    private Boolean includeSubgroups;
    private Boolean includeAncestorGroups;
    private GitLabGroupListProjectsMinAccessLevel minAccessLevel;
    private Integer idAfter;
    private Integer idBefore;
    private Boolean withCustomAttributes;
    private Map<String, Object> customAttributes;
    private Boolean withSecurityReports;

    private GitLabGroupListProjectsFilterBuilder() {}

    public static GitLabGroupListProjectsFilterBuilder builder() {
        return new GitLabGroupListProjectsFilterBuilder();
    }

    public static GitLabGroupListProjectsFilterBuilder builder(final GitLabGroupListProjectsFilter from) {
        return new GitLabGroupListProjectsFilterBuilder()
                .active(from.active())
                .archived(from.archived())
                .visibility(from.visibility())
                .search(from.search())
                .orderBy(from.orderBy())
                .sort(from.sort())
                .simple(from.simple())
                .owned(from.owned())
                .starred(from.starred())
                .withIssuesEnabled(from.withIssuesEnabled())
                .withMergeRequestsEnabled(from.withMergeRequestsEnabled())
                .withShared(from.withShared())
                .includeSubgroups(from.includeSubgroups())
                .includeAncestorGroups(from.includeAncestorGroups())
                .minAccessLevel(from.minAccessLevel())
                .idAfter(from.idAfter())
                .idBefore(from.idBefore())
                .withCustomAttributes(from.withCustomAttributes())
                .customAttributes(from.customAttributes())
                .withSecurityReports(from.withSecurityReports());
    }

    public GitLabGroupListProjectsFilterBuilder active(final Boolean active) {
        this.active = active;
        return this;
    }

    public GitLabGroupListProjectsFilterBuilder archived(final Boolean archived) {
        this.archived = archived;
        return this;
    }

    public GitLabGroupListProjectsFilterBuilder visibility(final GitLabVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabGroupListProjectsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupListProjectsFilterBuilder orderBy(final GitLabGroupListProjectsOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabGroupListProjectsFilterBuilder sort(final GitLabGroupListProjectsSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupListProjectsFilterBuilder simple(final Boolean simple) {
        this.simple = simple;
        return this;
    }

    public GitLabGroupListProjectsFilterBuilder owned(final Boolean owned) {
        this.owned = owned;
        return this;
    }

    public GitLabGroupListProjectsFilterBuilder starred(final Boolean starred) {
        this.starred = starred;
        return this;
    }

    public GitLabGroupListProjectsFilterBuilder withIssuesEnabled(final Boolean withIssuesEnabled) {
        this.withIssuesEnabled = withIssuesEnabled;
        return this;
    }

    public GitLabGroupListProjectsFilterBuilder withMergeRequestsEnabled(final Boolean withMergeRequestsEnabled) {
        this.withMergeRequestsEnabled = withMergeRequestsEnabled;
        return this;
    }

    public GitLabGroupListProjectsFilterBuilder withShared(final Boolean withShared) {
        this.withShared = withShared;
        return this;
    }

    public GitLabGroupListProjectsFilterBuilder includeSubgroups(final Boolean includeSubgroups) {
        this.includeSubgroups = includeSubgroups;
        return this;
    }

    public GitLabGroupListProjectsFilterBuilder includeAncestorGroups(final Boolean includeAncestorGroups) {
        this.includeAncestorGroups = includeAncestorGroups;
        return this;
    }

    public GitLabGroupListProjectsFilterBuilder minAccessLevel(final GitLabGroupListProjectsMinAccessLevel minAccessLevel) {
        this.minAccessLevel = minAccessLevel;
        return this;
    }

    public GitLabGroupListProjectsFilterBuilder idAfter(final Integer idAfter) {
        this.idAfter = idAfter;
        return this;
    }

    public GitLabGroupListProjectsFilterBuilder idBefore(final Integer idBefore) {
        this.idBefore = idBefore;
        return this;
    }

    public GitLabGroupListProjectsFilterBuilder withCustomAttributes(final Boolean withCustomAttributes) {
        this.withCustomAttributes = withCustomAttributes;
        return this;
    }

    public GitLabGroupListProjectsFilterBuilder customAttributes(final Map<String, Object> customAttributes) {
        this.customAttributes = customAttributes;
        return this;
    }

    public GitLabGroupListProjectsFilterBuilder withSecurityReports(final Boolean withSecurityReports) {
        this.withSecurityReports = withSecurityReports;
        return this;
    }

    public GitLabGroupListProjectsFilter build() {
        return new GitLabGroupListProjectsFilter(active, archived, visibility, search, orderBy, sort, simple, owned, starred, withIssuesEnabled, withMergeRequestsEnabled, withShared, includeSubgroups, includeAncestorGroups, minAccessLevel, idAfter, idBefore, withCustomAttributes, customAttributes, withSecurityReports);
    }
}
