package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;

@Generated
public final class GitLabNugetDependencyBuilder {

    private String atId;
    private String atType;
    private String id;
    private String range;

    private GitLabNugetDependencyBuilder() {}

    public static GitLabNugetDependencyBuilder builder() {
        return new GitLabNugetDependencyBuilder();
    }

    public static GitLabNugetDependencyBuilder builder(final GitLabNugetDependency from) {
        return new GitLabNugetDependencyBuilder()
                .atId(from.atId())
                .atType(from.atType())
                .id(from.id())
                .range(from.range());
    }

    public GitLabNugetDependencyBuilder atId(final String atId) {
        this.atId = atId;
        return this;
    }

    public GitLabNugetDependencyBuilder atType(final String atType) {
        this.atType = atType;
        return this;
    }

    public GitLabNugetDependencyBuilder id(final String id) {
        this.id = id;
        return this;
    }

    public GitLabNugetDependencyBuilder range(final String range) {
        this.range = range;
        return this;
    }

    public GitLabNugetDependency build() {
        return new GitLabNugetDependency(atId, atType, id, range);
    }
}
