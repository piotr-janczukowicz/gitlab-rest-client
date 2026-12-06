package io.github.piotr_janczukowicz.gitlab.api.groupiterations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabGroupIterationsListFilterBuilder {

    private GitLabGroupIterationsListState state;
    private String search;
    private List<GitLabGroupIterationsListIn> in;
    private Boolean includeAncestors;
    private Boolean includeDescendants;
    private Instant updatedBefore;
    private Instant updatedAfter;

    private GitLabGroupIterationsListFilterBuilder() {}

    public static GitLabGroupIterationsListFilterBuilder builder() {
        return new GitLabGroupIterationsListFilterBuilder();
    }

    public static GitLabGroupIterationsListFilterBuilder builder(final GitLabGroupIterationsListFilter from) {
        return new GitLabGroupIterationsListFilterBuilder()
                .state(from.state())
                .search(from.search())
                .in(from.in())
                .includeAncestors(from.includeAncestors())
                .includeDescendants(from.includeDescendants())
                .updatedBefore(from.updatedBefore())
                .updatedAfter(from.updatedAfter());
    }

    public GitLabGroupIterationsListFilterBuilder state(final GitLabGroupIterationsListState state) {
        this.state = state;
        return this;
    }

    public GitLabGroupIterationsListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabGroupIterationsListFilterBuilder in(final List<GitLabGroupIterationsListIn> in) {
        this.in = in;
        return this;
    }

    public GitLabGroupIterationsListFilterBuilder includeAncestors(final Boolean includeAncestors) {
        this.includeAncestors = includeAncestors;
        return this;
    }

    public GitLabGroupIterationsListFilterBuilder includeDescendants(final Boolean includeDescendants) {
        this.includeDescendants = includeDescendants;
        return this;
    }

    public GitLabGroupIterationsListFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabGroupIterationsListFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabGroupIterationsListFilter build() {
        return new GitLabGroupIterationsListFilter(state, search, in, includeAncestors, includeDescendants, updatedBefore, updatedAfter);
    }
}
