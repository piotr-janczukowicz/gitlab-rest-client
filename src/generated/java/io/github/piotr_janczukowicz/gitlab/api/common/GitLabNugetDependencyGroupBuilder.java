package io.github.piotr_janczukowicz.gitlab.api.common;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabNugetDependencyGroupBuilder {

    private String atId;
    private String atType;
    private String targetFramework;
    private List<GitLabNugetDependency> dependencies;

    private GitLabNugetDependencyGroupBuilder() {}

    public static GitLabNugetDependencyGroupBuilder builder() {
        return new GitLabNugetDependencyGroupBuilder();
    }

    public static GitLabNugetDependencyGroupBuilder builder(final GitLabNugetDependencyGroup from) {
        return new GitLabNugetDependencyGroupBuilder()
                .atId(from.atId())
                .atType(from.atType())
                .targetFramework(from.targetFramework())
                .dependencies(from.dependencies());
    }

    public GitLabNugetDependencyGroupBuilder atId(final String atId) {
        this.atId = atId;
        return this;
    }

    public GitLabNugetDependencyGroupBuilder atType(final String atType) {
        this.atType = atType;
        return this;
    }

    public GitLabNugetDependencyGroupBuilder targetFramework(final String targetFramework) {
        this.targetFramework = targetFramework;
        return this;
    }

    public GitLabNugetDependencyGroupBuilder dependencies(final List<GitLabNugetDependency> dependencies) {
        this.dependencies = dependencies;
        return this;
    }

    public GitLabNugetDependencyGroup build() {
        return new GitLabNugetDependencyGroup(atId, atType, targetFramework, dependencies);
    }
}
