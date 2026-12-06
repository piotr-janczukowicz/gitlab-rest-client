package io.github.piotr_janczukowicz.gitlab.api.projectmilestones;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabProjectMilestonesListFilterBuilder {

    private GitLabProjectMilestonesListState state;
    private List<Long> iids;
    private String title;
    private String search;
    private String searchTitle;
    private Boolean includeParentMilestones;
    private Boolean includeAncestors;
    private Instant updatedBefore;
    private Instant updatedAfter;
    private Instant containingDate;
    private Instant startDate;
    private Instant endDate;
    private GitLabProjectMilestonesListSort sort;

    private GitLabProjectMilestonesListFilterBuilder() {}

    public static GitLabProjectMilestonesListFilterBuilder builder() {
        return new GitLabProjectMilestonesListFilterBuilder();
    }

    public static GitLabProjectMilestonesListFilterBuilder builder(final GitLabProjectMilestonesListFilter from) {
        return new GitLabProjectMilestonesListFilterBuilder()
                .state(from.state())
                .iids(from.iids())
                .title(from.title())
                .search(from.search())
                .searchTitle(from.searchTitle())
                .includeParentMilestones(from.includeParentMilestones())
                .includeAncestors(from.includeAncestors())
                .updatedBefore(from.updatedBefore())
                .updatedAfter(from.updatedAfter())
                .containingDate(from.containingDate())
                .startDate(from.startDate())
                .endDate(from.endDate())
                .sort(from.sort());
    }

    public GitLabProjectMilestonesListFilterBuilder state(final GitLabProjectMilestonesListState state) {
        this.state = state;
        return this;
    }

    public GitLabProjectMilestonesListFilterBuilder iids(final List<Long> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabProjectMilestonesListFilterBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabProjectMilestonesListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectMilestonesListFilterBuilder searchTitle(final String searchTitle) {
        this.searchTitle = searchTitle;
        return this;
    }

    public GitLabProjectMilestonesListFilterBuilder includeParentMilestones(final Boolean includeParentMilestones) {
        this.includeParentMilestones = includeParentMilestones;
        return this;
    }

    public GitLabProjectMilestonesListFilterBuilder includeAncestors(final Boolean includeAncestors) {
        this.includeAncestors = includeAncestors;
        return this;
    }

    public GitLabProjectMilestonesListFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabProjectMilestonesListFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabProjectMilestonesListFilterBuilder containingDate(final Instant containingDate) {
        this.containingDate = containingDate;
        return this;
    }

    public GitLabProjectMilestonesListFilterBuilder startDate(final Instant startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabProjectMilestonesListFilterBuilder endDate(final Instant endDate) {
        this.endDate = endDate;
        return this;
    }

    public GitLabProjectMilestonesListFilterBuilder sort(final GitLabProjectMilestonesListSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectMilestonesListFilter build() {
        return new GitLabProjectMilestonesListFilter(state, iids, title, search, searchTitle, includeParentMilestones, includeAncestors, updatedBefore, updatedAfter, containingDate, startDate, endDate, sort);
    }
}
