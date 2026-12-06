package io.github.piotr_janczukowicz.gitlab.api.groupmilestones;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabGroupMilestonesListFilterBuilder {

    private GitLabGroupMilestonesListState state;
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
    private GitLabGroupMilestonesListSort sort;
    private Boolean includeDescendants;

    private GitLabGroupMilestonesListFilterBuilder() {}

    public static GitLabGroupMilestonesListFilterBuilder builder() {
        return new GitLabGroupMilestonesListFilterBuilder();
    }

    public static GitLabGroupMilestonesListFilterBuilder builder(final GitLabGroupMilestonesListFilter from) {
        return new GitLabGroupMilestonesListFilterBuilder()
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
                .sort(from.sort())
                .includeDescendants(from.includeDescendants());
    }

    public GitLabGroupMilestonesListFilterBuilder state(final GitLabGroupMilestonesListState state) {
        this.state = state;
        return this;
    }

    public GitLabGroupMilestonesListFilterBuilder iids(final List<Long> iids) {
        this.iids = iids;
        return this;
    }

    public GitLabGroupMilestonesListFilterBuilder title(final String title) {
        this.title = title;
        return this;
    }

    public GitLabGroupMilestonesListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupMilestonesListFilterBuilder searchTitle(final String searchTitle) {
        this.searchTitle = searchTitle;
        return this;
    }

    public GitLabGroupMilestonesListFilterBuilder includeParentMilestones(final Boolean includeParentMilestones) {
        this.includeParentMilestones = includeParentMilestones;
        return this;
    }

    public GitLabGroupMilestonesListFilterBuilder includeAncestors(final Boolean includeAncestors) {
        this.includeAncestors = includeAncestors;
        return this;
    }

    public GitLabGroupMilestonesListFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabGroupMilestonesListFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabGroupMilestonesListFilterBuilder containingDate(final Instant containingDate) {
        this.containingDate = containingDate;
        return this;
    }

    public GitLabGroupMilestonesListFilterBuilder startDate(final Instant startDate) {
        this.startDate = startDate;
        return this;
    }

    public GitLabGroupMilestonesListFilterBuilder endDate(final Instant endDate) {
        this.endDate = endDate;
        return this;
    }

    public GitLabGroupMilestonesListFilterBuilder sort(final GitLabGroupMilestonesListSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabGroupMilestonesListFilterBuilder includeDescendants(final Boolean includeDescendants) {
        this.includeDescendants = includeDescendants;
        return this;
    }

    public GitLabGroupMilestonesListFilter build() {
        return new GitLabGroupMilestonesListFilter(state, iids, title, search, searchTitle, includeParentMilestones, includeAncestors, updatedBefore, updatedAfter, containingDate, startDate, endDate, sort, includeDescendants);
    }
}
