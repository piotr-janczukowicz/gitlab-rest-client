package io.github.piotr_janczukowicz.gitlab.api.topics;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabTopicsListFilterBuilder {

    private String search;
    private Boolean withoutProjects;
    private Long organizationId;

    private GitLabTopicsListFilterBuilder() {}

    public static GitLabTopicsListFilterBuilder builder() {
        return new GitLabTopicsListFilterBuilder();
    }

    public static GitLabTopicsListFilterBuilder builder(final GitLabTopicsListFilter from) {
        return new GitLabTopicsListFilterBuilder()
                .search(from.search())
                .withoutProjects(from.withoutProjects())
                .organizationId(from.organizationId());
    }

    public GitLabTopicsListFilterBuilder search(final String search) {
        this.search = search;
        return this;
    }

    public GitLabTopicsListFilterBuilder withoutProjects(final Boolean withoutProjects) {
        this.withoutProjects = withoutProjects;
        return this;
    }

    public GitLabTopicsListFilterBuilder organizationId(final Long organizationId) {
        this.organizationId = organizationId;
        return this;
    }

    public GitLabTopicsListFilter build() {
        return new GitLabTopicsListFilter(search, withoutProjects, organizationId);
    }
}
