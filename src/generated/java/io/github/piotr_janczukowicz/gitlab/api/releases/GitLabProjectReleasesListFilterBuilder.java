package io.github.piotr_janczukowicz.gitlab.api.releases;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.time.Instant;

@Generated
public final class GitLabProjectReleasesListFilterBuilder {

    private GitLabProjectReleasesListOrderBy orderBy;
    private GitLabProjectReleasesListSort sort;
    private Boolean includeHtmlDescription;
    private Instant updatedBefore;
    private Instant updatedAfter;

    private GitLabProjectReleasesListFilterBuilder() {}

    public static GitLabProjectReleasesListFilterBuilder builder() {
        return new GitLabProjectReleasesListFilterBuilder();
    }

    public static GitLabProjectReleasesListFilterBuilder builder(final GitLabProjectReleasesListFilter from) {
        return new GitLabProjectReleasesListFilterBuilder()
                .orderBy(from.orderBy())
                .sort(from.sort())
                .includeHtmlDescription(from.includeHtmlDescription())
                .updatedBefore(from.updatedBefore())
                .updatedAfter(from.updatedAfter());
    }

    public GitLabProjectReleasesListFilterBuilder orderBy(final GitLabProjectReleasesListOrderBy orderBy) {
        this.orderBy = orderBy;
        return this;
    }

    public GitLabProjectReleasesListFilterBuilder sort(final GitLabProjectReleasesListSort sort) {
        this.sort = sort;
        return this;
    }

    public GitLabProjectReleasesListFilterBuilder includeHtmlDescription(final Boolean includeHtmlDescription) {
        this.includeHtmlDescription = includeHtmlDescription;
        return this;
    }

    public GitLabProjectReleasesListFilterBuilder updatedBefore(final Instant updatedBefore) {
        this.updatedBefore = updatedBefore;
        return this;
    }

    public GitLabProjectReleasesListFilterBuilder updatedAfter(final Instant updatedAfter) {
        this.updatedAfter = updatedAfter;
        return this;
    }

    public GitLabProjectReleasesListFilter build() {
        return new GitLabProjectReleasesListFilter(orderBy, sort, includeHtmlDescription, updatedBefore, updatedAfter);
    }
}
