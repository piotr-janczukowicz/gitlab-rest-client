package io.github.piotr_janczukowicz.gitlab.api.projects;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectListGroupsFilterBuilder {

    private String search;
    private List<Integer> skipGroups;
    private Boolean withShared;
    private Boolean sharedVisibleOnly;
    private GitLabProjectListGroupsSharedMinAccessLevel sharedMinAccessLevel;

    private GitLabProjectListGroupsFilterBuilder() {}

    public static GitLabProjectListGroupsFilterBuilder builder() {
        return new GitLabProjectListGroupsFilterBuilder();
    }

    public static GitLabProjectListGroupsFilterBuilder builder(final GitLabProjectListGroupsFilter from) {
        return new GitLabProjectListGroupsFilterBuilder()
                .search(from.search())
                .skipGroups(from.skipGroups())
                .withShared(from.withShared())
                .sharedVisibleOnly(from.sharedVisibleOnly())
                .sharedMinAccessLevel(from.sharedMinAccessLevel());
    }

    public GitLabProjectListGroupsFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectListGroupsFilterBuilder skipGroups(final List<Integer> skipGroups) {
        this.skipGroups = skipGroups;
        return this;
    }

    public GitLabProjectListGroupsFilterBuilder withShared(final Boolean withShared) {
        this.withShared = withShared;
        return this;
    }

    public GitLabProjectListGroupsFilterBuilder sharedVisibleOnly(final Boolean sharedVisibleOnly) {
        this.sharedVisibleOnly = sharedVisibleOnly;
        return this;
    }

    public GitLabProjectListGroupsFilterBuilder sharedMinAccessLevel(final GitLabProjectListGroupsSharedMinAccessLevel sharedMinAccessLevel) {
        this.sharedMinAccessLevel = sharedMinAccessLevel;
        return this;
    }

    public GitLabProjectListGroupsFilter build() {
        return new GitLabProjectListGroupsFilter(search, skipGroups, withShared, sharedVisibleOnly, sharedMinAccessLevel);
    }
}
