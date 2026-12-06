package io.github.piotr_janczukowicz.gitlab.api.iterations;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;
import java.util.List;

@Generated
public final class GitLabProjectIterationsListFilterBuilder {

    private GitLabProjectIterationsListState state;
    private String search;
    private List<GitLabProjectIterationsListIn> in;
    private Boolean includeAncestors;
    private Boolean includeDescendants;
    private Instant updatedBefore;
    private Instant updatedAfter;

    private GitLabProjectIterationsListFilterBuilder() {}

    public static GitLabProjectIterationsListFilterBuilder builder() {
        return new GitLabProjectIterationsListFilterBuilder();
    }

    public static GitLabProjectIterationsListFilterBuilder builder(final GitLabProjectIterationsListFilter from) {
        return new GitLabProjectIterationsListFilterBuilder()
                .state(from.state())
                .search(from.search())
                .in(from.in())
                .includeAncestors(from.includeAncestors())
                .includeDescendants(from.includeDescendants())
                .updatedBefore(from.updatedBefore())
                .updatedAfter(from.updatedAfter());
    }

    public GitLabProjectIterationsListFilterBuilder state(final GitLabProjectIterationsListState state) {
        this.state = state;
        return this;
    }

    public GitLabProjectIterationsListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabProjectIterationsListFilterBuilder in(final List<GitLabProjectIterationsListIn> in) {
        this.in = in;
        return this;
    }

    public GitLabProjectIterationsListFilterBuilder includeAncestors(final Boolean includeAncestors) {
        this.includeAncestors = includeAncestors;
        return this;
    }

    public GitLabProjectIterationsListFilterBuilder includeDescendants(final Boolean includeDescendants) {
        this.includeDescendants = includeDescendants;
        return this;
    }

    public GitLabProjectIterationsListFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabProjectIterationsListFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabProjectIterationsListFilter build() {
        return new GitLabProjectIterationsListFilter(state, search, in, includeAncestors, includeDescendants, updatedBefore, updatedAfter);
    }
}
