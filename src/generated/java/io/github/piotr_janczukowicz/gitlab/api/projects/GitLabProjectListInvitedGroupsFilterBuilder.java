package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabProjectListInvitedGroupsFilterBuilder {

    private List<GitLabProjectListInvitedGroupsRelation> relation;
    private String search;
    private GitLabProjectListInvitedGroupsMinAccessLevel minAccessLevel;
    private Boolean withCustomAttributes;
    private Map<String, Object> customAttributes;

    private GitLabProjectListInvitedGroupsFilterBuilder() {}

    public static GitLabProjectListInvitedGroupsFilterBuilder builder() {
        return new GitLabProjectListInvitedGroupsFilterBuilder();
    }

    public static GitLabProjectListInvitedGroupsFilterBuilder builder(final GitLabProjectListInvitedGroupsFilter from) {
        return new GitLabProjectListInvitedGroupsFilterBuilder()
                .relation(from.relation())
                .search(from.search())
                .minAccessLevel(from.minAccessLevel())
                .withCustomAttributes(from.withCustomAttributes())
                .customAttributes(from.customAttributes());
    }

    public GitLabProjectListInvitedGroupsFilterBuilder relation(final List<GitLabProjectListInvitedGroupsRelation> relation) {
        this.relation = relation;
        return this;
    }

    public GitLabProjectListInvitedGroupsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectListInvitedGroupsFilterBuilder minAccessLevel(final GitLabProjectListInvitedGroupsMinAccessLevel minAccessLevel) {
        this.minAccessLevel = minAccessLevel;
        return this;
    }

    public GitLabProjectListInvitedGroupsFilterBuilder withCustomAttributes(final Boolean withCustomAttributes) {
        this.withCustomAttributes = withCustomAttributes;
        return this;
    }

    public GitLabProjectListInvitedGroupsFilterBuilder customAttributes(final Map<String, Object> customAttributes) {
        this.customAttributes = customAttributes;
        return this;
    }

    public GitLabProjectListInvitedGroupsFilter build() {
        return new GitLabProjectListInvitedGroupsFilter(relation, search, minAccessLevel, withCustomAttributes, customAttributes);
    }
}
