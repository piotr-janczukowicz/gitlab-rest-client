package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabVisibility;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabGroupListSharedFilterBuilder {

    private List<Integer> skipGroups;
    private GitLabVisibility visibility;
    private String search;
    private GitLabGroupListSharedMinAccessLevel minAccessLevel;
    private GitLabGroupListSharedOrderBy orderBy;
    private GitLabGroupListSharedSort sort;
    private Boolean withCustomAttributes;
    private Map<String, Object> customAttributes;

    private GitLabGroupListSharedFilterBuilder() {}

    public static GitLabGroupListSharedFilterBuilder builder() {
        return new GitLabGroupListSharedFilterBuilder();
    }

    public static GitLabGroupListSharedFilterBuilder builder(final GitLabGroupListSharedFilter from) {
        return new GitLabGroupListSharedFilterBuilder()
                .skipGroups(from.skipGroups())
                .visibility(from.visibility())
                .search(from.search())
                .minAccessLevel(from.minAccessLevel())
                .orderBy(from.orderBy())
                .sort(from.sort())
                .withCustomAttributes(from.withCustomAttributes())
                .customAttributes(from.customAttributes());
    }

    public GitLabGroupListSharedFilterBuilder skipGroups(final List<Integer> skipGroups) {
        this.skipGroups = skipGroups;
        return this;
    }

    public GitLabGroupListSharedFilterBuilder visibility(final GitLabVisibility visibility) {
        this.visibility = visibility;
        return this;
    }

    public GitLabGroupListSharedFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupListSharedFilterBuilder minAccessLevel(final GitLabGroupListSharedMinAccessLevel minAccessLevel) {
        this.minAccessLevel = minAccessLevel;
        return this;
    }

    public GitLabGroupListSharedFilterBuilder orderBy(final GitLabGroupListSharedOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabGroupListSharedFilterBuilder sort(final GitLabGroupListSharedSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupListSharedFilterBuilder withCustomAttributes(final Boolean withCustomAttributes) {
        this.withCustomAttributes = withCustomAttributes;
        return this;
    }

    public GitLabGroupListSharedFilterBuilder customAttributes(final Map<String, Object> customAttributes) {
        this.customAttributes = customAttributes;
        return this;
    }

    public GitLabGroupListSharedFilter build() {
        return new GitLabGroupListSharedFilter(skipGroups, visibility, search, minAccessLevel, orderBy, sort, withCustomAttributes, customAttributes);
    }
}
