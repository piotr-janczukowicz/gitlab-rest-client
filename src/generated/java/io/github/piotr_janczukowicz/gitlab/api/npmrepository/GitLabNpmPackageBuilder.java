package io.github.piotr_janczukowicz.gitlab.api.npmrepository;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabNpmPackageBuilder {

    private String name;
    private Map<String, Object> versions;
    private Map<String, Object> time;
    private Map<String, Object> distTags;

    private GitLabNpmPackageBuilder() {}

    public static GitLabNpmPackageBuilder builder() {
        return new GitLabNpmPackageBuilder();
    }

    public static GitLabNpmPackageBuilder builder(final GitLabNpmPackage from) {
        return new GitLabNpmPackageBuilder()
                .name(from.name())
                .versions(from.versions())
                .time(from.time())
                .distTags(from.distTags());
    }

    public GitLabNpmPackageBuilder name(final String name) {
        this.name = name;
        return this;
    }

    public GitLabNpmPackageBuilder versions(final Map<String, Object> versions) {
        this.versions = versions;
        return this;
    }

    public GitLabNpmPackageBuilder time(final Map<String, Object> time) {
        this.time = time;
        return this;
    }

    public GitLabNpmPackageBuilder distTags(final Map<String, Object> distTags) {
        this.distTags = distTags;
        return this;
    }

    public GitLabNpmPackage build() {
        return new GitLabNpmPackage(name, versions, time, distTags);
    }
}
