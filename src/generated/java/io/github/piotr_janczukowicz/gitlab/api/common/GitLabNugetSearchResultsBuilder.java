package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabNugetSearchResultsBuilder {

    private Integer totalHits;
    private List<GitLabNugetSearchResult> data;

    private GitLabNugetSearchResultsBuilder() {}

    public static GitLabNugetSearchResultsBuilder builder() {
        return new GitLabNugetSearchResultsBuilder();
    }

    public static GitLabNugetSearchResultsBuilder builder(final GitLabNugetSearchResults from) {
        return new GitLabNugetSearchResultsBuilder()
                .totalHits(from.totalHits())
                .data(from.data());
    }

    public GitLabNugetSearchResultsBuilder totalHits(final Integer totalHits) {
        this.totalHits = totalHits;
        return this;
    }

    public GitLabNugetSearchResultsBuilder data(final List<GitLabNugetSearchResult> data) {
        this.data = data;
        return this;
    }

    public GitLabNugetSearchResults build() {
        return new GitLabNugetSearchResults(totalHits, data);
    }
}
