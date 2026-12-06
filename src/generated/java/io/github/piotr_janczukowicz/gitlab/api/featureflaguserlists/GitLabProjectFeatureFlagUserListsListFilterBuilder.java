package io.github.piotr_janczukowicz.gitlab.api.featureflaguserlists;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectFeatureFlagUserListsListFilterBuilder {

    private String search;

    private GitLabProjectFeatureFlagUserListsListFilterBuilder() {}

    public static GitLabProjectFeatureFlagUserListsListFilterBuilder builder() {
        return new GitLabProjectFeatureFlagUserListsListFilterBuilder();
    }

    public static GitLabProjectFeatureFlagUserListsListFilterBuilder builder(final GitLabProjectFeatureFlagUserListsListFilter from) {
        return new GitLabProjectFeatureFlagUserListsListFilterBuilder()
                .search(from.search());
    }

    public GitLabProjectFeatureFlagUserListsListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectFeatureFlagUserListsListFilter build() {
        return new GitLabProjectFeatureFlagUserListsListFilter(search);
    }
}
