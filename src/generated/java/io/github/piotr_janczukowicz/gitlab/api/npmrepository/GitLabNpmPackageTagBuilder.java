package io.github.piotr_janczukowicz.gitlab.api.npmrepository;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.Map;

@Generated
public final class GitLabNpmPackageTagBuilder {

    private Map<String, Object> distTags;

    private GitLabNpmPackageTagBuilder() {}

    public static GitLabNpmPackageTagBuilder builder() {
        return new GitLabNpmPackageTagBuilder();
    }

    public static GitLabNpmPackageTagBuilder builder(final GitLabNpmPackageTag from) {
        return new GitLabNpmPackageTagBuilder()
                .distTags(from.distTags());
    }

    public GitLabNpmPackageTagBuilder distTags(final Map<String, Object> distTags) {
        this.distTags = distTags;
        return this;
    }

    public GitLabNpmPackageTag build() {
        return new GitLabNpmPackageTag(distTags);
    }
}
