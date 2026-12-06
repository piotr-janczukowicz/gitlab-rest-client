package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectListTransferLocationsFilterBuilder {

    private String search;

    private GitLabProjectListTransferLocationsFilterBuilder() {}

    public static GitLabProjectListTransferLocationsFilterBuilder builder() {
        return new GitLabProjectListTransferLocationsFilterBuilder();
    }

    public static GitLabProjectListTransferLocationsFilterBuilder builder(final GitLabProjectListTransferLocationsFilter from) {
        return new GitLabProjectListTransferLocationsFilterBuilder()
                .search(from.search());
    }

    public GitLabProjectListTransferLocationsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectListTransferLocationsFilter build() {
        return new GitLabProjectListTransferLocationsFilter(search);
    }
}
