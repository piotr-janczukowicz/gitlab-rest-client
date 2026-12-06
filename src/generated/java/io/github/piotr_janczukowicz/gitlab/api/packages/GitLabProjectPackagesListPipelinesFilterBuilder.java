package io.github.piotr_janczukowicz.gitlab.api.packages;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabProjectPackagesListPipelinesFilterBuilder {

    private String cursor;

    private GitLabProjectPackagesListPipelinesFilterBuilder() {}

    public static GitLabProjectPackagesListPipelinesFilterBuilder builder() {
        return new GitLabProjectPackagesListPipelinesFilterBuilder();
    }

    public static GitLabProjectPackagesListPipelinesFilterBuilder builder(final GitLabProjectPackagesListPipelinesFilter from) {
        return new GitLabProjectPackagesListPipelinesFilterBuilder()
                .cursor(from.cursor());
    }

    public GitLabProjectPackagesListPipelinesFilterBuilder cursor(final String cursor) {
        this.cursor = cursor;
        return this;
    }

    public GitLabProjectPackagesListPipelinesFilter build() {
        return new GitLabProjectPackagesListPipelinesFilter(cursor);
    }
}
