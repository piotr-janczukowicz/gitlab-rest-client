package io.github.piotr_janczukowicz.gitlab.api.groups;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabGroupListTransferLocationsFilterBuilder {

    private String search;

    private GitLabGroupListTransferLocationsFilterBuilder() {}

    public static GitLabGroupListTransferLocationsFilterBuilder builder() {
        return new GitLabGroupListTransferLocationsFilterBuilder();
    }

    public static GitLabGroupListTransferLocationsFilterBuilder builder(final GitLabGroupListTransferLocationsFilter from) {
        return new GitLabGroupListTransferLocationsFilterBuilder()
                .search(from.search());
    }

    public GitLabGroupListTransferLocationsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupListTransferLocationsFilter build() {
        return new GitLabGroupListTransferLocationsFilter(search);
    }
}
