package io.github.piotr_janczukowicz.gitlab.api.jobs;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabCiJobRequestArtifactsBuilder {

    private String name;
    private Boolean untracked;
    private List<String> paths;
    private List<String> exclude;
    private String when;
    private String expireIn;
    private String artifactType;
    private String artifactFormat;

    private GitLabCiJobRequestArtifactsBuilder() {}

    public static GitLabCiJobRequestArtifactsBuilder builder() {
        return new GitLabCiJobRequestArtifactsBuilder();
    }

    public static GitLabCiJobRequestArtifactsBuilder builder(final GitLabCiJobRequestArtifacts from) {
        return new GitLabCiJobRequestArtifactsBuilder()
                .name(from.name())
                .untracked(from.untracked())
                .paths(from.paths())
                .exclude(from.exclude())
                .when(from.when())
                .expireIn(from.expireIn())
                .artifactType(from.artifactType())
                .artifactFormat(from.artifactFormat());
    }

    public GitLabCiJobRequestArtifactsBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabCiJobRequestArtifactsBuilder untracked(final Boolean untracked) {
        this.untracked = untracked;
        return this;
    }

    public GitLabCiJobRequestArtifactsBuilder paths(final List<String> paths) {
        this.paths = paths;
        return this;
    }

    public GitLabCiJobRequestArtifactsBuilder exclude(final List<String> exclude) {
        this.exclude = exclude;
        return this;
    }

    public GitLabCiJobRequestArtifactsBuilder when(final String when) {
        this.when = when;
        return this;
    }

    public GitLabCiJobRequestArtifactsBuilder expireIn(final String expireIn) {
        this.expireIn = expireIn;
        return this;
    }

    public GitLabCiJobRequestArtifactsBuilder artifactType(final String artifactType) {
        this.artifactType = artifactType;
        return this;
    }

    public GitLabCiJobRequestArtifactsBuilder artifactFormat(final String artifactFormat) {
        this.artifactFormat = artifactFormat;
        return this;
    }

    public GitLabCiJobRequestArtifacts build() {
        return new GitLabCiJobRequestArtifacts(name, untracked, paths, exclude, when, expireIn, artifactType, artifactFormat);
    }
}
