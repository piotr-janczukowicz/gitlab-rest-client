package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;
import java.util.Map;

@Generated
public final class GitLabGroupListInvitedGroupsFilterBuilder {

    private List<GitLabGroupListInvitedGroupsRelation> relation;
    private String search;
    private GitLabGroupListInvitedGroupsMinAccessLevel minAccessLevel;
    private Boolean withCustomAttributes;
    private Map<String, Object> customAttributes;

    private GitLabGroupListInvitedGroupsFilterBuilder() {}

    public static GitLabGroupListInvitedGroupsFilterBuilder builder() {
        return new GitLabGroupListInvitedGroupsFilterBuilder();
    }

    public static GitLabGroupListInvitedGroupsFilterBuilder builder(final GitLabGroupListInvitedGroupsFilter from) {
        return new GitLabGroupListInvitedGroupsFilterBuilder()
                .relation(from.relation())
                .search(from.search())
                .minAccessLevel(from.minAccessLevel())
                .withCustomAttributes(from.withCustomAttributes())
                .customAttributes(from.customAttributes());
    }

    public GitLabGroupListInvitedGroupsFilterBuilder relation(final List<GitLabGroupListInvitedGroupsRelation> relation) {
        this.relation = relation;
        return this;
    }

    public GitLabGroupListInvitedGroupsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupListInvitedGroupsFilterBuilder minAccessLevel(final GitLabGroupListInvitedGroupsMinAccessLevel minAccessLevel) {
        this.minAccessLevel = minAccessLevel;
        return this;
    }

    public GitLabGroupListInvitedGroupsFilterBuilder withCustomAttributes(final Boolean withCustomAttributes) {
        this.withCustomAttributes = withCustomAttributes;
        return this;
    }

    public GitLabGroupListInvitedGroupsFilterBuilder customAttributes(final Map<String, Object> customAttributes) {
        this.customAttributes = customAttributes;
        return this;
    }

    public GitLabGroupListInvitedGroupsFilter build() {
        return new GitLabGroupListInvitedGroupsFilter(relation, search, minAccessLevel, withCustomAttributes, customAttributes);
    }
}
