package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectListShareLocationsFilterBuilder {

    private String search;

    private GitLabProjectListShareLocationsFilterBuilder() {}

    public static GitLabProjectListShareLocationsFilterBuilder builder() {
        return new GitLabProjectListShareLocationsFilterBuilder();
    }

    public static GitLabProjectListShareLocationsFilterBuilder builder(final GitLabProjectListShareLocationsFilter from) {
        return new GitLabProjectListShareLocationsFilterBuilder()
                .search(from.search());
    }

    public GitLabProjectListShareLocationsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectListShareLocationsFilter build() {
        return new GitLabProjectListShareLocationsFilter(search);
    }
}
