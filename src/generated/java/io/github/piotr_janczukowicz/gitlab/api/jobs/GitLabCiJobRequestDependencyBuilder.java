package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;
import io.github.piotr_janczukowicz.gitlab.api.common.GitLabCiJobArtifactFile;

@Generated
public final class GitLabCiJobRequestDependencyBuilder {

    private Long id;
    private String name;
    private String token;
    private GitLabCiJobArtifactFile artifactsFile;

    private GitLabCiJobRequestDependencyBuilder() {}

    public static GitLabCiJobRequestDependencyBuilder builder() {
        return new GitLabCiJobRequestDependencyBuilder();
    }

    public static GitLabCiJobRequestDependencyBuilder builder(final GitLabCiJobRequestDependency from) {
        return new GitLabCiJobRequestDependencyBuilder()
                .id(from.id())
                .name(from.name())
                .token(from.token())
                .artifactsFile(from.artifactsFile());
    }

    public GitLabCiJobRequestDependencyBuilder id(final Long id) {
        this.id = id;
        return this;
    }

    public GitLabCiJobRequestDependencyBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCiJobRequestDependencyBuilder token(final String token) {
        this.token = token;
        return this;
    }

    public GitLabCiJobRequestDependencyBuilder artifactsFile(final GitLabCiJobArtifactFile artifactsFile) {
        this.artifactsFile = artifactsFile;
        return this;
    }

    public GitLabCiJobRequestDependency build() {
        return new GitLabCiJobRequestDependency(id, name, token, artifactsFile);
    }
}
