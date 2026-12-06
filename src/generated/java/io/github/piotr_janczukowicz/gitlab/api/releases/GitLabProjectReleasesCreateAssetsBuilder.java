package io.github.piotr_janczukowicz.gitlab.api.releases;

import io.github.piotr_janczukowicz.annotation.Generated;
import java.util.List;

@Generated
public final class GitLabProjectReleasesCreateAssetsBuilder {

    private List<GitLabProjectReleasesCreateAssetsLink> links;

    private GitLabProjectReleasesCreateAssetsBuilder() {}

    public static GitLabProjectReleasesCreateAssetsBuilder builder() {
        return new GitLabProjectReleasesCreateAssetsBuilder();
    }

    public static GitLabProjectReleasesCreateAssetsBuilder builder(final GitLabProjectReleasesCreateAssets from) {
        return new GitLabProjectReleasesCreateAssetsBuilder()
                .links(from.links());
    }

    public GitLabProjectReleasesCreateAssetsBuilder links(final List<GitLabProjectReleasesCreateAssetsLink> links) {
        this.links = links;
        return this;
    }

    public GitLabProjectReleasesCreateAssets build() {
        return new GitLabProjectReleasesCreateAssets(links);
    }
}
